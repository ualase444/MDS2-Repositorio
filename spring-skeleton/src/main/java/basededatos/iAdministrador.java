package basededatos;

import java.util.Date;

import diagrama_BD.Administrador;
import diagrama_BD.Usuario_Registrado;
import diagrama_BD.Tweet;

public interface iAdministrador {

	public Administrador banear(int id_administrador, int id_usuarioBaneado, int duracionBaneo, Date fechaInicioBaneo);

	public void eliminarUsuario(int id_usuario);

	public Usuario_Registrado[] cargarUsuarios();

	public Tweet[] cargarTweets();
}