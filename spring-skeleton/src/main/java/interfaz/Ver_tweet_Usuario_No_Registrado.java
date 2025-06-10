package interfaz;

import twitter.MainView.Pantalla;

public class Ver_tweet_Usuario_No_Registrado extends Ver_tweet_comun {
//	private Button _anadirComentario;
//	private Button _publicarComentario;
//	private Button _uRLImagenVideo;
//	private Button _meGustaB;
//	private Button _retweetB;
	public Ver_tweet _vertweet;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;

	public Ver_tweet_Usuario_No_Registrado(Ver_tweet vertweet, basededatos.Tweet t) {
		super(t);
		this._vertweet = vertweet;
		this.getPapeleraBT().setVisible(false);
		this.getRetweetUserRegistradoBT().setVisible(false);
		this.getImagenRetweetAdminIMG().setVisible(false);
		this.getMeGustaUserRegistradoBT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
		this.getPublicarComentarioUR().setVisible(false);
		
		basededatos.Tweet tweetRT = this.t.getTweet_retweeteado();
		if (tweetRT != null) {
			Lista_de_tweets_Usuario_No_Registrado_item item = new Lista_de_tweets_Usuario_No_Registrado_item(null, tweetRT);
			item.getRetweet_UNR_BT().setVisible(false);
			item.getMeGusta_UNR_BT().setVisible(false);
			item.getComentariosBT().setVisible(false);
			item.getNumCom().setVisible(false);
			item.getNumRT().setVisible(false);
			item.getNumMG().setVisible(false);
			this.getRetweetContent_LY().add(item);
			this.getRetweetContent_LY().setVisible(true);
		}
		
		this.getRetweetUserNoRegistradoBT().addClickListener(event -> IniciarSesion());
		this.getMeGustaUserNoRegistradoBT().addClickListener(event -> IniciarSesion());
		this.getPublicarComentarioUNR().addClickListener(event -> IniciarSesion());
	}
	
	public void IniciarSesion() {
		this._iniciarSesion = new Iniciar_Sesion(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._iniciarSesion);
	}
}