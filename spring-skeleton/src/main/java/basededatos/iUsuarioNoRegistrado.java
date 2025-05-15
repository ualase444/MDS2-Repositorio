package basededatos;

import diagrama_BD.Usuario_Registrado;
import diagrama_BD.Administrador;
import diagrama_BD.Hashtag;

public interface iUsuarioNoRegistrado {

	public Usuario_Registrado login(String aNombreUsuario, String aContrasena);

	public Administrador loginAdmin(String aNombreUsuario, String aContrasena);

	public Usuario_Registrado validacionCorreo(String aCorreoElectronico);

	public Usuario_Registrado validacionContrasena(String aContrasena);

	public Usuario_Registrado registrar(String aNickname, String aDescripcion, String aImagenFondoURL, String aFotoPerfilURL, String aCorreoElectronico, String aContrasena);

	public Usuario_Registrado[] cargarUsuarios();

	public Hashtag[] cargarHashtags();
}