/**
 * "Visual Paradigm: DO NOT MODIFY THIS FILE!"
 * 
 * This is an automatic generated file. It will be regenerated every time 
 * you generate persistence class.
 * 
 * Modifying its content may cause the program not work, or your work may lost.
 */

/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package diagrama_bd;

public class Usuario_Autentificado {
	public Usuario_Autentificado() {
	}
	
	private int id_usuario;
	
	private String nickname;
	
	private String contrasena;
	
	private void setId_usuario(int value) {
		this.id_usuario = value;
	}
	
	public int getId_usuario() {
		return id_usuario;
	}
	
	public int getORMID() {
		return getId_usuario();
	}
	
	public void setNickname(String value) {
		this.nickname = value;
	}
	
	public String getNickname() {
		return nickname;
	}
	
	public void setContrasena(String value) {
		this.contrasena = value;
	}
	
	public String getContrasena() {
		return contrasena;
	}
	
	public String toString() {
		return String.valueOf(getId_usuario());
	}
	
}
