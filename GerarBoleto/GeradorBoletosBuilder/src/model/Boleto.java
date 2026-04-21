package model;

import java.util.Calendar;

public interface Boleto {

    String getSacado();
    String getDocumentoSacado();
    String getCedente();
    String getDocumentoCedente();
    double getValor();
    Calendar getVencimento();
    String getNossoNumero();
    String getCodigoDeBarras();
    String getLogotipo();
    String toString();
}