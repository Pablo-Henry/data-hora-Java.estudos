package DesafioExpediente;

import java.sql.SQLOutput;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ControleExpediente {

    public static LocalTime validarHora(String horario){
        try{
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm");
            return LocalTime.parse(horario, formatter);

        } catch (DateTimeParseException e) {
            throw new FormatoHoraInvalidoException("Formato inválido! Use o padrão HH:mm (ex: 14:30)");
        }
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String escolha = "";


        while (true) {
            System.out.println("TECLE << H >> PARA REGISTRAR SUA ENTRADA/SAIDA, OU TECLE << S >> PARA ENCERRAR: ");
            escolha = scanner.nextLine();

            if ( escolha.equalsIgnoreCase("H") ) {
                try{
                    System.out.println("Digite o horário de entrada, Use o padrão HH:mm: ");
                    String entrada = scanner.nextLine();

                    System.out.println("Digite o horário de saída: ");
                    String saida = scanner.nextLine();

                    System.out.println("Carga Horária de almoço: 1h");
                    System.out.println("Digite a carga horária diária: ");
                    int cargaHoraria = Integer.parseInt(scanner.nextLine());



                    LocalTime entradaFormatada = ControleExpediente.validarHora(entrada);
                    LocalTime saidaFormatada = ControleExpediente.validarHora(saida);
                    LocalTime horarioSaidaDefinido = entradaFormatada.plusHours(cargaHoraria).plusHours(1);


                    System.out.println("\nHORÁRIO DE ENTRADA: " + entradaFormatada);
                    System.out.println("HORÁRIO DE SAÍDA: " + saidaFormatada);
                    System.out.println("HORÁRIO DE SAÍDA CONFORME CARGA HORÁRIA: " + horarioSaidaDefinido);

                    Duration duration = Duration.between(horarioSaidaDefinido, saidaFormatada);


                    long validaHora = duration.toHours();
                    long validaMinutos = duration.toMinutesPart();

                    if ( validaHora < 0 || validaMinutos < 0 ){
                        System.out.println("Saldo Devedor de Horas: " + validaHora + "h e " + validaMinutos + "min\n");
                    } else {
                        System.out.println("Saldo de Horas: " + validaHora + "h e " + validaMinutos + "min\n");
                    }


                } catch (FormatoHoraInvalidoException e) {
                    System.out.println("Erro de Usuário: " + e.getMessage());
                }

            } else if (escolha.equalsIgnoreCase("s")) {
                System.out.println("Operação encerrada...");
                break;
            } else {
                System.out.println("Opção inválida! Escolha uma da opções abaixo");
            }
        }
    }
}
