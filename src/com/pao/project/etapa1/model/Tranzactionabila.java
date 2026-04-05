package com.pao.project.etapa1.model;

import com.pao.project.etapa1.exception.FonduriInsuficienteException;

public interface Tranzactionabila {
    public void depune(double suma);

    public void retrage(double suma) throws FonduriInsuficienteException;
}
