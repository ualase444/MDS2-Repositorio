package interfaz;

public class Lista_de_tweets_Usuario_Registrado_item extends Lista_de_tweets_comun_item {

	//	private Button _darMegusta;
//	private Button _darRetweet;
	public Lista_de_tweets_Usuario_Registrado _listadetweetsUsuarioRegistrado;
	public Retweet_Lista_de_tweets _retweetListadetweets;

	public Lista_de_tweets_Usuario_Registrado_item(Lista_de_tweets_Usuario_Registrado listadetweetsUsuarioRegistrado) {
		super(listadetweetsUsuarioRegistrado);
		this.getRetweet_UNR_BT().setVisible(false);
		this.getImagenRetweetAdminIMG().setVisible(false);
		this.getMeGusta_UNR_BT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
	}
	
	public void Megusta() {
		throw new UnsupportedOperationException();
	}

	public void RetweetListadetweets() {
		throw new UnsupportedOperationException();
	}
}