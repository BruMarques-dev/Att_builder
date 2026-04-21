package director;

import builder.BoletoBuilder;
import model.Boleto;
import java.util.Calendar;

public class GeradorDeBoleto {
    private BoletoBuilder boletoBuilder;

    public GeradorDeBoleto(BoletoBuilder boletoBuilder) {
        this.boletoBuilder = boletoBuilder;
    }

    public Boleto geraBoleto(String sacado, String documentoSacado, double valor, Calendar vencimento) {

        this.boletoBuilder.buildSacado(sacado, documentoSacado);
        this.boletoBuilder.buildValor(valor);
        this.boletoBuilder.buildVencimento(vencimento);

        this.boletoBuilder.buildCedente();
        this.boletoBuilder.buildNossoNumero();
        this.boletoBuilder.buildCodigoDeBarras();
        this.boletoBuilder.buildLogotipo();

        return this.boletoBuilder.getBoleto();
    }
}