package builder;

import model.Boleto;
import model.ItauBoleto;
import java.util.Calendar;

public class ItauBuilder implements BoletoBuilder {
    private ItauBoleto boleto;

    public ItauBuilder() { this.boleto = new ItauBoleto(); }

    @Override
    public void buildSacado(String sacado, String documentoSacado) {
        this.boleto.setSacado(sacado);
        this.boleto.setDocumentoSacado(documentoSacado);
    }

    @Override
    public void buildCedente() {
        this.boleto.setCedente("Itaú Unibanco S.A.");
        this.boleto.setDocumentoCedente("60.701.190/0001-04");
    }

    @Override
    public void buildValor(double valor) { this.boleto.setValor(valor); }

    @Override
    public void buildVencimento(Calendar vencimento) { this.boleto.setVencimento(vencimento); }

    @Override
    public void buildNossoNumero() { this.boleto.setNossoNumero("00000123"); }

    @Override
    public void buildCodigoDeBarras() {
        this.boleto.setCodigoDeBarras("Calculado automaticamente no PDF pelo Caelum Stella");
    }

    @Override
    public void buildLogotipo() { this.boleto.setLogotipo("Logotipo do Itaú"); }

    @Override
    public Boleto getBoleto() { return this.boleto; }
}