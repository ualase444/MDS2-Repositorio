package interfaz;

import com.vaadin.flow.component.dialog.Dialog;

public class Lista_de_tweets_Usuario_Registrado_item extends Lista_de_tweets_comun_item {

	//	private Button _darMegusta;
//	private Button _darRetweet;
	public Lista_de_tweets_Usuario_Registrado _listadetweetsUsuarioRegistrado;
	public Retweet_Lista_de_tweets _retweetListadetweets;

	public Lista_de_tweets_Usuario_Registrado_item(Lista_de_tweets_Usuario_Registrado listadetweetsUsuarioRegistrado, basededatos.Tweet t) {
		super(listadetweetsUsuarioRegistrado, t);
		this.getRetweet_UNR_BT().setVisible(false);
		this.getImagenRetweetAdminIMG().setVisible(false);
		this.getMeGusta_UNR_BT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
		
		this.getMeGusta_UR_BT().addClickListener(event -> Megusta());
		this.getRetweet_UR_BT().addClickListener(event -> RetweetListadetweets());
	}
	
	public void Megusta() {
		throw new UnsupportedOperationException();
	}

	public void RetweetListadetweets() {
		Dialog dialog = new Dialog();
	    dialog.add(new Retweet_Lista_de_tweets(this, dialog, this.t)); // Agrega la vista del pop-up
	    dialog.setWidth("400px"); // Configura el ancho del pop-up
	    dialog.setHeight("150px"); // Configura la altura del pop-up
	    dialog.setCloseOnOutsideClick(false); // Desactiva el cierre al hacer clic fuera del pop-up
	    
	    dialog.open(); // Abre el pop-up
	}
}