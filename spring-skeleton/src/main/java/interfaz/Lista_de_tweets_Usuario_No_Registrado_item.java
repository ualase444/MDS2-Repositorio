package interfaz;

public class Lista_de_tweets_Usuario_No_Registrado_item extends Lista_de_tweets_comun_item {

	//	private Button _megustaB;
//	private Button _retweetB;
	public Lista_de_tweets_Usuario_No_Registrado _listadetweetsUsuarioNoRegistrado;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;

	public Lista_de_tweets_Usuario_No_Registrado_item(Lista_de_tweets_Usuario_No_Registrado listadetweetsUsuarioNoRegistrado) {
		super(listadetweetsUsuarioNoRegistrado);
		this.getImagenRetweetAdminIMG().setVisible(false);
		this.getRetweet_UR_BT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
		this.getMeGusta_UR_BT().setVisible(false);
	}
	
	public void IniciarSesion() {
		throw new UnsupportedOperationException();
	}
}