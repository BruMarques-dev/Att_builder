package model;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class BradescoBoleto implements Boleto {
    private String sacado;
    private String documentoSacado;
    private String cedente;
    private String documentoCedente;
    private double valor;
    private Calendar vencimento;
    private String nossoNumero;
    private String codigoDeBarras;
    private String logotipo;

    public BradescoBoleto(){}

    @Override
    public String getSacado() { return sacado; }
    public void setSacado(String sacado) { this.sacado = sacado; }

    @Override
    public String getDocumentoSacado() { return documentoSacado; }
    public void setDocumentoSacado(String documentoSacado) { this.documentoSacado = documentoSacado; }

    @Override
    public String getCedente() { return cedente; }
    public void setCedente(String cedente) { this.cedente = cedente; }

    @Override
    public String getDocumentoCedente() { return documentoCedente; }
    public void setDocumentoCedente(String documentoCedente) { this.documentoCedente = documentoCedente; }

    @Override
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    @Override
    public Calendar getVencimento() { return vencimento; }
    public void setVencimento(Calendar vencimento) { this.vencimento = vencimento; }

    @Override
    public String getNossoNumero() { return nossoNumero; }
    public void setNossoNumero(String nossoNumero) { this.nossoNumero = nossoNumero; }

    @Override
    public String getCodigoDeBarras() { return codigoDeBarras; }
    public void setCodigoDeBarras(String codigoDeBarras) { this.codigoDeBarras = codigoDeBarras; }

    @Override
    public String getLogotipo() { return logotipo; }
    public void setLogotipo(String logotipo) { this.logotipo = logotipo; }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return "Boleto Bradesco\n" +
                "Sacado: " + this.sacado + " (CPF/CNPJ: " + this.documentoSacado + ")\n" +
                "Cedente: " + this.cedente + " (CNPJ: " + this.documentoCedente + ")\n" +
                "Valor: R$ " + this.valor + "\n" +
                "Vencimento: " + sdf.format(this.vencimento.getTime()) + "\n" +
                "Nosso Número: " + this.nossoNumero + "\n" +
                "Código de Barras: " + this.codigoDeBarras + "\n" +
                "Logotipo: " + this.logotipo + "\n";
    }
}