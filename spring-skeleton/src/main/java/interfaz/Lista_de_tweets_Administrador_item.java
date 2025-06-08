package interfaz;

public class Lista_de_tweets_Administrador_item extends Lista_de_tweets_comun_item {

	public Lista_de_tweets_Administrador _listadetweetsAdministrador;
	
	public Lista_de_tweets_Administrador_item(Lista_de_tweets_Administrador listadetweetsAdministrador, basededatos.Tweet t) {
		super(listadetweetsAdministrador, t);
		this.getRetweet_UNR_BT().setVisible(false);
		this.getRetweet_UR_BT().setVisible(false);
		this.getMeGusta_UNR_BT().setVisible(false);
		this.getMeGusta_UR_BT().setVisible(false);
		
		basededatos.Tweet tweetRT = this.t.getTweet_retweeteado();
		if (tweetRT != null) {
			Lista_de_tweets_Administrador_item item = new Lista_de_tweets_Administrador_item(this._listadetweetsAdministrador, tweetRT);
			item.getImagenRetweetAdminIMG().setVisible(false);
			item.getMeGustaImagenAdminIMG().setVisible(false);
			item.getComentariosBT().setVisible(false);
			item.getNumCom().setVisible(false);
			item.getNumRT().setVisible(false);
			item.getNumMG().setVisible(false);
			this.getRetweetContent_LY().add(item);
			this.getRetweetContent_LY().setVisible(true);
		}
	}
}