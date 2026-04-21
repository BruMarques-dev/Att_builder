package util;

import br.com.caelum.stella.boleto.Banco;
import br.com.caelum.stella.boleto.Beneficiario;
import br.com.caelum.stella.boleto.Boleto;
import br.com.caelum.stella.boleto.bancos.gerador.GeradorDeDigito;
import br.com.caelum.stella.boleto.bancos.gerador.GeradorDeDigitoPadrao;

import java.io.File;
import java.net.URL;
import java.util.Calendar;

public class BancoNubank implements Banco {

    @Override
    public String getNumeroFormatado() {
        return "260";
    }

    @Override
    public String getNumeroFormatadoComDigito() {
        return "260-7";
    }

    @Override
    public URL getImage() {
        try {
            File logo = new File("nubank.png");
            if (logo.exists()) {
                return logo.toURI().toURL();
            }
            return getClass().getResource("/br/com/caelum/stella/boleto/img/237.png");
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String geraCodigoDeBarrasPara(Boleto boleto) {
        String banco = getNumeroFormatado();
        String moeda = "9";

        Calendar dataBase = Calendar.getInstance();
        dataBase.set(1997, Calendar.OCTOBER, 7);
        Calendar vencimento = boleto.getDatas().getVencimento();
        long diferencaMillis = vencimento.getTimeInMillis() - dataBase.getTimeInMillis();
        long dias = diferencaMillis / (1000 * 60 * 60 * 24);
        String fatorVencimento = padLeft(String.valueOf(dias), 4);

        String valor = padLeft(String.format("%.0f", boleto.getValorBoleto().doubleValue() * 100), 10);

        Beneficiario b = boleto.getBeneficiario();
        String agencia = padLeft(b.getAgencia(), 4);
        String conta = padLeft(b.getCodigoBeneficiario(), 7);
        String nossoNumero = padLeft(b.getNossoNumero(), 14);

        String campoLivre = agencia + conta + nossoNumero;

        String codigoSemDv = banco + moeda + fatorVencimento + valor + campoLivre;

        int soma = 0;
        int peso = 2;
        for (int i = codigoSemDv.length() - 1; i >= 0; i--) {
            soma += Character.getNumericValue(codigoSemDv.charAt(i)) * peso;
            peso++;
            if (peso > 9) {
                peso = 2;
            }
        }

        int resto = soma % 11;
        int dv = 11 - resto;

        if (dv == 0 || dv == 10 || dv == 11) {
            dv = 1;
        }

        return banco + moeda + dv + fatorVencimento + valor + campoLivre;
    }

    private String padLeft(String text, int length) {
        if (text == null) text = "";
        if (text.length() >= length) return text.substring(0, length);
        StringBuilder sb = new StringBuilder();
        while (sb.length() < length - text.length()) {
            sb.append('0');
        }
        sb.append(text);
        return sb.toString();
    }

    @Override
    public String getNossoNumeroFormatado(Beneficiario beneficiario) {
        return padLeft(beneficiario.getNossoNumero(), 14);
    }

    @Override
    public String getAgenciaECodigoBeneficiario(Beneficiario beneficiario) {
        return padLeft(beneficiario.getAgencia(), 4) + " / " + padLeft(beneficiario.getCodigoBeneficiario(), 7) + "-" + beneficiario.getDigitoCodigoBeneficiario();
    }

    @Override
    public String getCarteiraFormatado(Beneficiario beneficiario) {
        return padLeft(beneficiario.getCarteira(), 2);
    }

    @Override
    public String getCodigoBeneficiarioFormatado(Beneficiario beneficiario) {
        return padLeft(beneficiario.getCodigoBeneficiario(), 7);
    }

    @Override
    public GeradorDeDigito getGeradorDeDigito() {
        return new GeradorDeDigitoPadrao();
    }

    @Override
    public String getNossoNumeroECodigoDocumento(Boleto boleto) {
        return getNossoNumeroFormatado(boleto.getBeneficiario());
    }
}