package interfaz;

import java.util.Date;

import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;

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
		this.getMeGustaUserNoRegistradoBT().setVisible(false);
		this.getPublicarComentarioUNR().setVisible(false);
		
		basededatos.Tweet tweetRT = this.t.getTweet_retweeteado();
		if (tweetRT != null) {
			Lista_de_tweets_Usuario_Registrado_item item = new Lista_de_tweets_Usuario_Registrado_item(null, tweetRT);
			item.getRetweet_UR_BT().setVisible(false);
			item.getMeGusta_UR_BT().setVisible(false);
			item.getImagenRetweetAdminIMG().setVisible(false);
			item.getMeGustaImagenAdminIMG().setVisible(false);
			item.getComentariosBT().setVisible(false);
			item.getNumCom().setVisible(false);
			item.getNumRT().setVisible(false);
			item.getNumMG().setVisible(false);
			this.getRetweetContent_LY().add(item);
			this.getRetweetContent_LY().setVisible(true);
		}
		
		if (this.t.getPublicado_por().equals(Usuario.user)) {
			this.getRetweetUserRegistradoBT().setVisible(false);
			this.getMeGustaUserRegistradoBT().setVisible(false);
		} else {
			this.getImagenRetweetAdminIMG().setVisible(false);
			this.getMeGustaImagenAdminIMG().setVisible(false);
		}
		
		cargarImgButtons();
		
		this.getRetweetUserRegistradoBT().addClickListener(event -> RetweetVertweet());
		this.getMeGustaUserRegistradoBT().addClickListener(event -> MegustaVertweet());
		this.getPublicarComentarioUR().addClickListener(event -> Publicarcomentario());
	}
	
	public void MegustaVertweet() {
		boolean estaMeGusta = false;
		basededatos.Tweet[] tweetsMg = Usuario.user.me_gusta_tweets.toArray();
		for (int i = 0; i < tweetsMg.length; i++) {
			if (this.t.getId_tweet() == tweetsMg[i].getId_tweet()) {
				estaMeGusta = true;
				break;
			}
		}
		if (estaMeGusta) {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.eliminarMgTweet(Usuario.user.getId_usuario(), this.t.getId_tweet());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.t = Usuario.iUsuarioRegistrado.obtenerTweetByID(this.t.getId_tweet());
				Image img = new Image("https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg", null);
				img.setWidth("40px");
				img.setHeight("40px");
				this.getMeGustaUserRegistradoBT().setIcon(img);
				this.getNumMeGustaLabel().setText("" + (this.t.recibe_me_gusta.size()));
			}
			
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.darMeGustaTweet(Usuario.user.getId_usuario(), this.t.getId_tweet());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.t = Usuario.iUsuarioRegistrado.obtenerTweetByID(this.t.getId_tweet());
				Image img = new Image("https://static.vecteezy.com/system/resources/previews/011/729/444/non_2x/red-heart-icon-free-png.png", null);
				img.setWidth("40px");
				img.setHeight("40px");
				this.getMeGustaUserRegistradoBT().setIcon(img);
				this.getNumMeGustaLabel().setText("" + (this.t.recibe_me_gusta.size()));
			}
			
		}
	}

	public void RetweetVertweet() {
		boolean verde = false;
		basededatos.Tweet[] tweets = Usuario.user.getRetweet_hechosTweets();
		for (int i = 0; i < tweets.length; i++) {
			if (tweets[i].getId_tweet() == this.t.getId_tweet()) {
				verde = true;
				break;
			}
		}
		if (verde) {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.eliminarRetweet(Usuario.user.getId_usuario(), this.t.getId_tweet());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.t = Usuario.iUsuarioRegistrado.obtenerTweetByID(this.t.getId_tweet());
				Image img = new Image("https://icons.getbootstrap.com/assets/icons/arrow-repeat.svg", null);
				img.setWidth("40px");
				img.setHeight("40px");
				this.getRetweetUserRegistradoBT().setIcon(img);
				this.getNumRTLabel().setText("" + this.t.retweets.size());
			}
			
		} else {
			Dialog dialog = new Dialog();
		    dialog.add(new Retweet_Ver_tweet(this, dialog, this.t)); // Agrega la vista del pop-up
		    dialog.setWidth("400px"); // Configura el ancho del pop-up
		    dialog.setHeight("150px"); // Configura la altura del pop-up
		    dialog.setCloseOnOutsideClick(false); // Desactiva el cierre al hacer clic fuera del pop-up
		    
		    dialog.addOpenedChangeListener(event -> {
		    	if (!event.isOpened()) {
		    		basededatos.Tweet[] tweetsRT = Usuario.user.getRetweet_hechosTweets();
		    		for (int i = 0; i < tweetsRT.length; i++) {
		    			if (tweetsRT[i].getId_tweet() == this.t.getId_tweet()) {
		    				this.t = Usuario.iUsuarioRegistrado.obtenerTweetByID(this.t.getId_tweet());
			    			Image img = new Image("https://cdn-icons-png.freepik.com/512/11417/11417893.png", null);
							img.setWidth("40px");
							img.setHeight("40px");
							this.getRetweetUserRegistradoBT().setIcon(img);
							this.getNumRTLabel().setText("" + this.t.retweets.size());
							break;
						}
					} 		
				}
		    });
		    
		    dialog.open(); // Abre el pop-up
		}
	}

	public void Publicarcomentario() {
		String tipoDocumento = null;
		if (!this.getuRLImagenVideoTF().getValue().isBlank()) {
			tipoDocumento = this.getuRLImagenVideoTF().getValue().contains("embed")? "VIDEO" : "IMAGEN";
		}
		if (this.getTextoComentarioTF().getValue().isBlank() && this.getuRLImagenVideoTF().getValue().isBlank()) {
			Notification.show("Ingrese texto o documento para poder publicar un comentario");
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.publicarComentario(Usuario.user.getId_usuario(),
					this.t.getId_tweet(),
					this.getTextoComentarioTF().getValue(),
					this.getuRLImagenVideoTF().getValue(),
					new Date(),
					tipoDocumento);
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.t = Usuario.iUsuarioRegistrado.obtenerTweetByID(this.t.getId_tweet());
				this.getComentariosContent().removeAllChildren();
				this._listadecomentarios = new Lista_de_comentarios(this, this.t);
				this.getComentariosContent().as(VerticalLayout.class).add(this._listadecomentarios.redirigir_Lista_Comentarios());
			} else {
				Notification.show("Error al publicar el comentario");
			}
		}
	}
	
	private void cargarImgButtons() {
		boolean verde = false;
		basededatos.Tweet[] tweets = Usuario.user.getRetweet_hechosTweets();
		for (int i = 0; i < tweets.length; i++) {
			if (tweets[i].getId_tweet() == this.t.getId_tweet()) {
				verde = true;
				break;
			}
		}
		
		if (verde) {
			Image img = new Image("https://cdn-icons-png.freepik.com/512/11417/11417893.png", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getRetweetUserRegistradoBT().setIcon(img);
		} else {
			Image img = new Image("https://icons.getbootstrap.com/assets/icons/arrow-repeat.svg", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getRetweetUserRegistradoBT().setIcon(img);
		}
		
		boolean estaMeGusta = false;
		basededatos.Tweet[] tweetsMg = Usuario.user.me_gusta_tweets.toArray();
		for (int i = 0; i < tweetsMg.length; i++) {
			if (this.t.getId_tweet() == tweetsMg[i].getId_tweet()) {
				estaMeGusta = true;
				break;
			}
		}
		
		if (estaMeGusta) {
			Image img = new Image("https://static.vecteezy.com/system/resources/previews/011/729/444/non_2x/red-heart-icon-free-png.png", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getMeGustaUserRegistradoBT().setIcon(img);
		} else {
			Image img = new Image("https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getMeGustaUserRegistradoBT().setIcon(img);
		}
	}
}