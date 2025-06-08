package interfaz;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.notification.Notification;

import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;
import vistas.VistaPublicaruntweet;

public class Publicar_un_tweet extends VistaPublicaruntweet{
//	private Image _fotoDePerfil;
//	private TextField _escribirTweet;
//	private TextField _anadirURL;
//	private Button _publicar;
//	private Label _titulo;
	public Usuario_Registrado _usuarioRegistrado;
	public Ver_mi_perfil _vermiperfil;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;

	public Publicar_un_tweet(Usuario_Registrado usuarioRegistrado) {
		this._usuarioRegistrado = usuarioRegistrado;
		inicializar();
	}
	
	public Publicar_un_tweet(Ver_mi_perfil vermiperfil) {
		this._vermiperfil = vermiperfil;
		inicializar();
	}
	
	private void inicializar() {
		Image img = new Image(Usuario.user.getFotoPerfilURL(), null);
		img.setWidth("40px");
		img.setHeight("40px");
		this.getImagenUser_LY().add(img);
		EncabezadoUsuarioRegistrado();
		this.getPublicarBT().addClickListener(event -> Publicartweet());
	}
	
	public void Publicartweet() {
		String[] hashtags = extraerHashtags(this.getTextoTweetTextArea().getValue());
		String[] menciones = extraerMenciones(this.getTextoTweetTextArea().getValue());
		String tipoDocumento = null;
		if (!this.getuRLImagenVideoTF().getValue().isBlank()) {
			tipoDocumento = this.getuRLImagenVideoTF().getValue().contains("embed")? "VIDEO" : "IMAGEN";
		}
		if (this.getTextoTweetTextArea().getValue().isBlank() && tipoDocumento == null) {
			Notification.show("Ingrese texto o documento para poder publicar un tweet");
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.publicarTweet(Usuario.user.getId_usuario(),
					this.getTextoTweetTextArea().getValue(),
					new Date(),
					this.getuRLImagenVideoTF().getValue(),
					tipoDocumento,
					hashtags,
					menciones);
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
				Pantalla.MainView.removeAll();
				Pantalla.MainView.add(new Usuario_Registrado((MainView) Pantalla.MainView));
			} else {
				Notification.show("Error al publicar el tweet");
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