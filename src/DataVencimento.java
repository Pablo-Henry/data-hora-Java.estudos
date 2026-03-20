import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataVencimento {
    static void main(String[] args) {
        /*Você trabalha no setor financeiro de uma empresa de serviços e é responsável por gerenciar o vencimento das faturas dos clientes. Em alguns casos, os clientes solicitam um adiamento da data de pagamento, e o sistema precisa calcular a nova data de vencimento com base na quantidade de meses adicionados.*/

        //adiamento padrão de 1 mês
        int adiamentoPadrao = 1;

        LocalDate vencimentoOriginal = LocalDate.of(2026, 3, 17);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Data de vecimento: " + vencimentoOriginal + "\n");
        System.out.println("Nova data de vencimento: " + vencimentoOriginal.plusMonths(adiamentoPadrao).format(formatter));



    }
}
