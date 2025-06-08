package interfaz;

import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;

public class Ver_tweet_Administrador extends Ver_tweet_comun {
//	private Button _eliminarTweet;
//	private Image _meGustaI;
//	private Image _retweetI;
	public Ver_tweet _vertweet;

	public Ver_tweet_Administrador(Ver_tweet vertweet, basededatos.Tweet t) {
		super(t);
		this._vertweet = vertweet;
		this.getRetweetUserRegistradoBT().setVisible(false);
		this.getRetweetUserNoRegistradoBT().setVisible(false);
		this.getMeGustaUserRegistradoBT().setVisible(false);
		this.getMeGustaUserNoRegistradoBT().setVisible(false);
		this.getTextoComentarioTF().setVisible(false);
		this.getuRLImagenVideoTF().setVisible(false);
		this.getPublicarComentarioUR().setVisible(false);
		this.getPublicarComentarioUNR().setVisible(false);
		
		basededatos.Tweet tweetRT = this.t.getTweet_retweeteado();
		if (tweetRT != null) {
			Lista_de_tweets_Administrador_item item = new Lista_de_tweets_Administrador_item(null, tweetRT);
			item.getImagenRetweetAdminIMG().setVisible(false);
			item.getMeGustaImagenAdminIMG().setVisible(false);
			item.getComentariosBT().setVisible(false);
			item.getNumCom().setVisible(false);
			item.getNumRT().setVisible(false);
			item.getNumMG().setVisible(false);
			this.getRetweetContent_LY().add(item);
			this.getRetweetContent_LY().setVisible(true);
		}
		
		this.getPapeleraBT().addClickListener(event -> Eliminartweet());
	}
	
	public void Eliminartweet() {
		Usuario.iAdministrador.eliminarTweet(this.t.getId_tweet());
		Administrador inicioAdmin = new Administrador((MainView) (Pantalla.MainView));
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(inicioAdmin);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
	}
}