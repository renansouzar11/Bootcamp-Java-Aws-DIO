package dio;

public class SocialMidiaService implements ServiceMessenger {

	@Override
	public void send(Messenger mensagem) {
		System.out.println("Postando na rede");		
		System.out.println(mensagem.title());
		System.out.println(mensagem.conteud());
		
	}

}
