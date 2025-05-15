package basededatos;

import java.util.Date;

import diagrama_BD.Administrador;
import diagrama_BD.Usuario_Registrado;
import diagrama_BD.Tweet;

public interface iAdministrador {

	public Administrador banear(int aId_administrador, int aId_usuarioBaneado, int aDuracionBaneo, Date aFechaInicioBaneo);

	public Administrador eliminarUsuario(int aId_usuario);

	public Usuario_Registrado[] cargarUsuarios();

	public Tweet[] cargarTweets();
}