import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Evento {
    static void main(String[] args) {

        /*Você trabalha em uma agência de turismo e é responsável pelo agendamento de eventos como passeios e excursões. Para garantir uma boa organização, o sistema precisa verificar se um evento já ocorreu ou ainda está por vir com base na data atual.*/

        LocalDate dataEvento = LocalDate.of(2026, 3, 22);
        LocalDate dataAtual = LocalDate.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        if ( dataAtual.isBefore(dataEvento) ){
            System.out.println("O evento vai ser no dia: " + dataEvento.format(formatter));
        } else if ( dataAtual.isAfter(dataEvento) ){
            System.out.println("O evento já ocorreu");
        } else {
            System.out.println("Hoje é o dia do evento");
        }

    }
}
