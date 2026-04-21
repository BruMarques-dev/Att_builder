package client;

import builder.BoletoBuilder;
import builder.BradescoBuilder;
import builder.ItauBuilder;
import builder.NubankBuilder;
import director.GeradorDeBoleto;
import model.Boleto;
import util.GeradorPdf;

import javax.swing.JOptionPane; // Importação necessária para o Alert
import java.util.Calendar;
import java.util.Scanner;

public class TestaGeradorDeBoleto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("SISTEMA GERADOR DE BOLETOS");

        System.out.println("Escolha o Banco emissor:");
        System.out.println("1 - Nubank");
        System.out.println("2 - Bradesco");
        System.out.println("3 - Itaú");
        System.out.print("Opção: ");
        int opcaoBanco = scanner.nextInt();
        scanner.nextLine();

        BoletoBuilder builder;
        if (opcaoBanco == 2) {
            builder = new BradescoBuilder();
        } else if (opcaoBanco == 3) {
            builder = new ItauBuilder();
        } else {
            builder = new NubankBuilder();
        }

        System.out.print("Nome do Sacado (Quem vai pagar): ");
        String sacado = scanner.nextLine();

        System.out.print("CPF ou CNPJ do Sacado: ");
        String documentoSacado = scanner.nextLine();

        System.out.print("Valor do Boleto (Ex: 150,50): R$ ");

        double valor = 0;
        try {
            String valorStr = scanner.nextLine().replace(",", ".");
            valor = Double.parseDouble(valorStr);
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido. Usando valor padrão de 100.00");
            valor = 100.00;
        }

        System.out.print("Quantos dias para o vencimento? ");
        int diasVencimento = scanner.nextInt();

        Calendar vencimento = Calendar.getInstance();
        vencimento.add(Calendar.DATE, diasVencimento);

        GeradorDeBoleto gerador = new GeradorDeBoleto(builder);
        Boleto boletoGerado = gerador.geraBoleto(sacado, documentoSacado, valor, vencimento);

        GeradorPdf geradorPdf = new GeradorPdf();
        String caminhoSalvo = geradorPdf.gerarPdf(boletoGerado);

        System.out.println("\nProcessamento concluído. Verifique o alerta na tela.");

        JOptionPane.showMessageDialog(null,
                "Boleto gerado e baixado com sucesso!\n\nSalvo em:\n" + caminhoSalvo,
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE);

        scanner.close();
    }
}