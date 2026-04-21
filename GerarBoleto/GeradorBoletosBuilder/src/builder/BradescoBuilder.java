package builder;

import model.Boleto;
import model.BradescoBoleto;
import java.util.Calendar;

public class BradescoBuilder implements BoletoBuilder {
    private BradescoBoleto boleto;

    public BradescoBuilder() { this.boleto = new BradescoBoleto(); }

    @Override
    public void buildSacado(String sacado, String documentoSacado) {
        this.boleto.setSacado(sacado);
        this.boleto.setDocumentoSacado(documentoSacado);
    }

    @Override
    public void buildCedente() {
        this.boleto.setCedente("Banco Bradesco S.A.");
        this.boleto.setDocumentoCedente("60.746.948/0001-12");
    }

    @Override
    public void buildValor(double valor) { this.boleto.setValor(valor); }

    @Override
    public void buildVencimento(Calendar vencimento) { this.boleto.setVencimento(vencimento); }

    @Override
    public void buildNossoNumero() { this.boleto.setNossoNumero("00002373183"); }

    @Override
    public void buildCodigoDeBarras() {
        this.boleto.setCodigoDeBarras("Calculado automaticamente no PDF pelo Caelum Stella");
    }

    @Override
    public void buildLogotipo() { this.boleto.setLogotipo("Logotipo do Bradesco"); }

    @Override
    public Boleto getBoleto() { return this.boleto; }
}