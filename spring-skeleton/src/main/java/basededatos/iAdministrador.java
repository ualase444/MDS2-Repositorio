package basededatos;

import java.util.Date;
import java.util.List;

import diagrama_BD.Administrador;
import diagrama_BD.Usuario_Registrado;
import diagrama_BD.Tweet;

public interface iAdministrador {

	public Administrador banear(int id_administrador, int id_usuarioBaneado, int duracionBaneo, Date fechaInicioBaneo);

	public void eliminarUsuario(int id_usuario);

	public diagrama_BD.Usuario_Registrado[] cargarUsuarios();

	public diagrama_BD.Tweet[] cargarTweets();

	public void eliminarTweet(int id_tweet);
	
	public void eliminarComentario(int id_comentario);
}