package builder;

import model.Boleto;
import java.util.Calendar;

public interface BoletoBuilder {
    void buildSacado(String sacado, String documentoSacado);
    void buildCedente();
    void buildValor(double valor);
    void buildVencimento(Calendar vencimento);
    void buildNossoNumero();
    void buildCodigoDeBarras();
    void buildLogotipo();

    Boleto getBoleto();
}