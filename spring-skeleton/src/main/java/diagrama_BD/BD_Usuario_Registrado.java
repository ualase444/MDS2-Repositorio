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

	public Usuario_Registrado validacionContrasena(int id_usuario, String contrasena) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.getUsuario_RegistradoByORMID(id_usuario);
			user.setContrasena(contrasena);
			Usuario_RegistradoDAO.save(user);
			t.commit();
		} catch (Exception e) {
			user = null;
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
		return user;
	}

	public Usuario_Registrado registrar(String nickname, String descripcion, String imagenFondoURL, String fotoPerfilURL, String correoElectronico, String contrasena) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.loadUsuario_RegistradoByQuery("CorreoElectronico = '" + correoElectronico + "'", null);
			user.setNickname(nickname);
			user.setDescripcion(descripcion);
			user.setImagenFondoURL(imagenFondoURL);
			user.setFotoPerfilURL(fotoPerfilURL);
			user.setCorreoElectronico(correoElectronico);
			user.setContrasena(contrasena);
			Usuario_RegistradoDAO.save(user);
			t.commit();
		} catch (Exception e) {
			user = null;
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
		return user;
	}

	public Usuario_Registrado modificarPerfilSimple(int id_usuario, String nickname, String descripcion, String imagenFondoURL, String fotoPerfilURL, String contrasena) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.getUsuario_RegistradoByORMID(id_usuario);
			user.setNickname(nickname);
			user.setDescripcion(descripcion);
			user.setImagenFondoURL(imagenFondoURL);
			user.setFotoPerfilURL(fotoPerfilURL);
			user.setContrasena(contrasena);
			Usuario_RegistradoDAO.save(user);
			t.commit();
		} catch (Exception e) {
			user = null;
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
		return user;
	}

	public Usuario_Registrado modificarPerfilCompleto(int id_usuario, String nickname, String descripcion, String imagenFondoURL, String fotoPerfilURL, String correoElectronico, String contrasena) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.getUsuario_RegistradoByORMID(id_usuario);
			user.setNickname(nickname);
			user.setDescripcion(descripcion);
			user.setImagenFondoURL(imagenFondoURL);
			user.setFotoPerfilURL(fotoPerfilURL);
			user.setCorreoElectronico(correoElectronico);
			user.setContrasena(contrasena);
			Usuario_RegistradoDAO.save(user);
			t.commit();
		} catch (Exception e) {
			user = null;
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
		return user;
	}

	public Usuario_Registrado seguir(int id_usuario, int id_usuarioSeguido, Date fechaSeguimiento) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.getUsuario_RegistradoByORMID(id_usuario);
			Usuario_Registrado usuario_seguido = Usuario_RegistradoDAO.getUsuario_RegistradoByORMID(id_usuarioSeguido);
			PropiedadesSeguidos cp = PropiedadesSeguidosDAO.createPropiedadesSeguidos();
			cp.setSeguidoresUsuario_registrado(user);
			cp.setSeguidosUsuario_registrado(usuario_seguido);
			cp.setFecha(fechaSeguimiento);
			PropiedadesSeguidosDAO.save(cp);
			t.commit();
		} catch (Exception e) {
			user = null;
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
		return user;
	}

	public void eliminarUsuario(int id_usuario) throws PersistentException {
		Usuario_Registrado user = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			user = Usuario_RegistradoDAO.getUsuario_RegistradoByORMID(id_usuario);
			Usuario_RegistradoDAO.delete(user);
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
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