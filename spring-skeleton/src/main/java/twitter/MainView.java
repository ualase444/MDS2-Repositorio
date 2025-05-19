package twitter;

import org.springframework.beans.factory.annotation.Autowired;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import basededatos.*;

import interfaz.Acceder_a_Hashtag_Usuario_No_Registrado;
import interfaz.Administrador;
import interfaz.Cambio_de_contrasena;
import interfaz.Codigo_de_verificacion_Modificar_correo;
import interfaz.Codigo_de_verificacion_Registro;
import interfaz.Encabezado_Usuario_No_Registrado;
import interfaz.Encabezado_Usuario_Registrado;
import interfaz.Encabezado;
import interfaz.Encabezado_Admin_Registrado;
import interfaz.Encabezado_Administrador;
import interfaz.Iniciar_Sesion;
import interfaz.Lista_de_Hashtags;
import interfaz.Lista_de_Hashtags_Inicio_Usuario_No_Registrado;
import interfaz.Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item;
import interfaz.Lista_de_Hashtags_Inicio_Usuario_Registrado;
import interfaz.Lista_de_Hashtags_Inicio_Usuario_Registrado_item;
import interfaz.Lista_de_Hashtags_item;
import interfaz.Lista_de_comentarios_Administrador;
import interfaz.Lista_de_comentarios_Administrador_item;
import interfaz.Lista_de_comentarios_Usuario_No_Registrado;
import interfaz.Lista_de_comentarios_Usuario_No_Registrado_item;
import interfaz.Lista_de_comentarios_Usuario_Registrado;
import interfaz.Lista_de_comentarios_Usuario_Registrado_item;
import interfaz.Lista_de_menciones;
import interfaz.Lista_de_menciones_item;
import interfaz.Lista_de_retweets;
import interfaz.Lista_de_retweets_item;
import interfaz.Lista_de_seguimiento;
import interfaz.Lista_de_seguimiento_item;
import interfaz.Lista_de_tweets_Administrador;
import interfaz.Lista_de_tweets_Administrador_item;
import interfaz.Lista_de_tweets_Usuario_No_Registrado;
import interfaz.Lista_de_tweets_Usuario_No_Registrado_item;
import interfaz.Lista_de_tweets_Usuario_Registrado;
import interfaz.Lista_de_tweets_Usuario_Registrado_item;
import interfaz.Listado_de_Usuarios;
import interfaz.Listado_de_Usuarios_item;
import interfaz.Modificado_perfil_con_exito;
import interfaz.Mural_de_tweets_Administrador;
import interfaz.Mural_de_tweets_Administrador_item;
import interfaz.Mural_de_tweets_principal_Usuario_Registrado;
import interfaz.Mural_de_tweets_principal_Usuario_Registrado_item;
import interfaz.Publicar_un_tweet;
import interfaz.Recuperar_contrasena;
import interfaz.Registrarse;
import interfaz.Usuario_No_Registrado;
import interfaz.Usuario_Registrado;
import interfaz.Ver_perfil_de_Usuario_Administrador;
import interfaz.Ver_perfil_de_Usuario_Usuario_No_Registrado;
import interfaz.Ver_perfil_de_Usuario_que_me_ha_Bloqueado;
import interfaz.Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado;
import interfaz.Ver_tweet;
import interfaz.Ver_tweet_Administrador;
import interfaz.Ver_tweet_Usuario_No_Registrado;
import interfaz.Ver_tweet_Usuario_Registrado;

/**
 * A sample Vaadin view class.
 * <p>
 * To implement a Vaadin view just extend any Vaadin component and use @Route
 * annotation to announce it in a URL as a Spring managed bean.
 * <p>
 * A new instance of this class is created for every new user and every browser
 * tab/window.
 * <p>
 * The main view contains a text field for getting the user name and a button
 * that shows a greeting message in a notification.
 */
@Route
@CssImport("./styles/shared-styles.css")
@CssImport(value = "./styles/vaadin-text-field-styles.css", themeFor = "vaadin-text-field")
public class MainView extends VerticalLayout {

    /**
     * Construct a new Vaadin view.
     * <p>
     * Build the initial UI state for the user accessing the application.
     *
     * @param service
     *            The message service. Automatically injected Spring managed
     *            bean.
     */
	
	Ver_perfil_de_Usuario_Usuario_No_Registrado user = new Ver_perfil_de_Usuario_Usuario_No_Registrado(null, null);
	
	public enum TipoUsuario{
		NO_REGISTRADO,
		REGISTRADO,
		ADMIN
	}
	
	public static class Pantalla{
		public static VerticalLayout MainView;
		public static Component Anterior;
	}
	
	public static class Usuario{
		public static diagrama_BD.Usuario_Registrado user;
		public static diagrama_BD.Administrador admin;
		public static TipoUsuario tipoUsuario = TipoUsuario.NO_REGISTRADO;
		public static iAdministrador iAdministrador = new BDPrincipal();
		public static iUsuarioRegistrado iUsuarioRegistrado = new BDPrincipal();
		public static iUsuarioNoRegistrado iUsuarioNoRegistrado = new BDPrincipal();
	}
	
    public MainView(@Autowired GreetService service) {
        add(user);
        Pantalla.MainView = this;
    }

}