import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Entrega {
    static void main(String[] args) {

        /*Você é responsável pelos projetos em uma empresa de desenvolvimento de software. Para garantir que os prazos sejam cumpridos, você precisa calcular a data de entrega de cada projeto com base na data de início e no prazo estimado em dias.*/

        int prazoEntregaDias = 7;
        LocalDate dataInicio = LocalDate.of(2026, 3, 1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Data da entrega: " + dataInicio.plusDays(prazoEntregaDias).format(formatter));

    }
}
