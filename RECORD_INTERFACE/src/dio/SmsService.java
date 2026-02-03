package dio;

public class SmsService implements ServiceMessenger {

	@Override
	public void send(Messenger mensagem) {
		System.out.println("Enviando mensagem");	
		System.out.println(mensagem.title());
		System.out.println(mensagem.conteud());		
	}

}
