🕒 Praticando Data e Hora com Java
Este projeto foi desenvolvido como parte dos meus estudos na Alura, com o objetivo de dominar a API java.time introduzida no Java 8. Aqui, explorei como sistemas reais lidam com cronogramas, calendários e cálculos de tempo.

🚀 O que o projeto faz?
O sistema simula um Controle de Expediente, permitindo que o usuário:

Registre horários de entrada e saída.

Defina uma carga horária diária.

Calcule automaticamente a previsão de saída.

Verifique o saldo de horas (horas extras ou horas devedoras) com precisão de minutos.

🧠 Conceitos Aplicados
Durante o desenvolvimento, apliquei os seguintes pilares técnicos:

LocalTime & LocalDate: Manipulação de horários e datas sem fuso horário.

DateTimeFormatter: Formatação de entradas e saídas de dados (padrão brasileiro dd/MM/yyyy e HH:mm).

Duration & ChronoUnit: Cálculos precisos de intervalos de tempo entre dois pontos.

Tratamento de Exceções: Criação de exceções personalizadas (FormatoHoraInvalidoException) para garantir que o usuário insira dados válidos.

Manipulação de Buffer: Resolução de problemas comuns com o Scanner (limpeza de buffer após nextInt()).

🛠️ Tecnologias Utilizadas
Java 17+

IntelliJ IDEA (ou sua IDE de preferência)

API java.time (nativa do Java)
