package interfaz;

public class Ver_tweet_Usuario_Registrado extends Ver_tweet_comun {
//	private Button _megustaB;
//	private Button _retweetB;
//	private Button _publicarComentario;
//	private TextField _anadirComentario;
//	private TextField _uRLImagenVideo;
	public Ver_tweet _vertweet;
	public Retweet_Ver_tweet _retweetVertweet;

	public Ver_tweet_Usuario_Registrado(Ver_tweet vertweet) {
		super();
		this._vertweet = vertweet;
		this.getPapeleraBT().setVisible(false);
		this.getRetweetUserNoRegistradoBT().setVisible(false);
		this.getImagenRetweetAdminIMG().setVisible(false);
		this.getMeGustaUserNoRegistradoBT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
		this.getPublicarComentarioUNR().setVisible(false);
	}
	
	public void MegustaVertweet() {
		throw new UnsupportedOperationException();
	}

	public void RetweetVertweet() {
		throw new UnsupportedOperationException();
	}

	public void Publicarcomentario() {
		throw new UnsupportedOperationException();
	}
}