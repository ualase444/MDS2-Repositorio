package interfaz;

import java.util.Vector;

import vistas.VistaListadehashtagsiniciousuarionoregistrado;

public class Lista_de_Hashtags_Inicio_Usuario_No_Registrado extends VistaListadehashtagsiniciousuarionoregistrado{
	public Usuario_No_Registrado _usuarioNoRegistrado;
	public Vector<Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item> _item = new Vector<Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item>();

	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado(Usuario_No_Registrado usuarioNoRegistrado) {
		this._usuarioNoRegistrado = usuarioNoRegistrado;
	}
	
}