package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.Date;
import java.util.Vector;

import org.orm.PersistentException;
import org.orm.PersistentTransaction;

public class BD_Usuario_Registrado {
	public BDPrincipal _bd_prin_userR;
	public Vector<Usuario_Registrado> _contiene_userR = new Vector<Usuario_Registrado>();

	public Usuario_Registrado login(String nombreUsuario, String contrasena) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			Usuario_Autentificado userAux = Usuario_AutentificadoDAO.loadUsuario_AutentificadoByQuery(
											"Nickname = '" + nombreUsuario + "' AND Contrasena = '" + contrasena + "'", null);
			if (userAux != null) {
				user = Usuario_RegistradoDAO.getUsuario_RegistradoByORMID(userAux.getId_usuario());
			}
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
		return user;
	}

	public Usuario_Registrado validacionCorreo(String correoElectronico) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.loadUsuario_RegistradoByQuery("CorreoElectronico = '" + correoElectronico + "'", null);
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
		return user;
	}

	public Usuario_Registrado validacionContrasena(String contrasena) {
		throw new UnsupportedOperationException();
	}

	public Usuario_Registrado registrar(String nickname, String descripcion, String imagenFondoURL, String fotoPerfilURL, String correoElectronico, String contrasena) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.createUsuario_Registrado();
			user.setNickname(nickname);
			user.setDescripcion(descripcion);
			user.setImagenFondoURL(imagenFondoURL);
			user.setFotoPerfilURL(fotoPerfilURL);
			user.setCorreoElectronico(correoElectronico);
			user.setContrasena(contrasena);
			Usuario_RegistradoDAO.save(user);
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
		return user;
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