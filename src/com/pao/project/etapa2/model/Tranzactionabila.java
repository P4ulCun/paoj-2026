package com.pao.project.etapa2.model;

import com.pao.project.etapa2.exception.FonduriInsuficienteException;

public interface Tranzactionabila {
    void depune(double suma);

    void retrage(double suma) throws FonduriInsuficienteException;
}
