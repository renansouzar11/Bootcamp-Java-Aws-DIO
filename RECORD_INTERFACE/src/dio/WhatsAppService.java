package dio;

public class WhatsAppService implements ServiceMessenger{

	@Override
	public void send(Messenger mensagem) {
		System.out.println("Enviando no zap");		
		System.out.println(mensagem.title());
		System.out.println(mensagem.conteud());
		
	}
	
}
