package interfaz;

import diagrama_BD.Comentario;
import vistas.VistaListadecomentarioscomun_item;

public class Lista_de_comentarios_comun_item extends VistaListadecomentarioscomun_item{
//	private Label _numMegusta;
//	private Image _fotoDePerfil;
//	private Label _fechaPublicacion;
//	private Label _contenidoComentario;
//	private Button _nickB;
	public Lista_de_comentarios_comun _listadecomentarioscomun;
	public Ver_perfil_de_Usuario _verperfildeUsuario;

	public Comentario c;
	public Lista_de_comentarios_comun_item(Lista_de_comentarios_comun listadecomentarioscomun, Comentario c) {
		this._listadecomentarioscomun = listadecomentarioscomun;
		this.c = c;
	}
	
	public void VerperfildeUsuario() {
		throw new UnsupportedOperationException();
	}
}