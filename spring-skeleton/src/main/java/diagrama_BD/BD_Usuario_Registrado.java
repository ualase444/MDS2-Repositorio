package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.Date;
import java.util.Vector;

public class BD_Usuario_Registrado {
	public BDPrincipal _bd_prin_userR;
	public Vector<Usuario_Registrado> _contiene_userR = new Vector<Usuario_Registrado>();

	public Usuario_Registrado login(String aNombreUsuario, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado validacionCorreo(String aCorreoElectronico) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado validacionContrasena(String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado registrar(String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aCorreoElectronico, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado modificarPerfilSimple(int aId_usuario, String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado modificarPerfilCompleto(int aId_usuario, String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aCorreoElectronico, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado seguir(int aId_usuario, int aId_usuarioSeguido, Date aFechaSeguimiento) {
		throw new UnsupportedOperationException();
	}

	public Administrador eliminarUsuario(int aId_usuario) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado darMeGustaTweet(int aId_usuario, int aId_tweet) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado bloquear(int aId_usuario, int aId_usuarioBloqueado) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado darRetweet(int aId_usuario, int aId_tweet, Date aFechaPublicacion) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado[] cargarUsuarios() {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado obtenerUsuarioByID(int aId_usuario) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado darMeGustaComentario(int aId_usuario, int aId_comentario) {
		throw new UnsupportedOperationException();
	}

	public boolean eliminarPerfil(int aId_usuario) {
		throw new UnsupportedOperationException();
	}
}