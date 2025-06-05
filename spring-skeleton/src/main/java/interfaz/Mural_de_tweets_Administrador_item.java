package interfaz;

public class Mural_de_tweets_Administrador_item extends Lista_de_tweets_Administrador_item {

	public Mural_de_tweets_Administrador _muraldetweetsAdministrador;
	
	public Mural_de_tweets_Administrador_item(Mural_de_tweets_Administrador muraldetweetsAdministrador, diagrama_bd.Tweet t) {
		super(muraldetweetsAdministrador, t);
	}
	
}