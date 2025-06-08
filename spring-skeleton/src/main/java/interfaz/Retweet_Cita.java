package interfaz;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;
import vistas.VistaRetweetcita;

public class Retweet_Cita extends VistaRetweetcita{
//	private Label _repostearUnTweet;
//	private Image _fotoDePerfil;
//	private TextField _escribirRetweet;
//	private TextField _anadirURL;
//	private Button _cancelar;
//	private Button _publicar;
//	private Label _tweetAlQueSeHaceRetweet;
	public Retweet_comun _retweetcomun;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;

	public Retweet_Cita(Retweet_comun retweetcomun) {
		this._retweetcomun = retweetcomun;
		EncabezadoUsuarioRegistrado();
		
		Lista_de_tweets_Administrador_item item = new Lista_de_tweets_Administrador_item(null, this._retweetcomun.t);
		this.getTweetRetweeteadoContent().as(VerticalLayout.class).add(item);
		
		this.getPublicarBT().addClickListener(event -> Publicarretweet());
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
	}
	
	public void Publicarretweet() {
		String[] hashtags = extraerHashtags(this.getTextoTweet_TA().getValue());
		String[] menciones = extraerMenciones(this.getTextoTweet_TA().getValue());
		String tipoDocumento = null;
		if (!this.getuRLImagenVideo_TA().getValue().isBlank()) {
			tipoDocumento = this.getuRLImagenVideo_TA().getValue().contains("embed")? "VIDEO" : "IMAGEN";
		}
		if (this.getTextoTweet_TA().getValue().isBlank() && tipoDocumento == null) {
			Notification.show("Ingrese texto o documento para poder publicar un comentario");
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.publicarRetweet(Usuario.user.getId_usuario(),
					this._retweetcomun.t.getId_tweet(),
					this.getTextoTweet_TA().getValue(),	
					this.getuRLImagenVideo_TA().getValue(),
					tipoDocumento,
					new Date(),
					hashtags,
					menciones);
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
				Pantalla.MainView.removeAll();
				Pantalla.MainView.add(new Usuario_Registrado((MainView) Pantalla.MainView));
			} else {
				Notification.show("Error al publicar el retweet");
			}
			
		}
	}

	public void EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioRegistrado);
	}
	
	private static String[] extraerHashtags(String texto) {
        List<String> hashtags = new ArrayList<>();
        String[] palabras = texto.split("\\s+"); // Divide el texto por espacios

        for (String palabra : palabras) {
            if (palabra.startsWith("#") && palabra.length() > 1) {
                hashtags.add(palabra.substring(1)); // Guarda la palabra sin el #
            }
        }
        return hashtags.toArray(new String[0]); // Convierte la lista en un array
    }
	
	private static String[] extraerMenciones(String texto) {
        List<String> menciones = new ArrayList<>();
        String[] palabras = texto.split("\\s+"); // Divide el texto en palabras separadas por espacios

        for (String palabra : palabras) {
            if (palabra.startsWith("@") && palabra.length() > 1) {
                menciones.add(palabra.substring(1)); // Guarda la palabra sin el @
            }
        }

        return menciones.toArray(new String[0]); // Convierte la lista en un array
    }
}