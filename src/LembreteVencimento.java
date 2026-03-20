import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class LembreteVencimento {
    static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner scanner = new Scanner(System.in);

        int diasDeAntecedencia = 5;
        LocalDate dataVencimento = LocalDate.of(2026, 3, 12);

        System.out.println("Informe a data atual neste modelo: dd/mm/yyyy");
        String diaAtual = scanner.nextLine();


        LocalDate dataUsuario = LocalDate.parse(diaAtual, formatter);


        long totalDias = ChronoUnit.DAYS.between(dataUsuario, dataVencimento);

        if ( totalDias == diasDeAntecedencia ) {
            System.out.println("Lembrete de vencimento: ");
            System.out.println("Você possui uma fatura prestes a vencer. Dia do vencimento: " + dataVencimento.format(formatter));
        } else if ( dataUsuario.isBefore(dataVencimento) ){
            System.out.println("Data de vencimento: " + dataVencimento.format(formatter));
        } else {
            System.out.println("A fatura esta vencida! Data do vencimento: " + dataVencimento.format(formatter));
        }

    }
}
