package interfaz;

import basededatos.Comentario;
import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;

public class Lista_de_comentarios_Administrador_item extends Lista_de_comentarios_comun_item {

	//	private Button _eliminarComentario;
//	private Image _meGusta;
	public Lista_de_comentarios_Administrador _listadecomentariosAdministrador;

	public Lista_de_comentarios_Administrador_item(Lista_de_comentarios_Administrador listadecomentariosAdministrador, Comentario c) {
		super(listadecomentariosAdministrador, c);
		this.getMeGusta_UNR_BT().setVisible(false);
		this.getMeGusta_UR_BT().setVisible(false);
		
		this.getPapeleraBT().addClickListener(event -> Eliminarcomentario());
	}
	
	public void Eliminarcomentario() {
		Usuario.iAdministrador.eliminarComentario(this.c.getId_comentario());
		Administrador inicioAdmin = new Administrador((MainView) (Pantalla.MainView));
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(inicioAdmin);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
	}
}