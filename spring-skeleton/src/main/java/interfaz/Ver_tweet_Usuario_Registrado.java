package interfaz;

import com.vaadin.flow.component.dialog.Dialog;

public class Ver_tweet_Usuario_Registrado extends Ver_tweet_comun {
//	private Button _megustaB;
//	private Button _retweetB;
//	private Button _publicarComentario;
//	private TextField _anadirComentario;
//	private TextField _uRLImagenVideo;
	public Ver_tweet _vertweet;
	public Retweet_Ver_tweet _retweetVertweet;

	public Ver_tweet_Usuario_Registrado(Ver_tweet vertweet, basededatos.Tweet t) {
		super(t);
		this._vertweet = vertweet;
		this.getPapeleraBT().setVisible(false);
		this.getRetweetUserNoRegistradoBT().setVisible(false);
		this.getImagenRetweetAdminIMG().setVisible(false);
		this.getMeGustaUserNoRegistradoBT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
		this.getPublicarComentarioUNR().setVisible(false);
		
		this.getRetweetUserRegistradoBT().addClickListener(event -> RetweetVertweet());
		this.getMeGustaUserRegistradoBT().addClickListener(event -> MegustaVertweet());
		this.getPublicarComentarioUR().addClickListener(event -> Publicarcomentario());
	}
	
	public void MegustaVertweet() {
		throw new UnsupportedOperationException();
	}

	public void RetweetVertweet() {
		Dialog dialog = new Dialog();
	    dialog.add(new Retweet_Ver_tweet(this, dialog, this.t)); // Agrega la vista del pop-up
	    dialog.setWidth("400px"); // Configura el ancho del pop-up
	    dialog.setHeight("150px"); // Configura la altura del pop-up
	    dialog.setCloseOnOutsideClick(false); // Desactiva el cierre al hacer clic fuera del pop-up
	    
	    dialog.open(); // Abre el pop-up
	}

	public void Publicarcomentario() {
		throw new UnsupportedOperationException();
	}
}