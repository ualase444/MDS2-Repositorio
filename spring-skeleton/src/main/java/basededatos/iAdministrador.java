package basededatos;

import java.util.Date;
import java.util.List;

import diagrama_bd.Administrador;
import diagrama_bd.Tweet;
import diagrama_bd.Usuario_Registrado;

public interface iAdministrador {

	public Administrador banear(int id_administrador, int id_usuarioBaneado, int duracionBaneo, Date fechaInicioBaneo);

	public void eliminarUsuario(int id_usuario);

	public diagrama_bd.Usuario_Registrado[] cargarUsuarios();

	public diagrama_bd.Tweet[] cargarTweets();

	public void eliminarTweet(int id_tweet);
	
	public void eliminarComentario(int id_comentario);
}