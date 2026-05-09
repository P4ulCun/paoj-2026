package com.pao.laboratory09.exercise2;

import com.pao.laboratory09.exercise1.TipTranzactie;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;

public class Main {
    private static final String OUTPUT_FILE = "output/lab09_ex2.bin";
    private static final int RECORD_SIZE = 32;

    public static void main(String[] args) throws Exception {
        // Ne asigurăm că folderul părinte există pe disc
        File dir = new File(OUTPUT_FILE).getParentFile();
        if (dir != null && !dir.exists()) {
            dir.mkdirs();
        }

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();

        // 1 & 2. Citirea de la stdin și scrierea inițială în fișier
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(OUTPUT_FILE))) {
            for (int i = 0; i < n; i++) {
                int id = scanner.nextInt();
                double suma = scanner.nextDouble();
                String data = scanner.next();

                // Folosim enum-ul din pachetul anterior
                TipTranzactie tipEnum = TipTranzactie.valueOf(scanner.next());

                // bytes 0-3: id (int, little-endian)
                byte[] idBytes = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(id).array();
                dos.write(idBytes);

                // bytes 4-11: suma (double, little-endian)
                byte[] sumaBytes = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(suma).array();
                dos.write(sumaBytes);

                // bytes 12-21: data (10 chars ASCII, paddat la dreapta cu spații)
                String paddedData = String.format("%-10s", data);
                byte[] dataBytes = paddedData.getBytes();
                // Asigurăm fix 10 bytes la scriere, prevenind potențiale depășiri dacă 'data' este prea lung
                if (dataBytes.length >= 10) {
                    dos.write(dataBytes, 0, 10);
                } else {
                    dos.write(dataBytes);
                    for (int j = dataBytes.length; j < 10; j++) dos.writeByte(' ');
                }

                // byte 22: tip (0=CREDIT, 1=DEBIT)
                byte tipByte = (byte) (tipEnum == TipTranzactie.CREDIT ? 0 : 1);
                dos.writeByte(tipByte);

                // byte 23: status (implicit 0=PENDING la scrierea inițială)
                dos.writeByte(0);

                // bytes 24-31: padding (zerouri)
                for (int j = 0; j < 8; j++) dos.writeByte(0);
            }
        }

        // 3. Procesarea comenzilor
        try (RandomAccessFile raf = new RandomAccessFile(OUTPUT_FILE, "rw")) {
            while (scanner.hasNext()) {
                String cmd = scanner.next();
                switch (cmd) {
                    case "READ": {
                        int idx = scanner.nextInt();
                        printRecord(raf, idx);
                        break;
                    }
                    case "UPDATE": {
                        int idx = scanner.nextInt();
                        String statusStr = scanner.next();
                        byte statusByte = 0; // PENDING

                        if (statusStr.equals("PROCESSED")) statusByte = 1;
                        else if (statusStr.equals("REJECTED")) statusByte = 2;

                        // Navigăm direct la octetul de status al înregistrării curente
                        raf.seek((long) idx * RECORD_SIZE + 23);
                        raf.write(statusByte);
                        System.out.println("Updated [" + idx + "]: " + statusStr);
                        break;
                    }
                    case "PRINT_ALL": {
                        // Numărul total de înregistrări este dimensiunea fișierului împărțită la 32 bytes
                        long count = raf.length() / RECORD_SIZE;
                        for (int i = 0; i < count; i++) {
                            printRecord(raf, i);
                        }
                        break;
                    }
                }
            }
        }
    }

    /**
     * Metodă helper pentru citirea și afișarea unei înregistrări direct de la indexul solicitat.
     */
    private static void printRecord(RandomAccessFile raf, int idx) throws IOException {
        // Navigăm la începutul înregistrării dorite
        raf.seek((long) idx * RECORD_SIZE);
        byte[] record = new byte[RECORD_SIZE];
        raf.readFully(record);

        // Mapăm bufferul în little-endian pentru id și suma
        ByteBuffer buffer = ByteBuffer.wrap(record).order(ByteOrder.LITTLE_ENDIAN);
        int id = buffer.getInt(0);
        double suma = buffer.getDouble(4);

        // Parsam string-ul și eliminăm eventualele spații de padding folosind .trim()
        String data = new String(record, 12, 10).trim();

        // Interpretăm byte-ul pentru tip
        String tip = (record[22] == 0) ? "CREDIT" : "DEBIT";

        // Interpretăm byte-ul pentru status
        String status = "PENDING";
        if (record[23] == 1) status = "PROCESSED";
        else if (record[23] == 2) status = "REJECTED";

        // Afișăm înregistrarea conform formatului cerut
        System.out.printf(Locale.US, "[%d] id=%d data=%s tip=%s suma=%.2f RON status=%s%n",
                idx, id, data, tip, suma, status);
    }
}