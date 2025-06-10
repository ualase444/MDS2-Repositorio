package interfaz;

import twitter.MainView.Pantalla;

public class Lista_de_tweets_Usuario_No_Registrado_item extends Lista_de_tweets_comun_item {

	//	private Button _megustaB;
//	private Button _retweetB;
	public Lista_de_tweets_Usuario_No_Registrado _listadetweetsUsuarioNoRegistrado;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;

	public Lista_de_tweets_Usuario_No_Registrado_item(Lista_de_tweets_Usuario_No_Registrado listadetweetsUsuarioNoRegistrado, basededatos.Tweet t) {
		super(listadetweetsUsuarioNoRegistrado, t);
		this.getImagenRetweetAdminIMG().setVisible(false);
		this.getRetweet_UR_BT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
		this.getMeGusta_UR_BT().setVisible(false);
		
		basededatos.Tweet tweetRT = this.t.getTweet_retweeteado();
		if (tweetRT != null) {
			Lista_de_tweets_Usuario_No_Registrado_item item = new Lista_de_tweets_Usuario_No_Registrado_item(this._listadetweetsUsuarioNoRegistrado, tweetRT);
			item.getRetweet_UNR_BT().setVisible(false);
			item.getMeGusta_UNR_BT().setVisible(false);
			item.getComentariosBT().setVisible(false);
			item.getNumCom().setVisible(false);
			item.getNumRT().setVisible(false);
			item.getNumMG().setVisible(false);
			this.getRetweetContent_LY().add(item);
			this.getRetweetContent_LY().setVisible(true);
		}
		
		this.getRetweet_UNR_BT().addClickListener(event -> IniciarSesion());
		this.getMeGusta_UNR_BT().addClickListener(event -> IniciarSesion());
	}
	
	public void IniciarSesion() {
		this._iniciarSesion = new Iniciar_Sesion(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._iniciarSesion);
	}
}