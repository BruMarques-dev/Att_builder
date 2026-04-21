package util;

import br.com.caelum.stella.boleto.*;
import br.com.caelum.stella.boleto.bancos.Bradesco;
import br.com.caelum.stella.boleto.bancos.Itau;
import br.com.caelum.stella.boleto.transformer.GeradorDeBoleto;

import java.io.File;

public class GeradorPdf {

    public String gerarPdf(model.Boleto seuBoleto) {

        int dia = seuBoleto.getVencimento().get(java.util.Calendar.DAY_OF_MONTH);
        int mes = seuBoleto.getVencimento().get(java.util.Calendar.MONTH) + 1;
        int ano = seuBoleto.getVencimento().get(java.util.Calendar.YEAR);

        Datas datas = Datas.novasDatas()
                .comDocumento(dia, mes, ano)
                .comVencimento(dia, mes, ano);

        Pagador pagador = Pagador.novoPagador()
                .comNome(seuBoleto.getSacado())
                .comDocumento(seuBoleto.getDocumentoSacado());

        Banco banco;
        Beneficiario beneficiario;

        if (seuBoleto instanceof model.NubankBoleto) {
            banco = new BancoNubank();
            beneficiario = Beneficiario.novoBeneficiario()
                    .comNomeBeneficiario(seuBoleto.getCedente())
                    .comDocumento(seuBoleto.getDocumentoCedente())
                    .comAgencia("0001").comDigitoAgencia("9")
                    .comCodigoBeneficiario("1234567").comDigitoCodigoBeneficiario("8")
                    .comCarteira("18")
                    .comNossoNumero(seuBoleto.getNossoNumero());

        } else if (seuBoleto instanceof model.ItauBoleto) {
            banco = new Itau();
            beneficiario = Beneficiario.novoBeneficiario()
                    .comNomeBeneficiario(seuBoleto.getCedente())
                    .comDocumento(seuBoleto.getDocumentoCedente())
                    .comAgencia("1234")
                    .comCodigoBeneficiario("56789").comDigitoCodigoBeneficiario("0")
                    .comCarteira("109")
                    .comNossoNumero("00000123")
                    .comDigitoNossoNumero("1");

        } else {
            banco = new Bradesco();
            beneficiario = Beneficiario.novoBeneficiario()
                    .comNomeBeneficiario(seuBoleto.getCedente())
                    .comDocumento(seuBoleto.getDocumentoCedente())
                    .comAgencia("1824").comDigitoAgencia("4")
                    .comCodigoBeneficiario("0076000").comDigitoCodigoBeneficiario("5")
                    .comCarteira("06")
                    .comNossoNumero("00002373183");
        }

        br.com.caelum.stella.boleto.Boleto boletoReal = br.com.caelum.stella.boleto.Boleto.novoBoleto()
                .comBanco(banco)
                .comDatas(datas)
                .comBeneficiario(beneficiario)
                .comPagador(pagador)
                .comValorBoleto(String.valueOf(seuBoleto.getValor()))
                .comInstrucoes("Pagar até o vencimento", "Sujeito a juros após vencimento", "Não receber após o vencimento");

        GeradorDeBoleto gerador = new GeradorDeBoleto(boletoReal);

        String pastaDownloads = System.getProperty("user.home") + File.separator + "Downloads";
        String nomeArquivo = "Boleto_" + banco.getClass().getSimpleName() + "_" + seuBoleto.getSacado().replace(" ", "") + ".pdf";
        String caminhoCompleto = pastaDownloads + File.separator + nomeArquivo;

        gerador.geraPDF(caminhoCompleto);

        return caminhoCompleto;
    }
}