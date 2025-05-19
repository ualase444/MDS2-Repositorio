package basededatos;

import diagrama_BD.BD_Hashtag;
import diagrama_BD.BD_Tweet;
import diagrama_BD.BD_Documento;
import diagrama_BD.BD_Comentario;
import diagrama_BD.BD_Usuario_Registrado;

import java.util.Date;

import org.orm.PersistentException;

import diagrama_BD.BD_Administrador;
import interfaz.Usuario_No_Registrado;
// import interfaz.Usuario_Registrado;
// import interfaz.Administrador;
// import diagrama_BD.Usuario_Registrado;
// import diagrama_BD.Administrador;
import diagrama_BD.Hashtag;
import diagrama_BD.Tweet;
import diagrama_BD.Usuario_Registrado;

public class BDPrincipal implements iUsuarioNoRegistrado, iUsuarioRegistrado, iAdministrador {
	public BD_Hashtag _bd_hashtag = new BD_Hashtag();
	public BD_Tweet _bd_tweet = new BD_Tweet();
	public BD_Documento _bd_documento = new BD_Documento();
	public BD_Comentario _bd_comentario = new BD_Comentario();
	public BD_Usuario_Registrado _bd_userR = new BD_Usuario_Registrado();
	public BD_Administrador _bd_prin_admin = new BD_Administrador();

	public Usuario_No_Registrado get_UsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}

	public interfaz.Usuario_Registrado get_UsuarioRegistrado() {
		throw new UnsupportedOperationException();
	}

	public interfaz.Administrador get_Administrador() {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado login(String aNombreUsuario, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Administrador loginAdmin(String aNombreUsuario, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado validacionCorreo(String correoElectronico) {
		try {
			return this._bd_userR.validacionCorreo(correoElectronico);
		} catch (PersistentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	public Usuario_Registrado cambioContrasena(int id_usuario, String contrasena) {
		// TODO Auto-generated method stub
		return null;
	}

	public diagrama_BD.Usuario_Registrado registrar(String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aCorreoElectronico, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado[] cargarUsuarios() {
		throw new UnsupportedOperationException();
	}

	public Hashtag[] cargarHashtags() {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado modificarPerfilSimple(int aId_usuario, String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado modificarPerfilCompleto(int aId_usuario, String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aCorreoElectronico, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado publicarTweet(int aId_usuario, String aContenidoTweet, Date aFechaPublicacion, String aURLDocumento, String aTipoDocumento, String[] aHashtags, String[] aMenciones) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado publicarComentario(int aId_usuario, String aContenidoComentario, String aURLDocumento, Date aFechaPublicacion) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado seguir(int aId_usuario, int aId_usuarioSeguido, Date aFechaSeguimiento) {
		throw new UnsupportedOperationException();
	}

	public boolean eliminarPerfil(int aId_usuario) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado darMeGustaTweet(int aId_usuario, int aId_tweet) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado bloquear(int aId_usuario, int aId_usuarioBloqueado) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado darRetweet(int aId_usuario, int aId_tweet, Date aFechaPublicacion) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado publicarRetweet(int aId_usuario, int aId_tweetRetweeteado, String aContenidoRetweet, String aURLDocumento, String aTipoDocumento, Date aFechaPublicacion, String[] aHashtags, String[] aMenciones) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Usuario_Registrado darMeGustaComentario(int aId_usuario, int aId_comentario) {
		throw new UnsupportedOperationException();
	}

	public diagrama_BD.Administrador banear(int aId_administrador, int aId_usuarioBaneado, int aDuracionBaneo, Date aFechaInicioBaneo) {
		throw new UnsupportedOperationException();
	}

	public void eliminarUsuario(int id_usuario) {
		throw new UnsupportedOperationException();
	}

	public Tweet[] cargarTweets() {
		throw new UnsupportedOperationException();
	}

}