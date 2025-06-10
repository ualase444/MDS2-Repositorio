package interfaz;

import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;

import twitter.MainView.Usuario;

public class Lista_de_tweets_Usuario_Registrado_item extends Lista_de_tweets_comun_item {

//	private Button _darMegusta;
//	private Button _darRetweet;
	public Lista_de_tweets_Usuario_Registrado _listadetweetsUsuarioRegistrado;
	public Retweet_Lista_de_tweets _retweetListadetweets;

	public Lista_de_tweets_Usuario_Registrado_item(Lista_de_tweets_Usuario_Registrado listadetweetsUsuarioRegistrado, basededatos.Tweet t) {
		super(listadetweetsUsuarioRegistrado, t);
		this.getRetweet_UNR_BT().setVisible(false);
		this.getMeGusta_UNR_BT().setVisible(false);

		basededatos.Tweet tweetRT = this.t.getTweet_retweeteado();
		if (tweetRT != null) {
			Lista_de_tweets_Usuario_Registrado_item item = new Lista_de_tweets_Usuario_Registrado_item(this._listadetweetsUsuarioRegistrado, tweetRT);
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
			this.getRetweet_UR_BT().setVisible(false);
			this.getMeGusta_UR_BT().setVisible(false);
		} else {
			this.getImagenRetweetAdminIMG().setVisible(false);
			this.getMeGustaImagenAdminIMG().setVisible(false);
		}
				
		cargarImgButtons();
		
		this.getMeGusta_UR_BT().addClickListener(event -> Megusta());
		this.getRetweet_UR_BT().addClickListener(event -> RetweetListadetweets());
	}
	
	public void Megusta() {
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
				this.getMeGusta_UR_BT().setIcon(img);
				this.getNumMG().setText("" + (this.t.recibe_me_gusta.size()));
			}		
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.darMeGustaTweet(Usuario.user.getId_usuario(), this.t.getId_tweet());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.t = Usuario.iUsuarioRegistrado.obtenerTweetByID(this.t.getId_tweet());
				Image img = new Image("https://static.vecteezy.com/system/resources/previews/011/729/444/non_2x/red-heart-icon-free-png.png", null);
				img.setWidth("40px");
				img.setHeight("40px");
				this.getMeGusta_UR_BT().setIcon(img);
				this.getNumMG().setText("" + (this.t.recibe_me_gusta.size()));
			}		
		}
	}

	public void RetweetListadetweets() {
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
				this.getRetweet_UR_BT().setIcon(img);
				this.getNumRT().setText("" + (this.t.retweets.size()));
			}
		} else {
			Dialog dialog = new Dialog();
		    dialog.add(new Retweet_Lista_de_tweets(this, dialog, this.t)); // Agrega la vista del pop-up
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
							this.getRetweet_UR_BT().setIcon(img);
							this.getNumRT().setText("" + (this.t.retweets.size()));
							break;
						}
					} 		
				}
		    });
		    
		    dialog.open(); // Abre el pop-up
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
			this.getRetweet_UR_BT().setIcon(img);
		} else {
			Image img = new Image("https://icons.getbootstrap.com/assets/icons/arrow-repeat.svg", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getRetweet_UR_BT().setIcon(img);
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
			this.getMeGusta_UR_BT().setIcon(img);
		} else {
			Image img = new Image("https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getMeGusta_UR_BT().setIcon(img);
		}
	}
}