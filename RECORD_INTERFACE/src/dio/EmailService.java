package dio;

public class EmailService implements ServiceMessenger {

	@Override
	public void send(Messenger mensagem) {
		System.out.println("Enviando e-mail");		
		System.out.println("Assunto: "+ mensagem.title());
		System.out.println(mensagem.conteud());
		
	}

}
