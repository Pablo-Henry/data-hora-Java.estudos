import com.sun.security.jgss.GSSUtil;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SistemaLog {
    static void main(String[] args) {

        /*Você está desenvolvendo um sistema de log para um aplicativo de gerenciamento de tarefas. Sempre que uma nova tarefa é criada, o sistema deve registrar a data e a hora exatas do momento da criação.*/

        String tarefa = "Enviar relatório semanal";
        LocalDate dataAtual = LocalDate.now();
        LocalTime horaAtual = LocalTime.now();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println(tarefa + " - " + "Data atual: " + dataAtual.format(formato) + " | Hora atual: " + horaAtual);

    }
}
