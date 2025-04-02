package interfaz;

public class Lista_de_tweets_Administrador_item extends Lista_de_tweets_comun_item {

	public Lista_de_tweets_Administrador _listadetweetsAdministrador;
	
	public Lista_de_tweets_Administrador_item(Lista_de_tweets_Administrador listadetweetsAdministrador) {
		super(listadetweetsAdministrador);
		this.getRetweet_UNR_BT().setVisible(false);
		this.getRetweet_UR_BT().setVisible(false);
		this.getMeGusta_UNR_BT().setVisible(false);
		this.getMeGusta_UR_BT().setVisible(false);
	}
}