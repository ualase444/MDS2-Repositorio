package interfaz;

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
		
		this.getPapeleraBT().addClickListener(event -> Eliminartweet());
	}
	
	public void Eliminartweet() {
		throw new UnsupportedOperationException();
	}
}