package interfaz;

import diagrama_BD.Comentario;

public class Lista_de_comentarios_Usuario_Registrado_item extends Lista_de_comentarios_comun_item {

	//	private Button _darMegusta;
	public Lista_de_comentarios_Usuario_Registrado _listadecomentariosUsuarioRegistrado;

	public Lista_de_comentarios_Usuario_Registrado_item(Lista_de_comentarios_Usuario_Registrado listadecomentariosUsuarioRegistrado, Comentario c) {
		super(listadecomentariosUsuarioRegistrado, c);
		this.getPapeleraBT().setVisible(false);
		this.getMeGusta_UNR_BT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
	}
	
	public void Megustacomentario() {
		throw new UnsupportedOperationException();
	}
}