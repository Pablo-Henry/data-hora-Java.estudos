import java.time.Duration;
import java.time.LocalTime;


public class DiferencaHoras {
    static void main(String[] args) {

        /*Você é responsável pelo controle de tempo em projetos dentro de uma agência de desenvolvimento. Você precisa monitorar o tempo gasto em cada tarefa para garantir que os projetos sejam executados dentro do prazo.*/

        LocalTime inicio = LocalTime.of(14, 30, 0);
        LocalTime fim = LocalTime.of(16, 45, 0);

        Duration duration = Duration.between(inicio, fim);
        System.out.println("Diferença de tempo: " + duration.toHours() + " Horas e " + duration.toMinutesPart() + " Minutos");

    }
}
