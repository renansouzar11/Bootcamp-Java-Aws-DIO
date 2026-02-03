package dio;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n=== MENU DE MARKETING ===");
            System.out.println("1 - Enviar por SMS");
            System.out.println("2 - Enviar por E-mail");
            System.out.println("3 - Enviar por WhatsApp");
            System.out.println("4 - Enviar por Rede Social");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            option = Integer.parseInt(scanner.nextLine());
            
            if (option == 0) {
                System.out.println("Encerrando o sistema...");
                break;
            }

            ServiceMessenger servico = null;

            switch (option) {
                case 1 -> servico = new SmsService();
                case 2 -> servico = new EmailService();
                case 3 -> servico = new WhatsAppService();
                case 4 -> servico = new SocialMidiaService();
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            System.out.print("Digite o título da mensagem: \n");
            String title = scanner.nextLine();

            System.out.print("Digite o conteúdo da mensagem: \n");
            String conteud = scanner.nextLine();

            Messenger mensagem = new Messenger(title, conteud);
            // chamada polimórfica direta'
            servico.send(mensagem);

        } while (true);

    }
}
