import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class HorarioSydney {
    static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        ZonedDateTime horarioAtual = ZonedDateTime.now();
        ZonedDateTime horarioTokyo = horarioAtual.withZoneSameInstant(ZoneId.of("Australia/Sydney"));

        System.out.println("Horário atual: " + horarioAtual.format(formatter) + "\n");
        System.out.println("Horário em Sydney: " + horarioTokyo.format(formatter) + "\n");
    }
}
