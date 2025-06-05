package interfaz;

import basededatos.Comentario;

public class Lista_de_comentarios_Administrador_item extends Lista_de_comentarios_comun_item {

	//	private Button _eliminarComentario;
//	private Image _meGusta;
	public Lista_de_comentarios_Administrador _listadecomentariosAdministrador;

	public Lista_de_comentarios_Administrador_item(Lista_de_comentarios_Administrador listadecomentariosAdministrador, Comentario c) {
		super(listadecomentariosAdministrador, c);
		this.getMeGusta_UNR_BT().setVisible(false);
		this.getMeGusta_UR_BT().setVisible(false);
	}
	
	public void Eliminarcomentario() {
		throw new UnsupportedOperationException();
	}
}