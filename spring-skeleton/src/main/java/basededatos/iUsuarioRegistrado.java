package basededatos;

import diagrama_BD.Usuario_Registrado;

import java.util.Date;

import diagrama_BD.Hashtag;

public interface iUsuarioRegistrado {

	public Usuario_Registrado modificarPerfilSimple(int aId_usuario, String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aContrasena);

	public Usuario_Registrado modificarPerfilCompleto(int aId_usuario, String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aCorreoElectronico, String aContrasena);

	public Usuario_Registrado publicarTweet(int aId_usuario, String aContenidoTweet, Date aFechaPublicacion, String aURLDocumento, String aTipoDocumento, String[] aHashtags, String[] aMenciones);

	public Usuario_Registrado publicarComentario(int aId_usuario, String aContenidoComentario, String aURLDocumento, Date aFechaPublicacion);

	public Usuario_Registrado seguir(int aId_usuario, int aId_usuarioSeguido, Date aFechaSeguimiento);

	public boolean eliminarPerfil(int aId_usuario);

	public Usuario_Registrado darMeGustaTweet(int aId_usuario, int aId_tweet);

	public Usuario_Registrado bloquear(int aId_usuario, int aId_usuarioBloqueado);

	public Usuario_Registrado darRetweet(int aId_usuario, int aId_tweet, Date aFechaPublicacion);

	public Usuario_Registrado publicarRetweet(int aId_usuario, int aId_tweetRetweeteado, String aContenidoRetweet, String aURLDocumento, String aTipoDocumento, Date aFechaPublicacion, String[] aHashtags, String[] aMenciones);

	public Usuario_Registrado[] cargarUsuarios();

	public Hashtag[] cargarHashtags();

	public Usuario_Registrado darMeGustaComentario(int aId_usuario, int aId_comentario);
}