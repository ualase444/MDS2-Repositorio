package interfaz;

import com.vaadin.flow.component.html.Image;

import basededatos.Comentario;
import twitter.MainView.Usuario;

public class Lista_de_comentarios_Usuario_Registrado_item extends Lista_de_comentarios_comun_item {

	//	private Button _darMegusta;
	public Lista_de_comentarios_Usuario_Registrado _listadecomentariosUsuarioRegistrado;

	public Lista_de_comentarios_Usuario_Registrado_item(Lista_de_comentarios_Usuario_Registrado listadecomentariosUsuarioRegistrado, Comentario c) {
		super(listadecomentariosUsuarioRegistrado, c);
		this.getPapeleraBT().setVisible(false);
		this.getMeGusta_UNR_BT().setVisible(false);
		if (this.c.getPublicado_por().equals(Usuario.user)) {
			this.getMeGusta_UR_BT().setVisible(false);
		} else
			this.getMeGustaImagenAdminIMG().setVisible(false);
		
		boolean estaMeGusta = false;
		basededatos.Comentario[] comentariosMg = Usuario.user.me_gusta_Comentarios.toArray();
		for (int i = 0; i < comentariosMg.length; i++) {
			if (this.c.getId_comentario() == comentariosMg[i].getId_comentario()) {
				estaMeGusta = true;
				break;
			}
		}
		if (estaMeGusta) {
			Image img = new Image("https://static.vecteezy.com/system/resources/previews/011/729/444/non_2x/red-heart-icon-free-png.png", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getMeGusta_UR_BT().setIcon(img);
		} else {
			Image img = new Image("https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg", null);
			img.setWidth("40px");
			img.setHeight("40px");
			this.getMeGusta_UR_BT().setIcon(img);
		}
		
		this.getMeGusta_UR_BT().addClickListener(event -> Megustacomentario());
	}
	
	public void Megustacomentario() {
		boolean estaMeGusta = false;
		basededatos.Comentario[] comentariosMg = Usuario.user.me_gusta_Comentarios.toArray();
		for (int i = 0; i < comentariosMg.length; i++) {
			if (this.c.getId_comentario() == comentariosMg[i].getId_comentario()) {
				estaMeGusta = true;
				break;
			}
		}
		if (estaMeGusta) {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.eliminarMgComentario(Usuario.user.getId_usuario(), this.c.getId_comentario());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.c = Usuario.iUsuarioRegistrado.obtenerComentarioByID(this.c.getId_comentario());
				Image img = new Image("https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg", null);
				img.setWidth("40px");
				img.setHeight("40px");
				this.getMeGusta_UR_BT().setIcon(img);
				this.getNumMG().setText("" + this.c.recibe_me_gusta.size());
			}			
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.darMeGustaComentario(Usuario.user.getId_usuario(), this.c.getId_comentario());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.c = Usuario.iUsuarioRegistrado.obtenerComentarioByID(this.c.getId_comentario());
				Image img = new Image("https://static.vecteezy.com/system/resources/previews/011/729/444/non_2x/red-heart-icon-free-png.png", null);
				img.setWidth("40px");
				img.setHeight("40px");
				this.getMeGusta_UR_BT().setIcon(img);
				this.getNumMG().setText("" + this.c.recibe_me_gusta.size());
			}
		}
	}
}