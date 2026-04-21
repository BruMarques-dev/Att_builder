package builder;

import model.Boleto;
import model.NubankBoleto;
import java.util.Calendar;

public class NubankBuilder implements BoletoBuilder {
    private NubankBoleto boleto;

    public NubankBuilder() { this.boleto = new NubankBoleto(); }

    @Override
    public void buildSacado(String sacado, String documentoSacado) {
        this.boleto.setSacado(sacado);
        this.boleto.setDocumentoSacado(documentoSacado);
    }

    @Override
    public void buildCedente() {
        this.boleto.setCedente("NU PAGAMENTOS S.A.");
        this.boleto.setDocumentoCedente("18.236.120/0001-58");
    }

    @Override
    public void buildValor(double valor) { this.boleto.setValor(valor); }

    @Override
    public void buildVencimento(Calendar vencimento) { this.boleto.setVencimento(vencimento); }

    @Override
    public void buildNossoNumero() { this.boleto.setNossoNumero("00002600001"); }

    @Override
    public void buildCodigoDeBarras() {
        this.boleto.setCodigoDeBarras("Calculado automaticamente no PDF pelo Caelum Stella");
    }

    @Override
    public void buildLogotipo() { this.boleto.setLogotipo("Logotipo do Nubank"); }

    @Override
    public Boleto getBoleto() { return this.boleto; }
}