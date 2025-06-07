package interfaz;

import com.vaadin.flow.component.html.Image;

import twitter.MainView.Pantalla;
import vistas.VistaListadodeusuarios_item;

public class Listado_de_Usuarios_item extends VistaListadodeusuarios_item{
//	private Image _fotoDePerfil;
//	private Button _nick;
	public Listado_de_Usuarios _listadodeUsuarios;
	public Ver_perfil_de_Usuario _verperfildeUsuario;

	public basededatos.Usuario_Registrado u;
	public Listado_de_Usuarios_item(Listado_de_Usuarios listadodeUsuarios, basededatos.Usuario_Registrado u) {
		this._listadodeUsuarios = listadodeUsuarios;
		this.u = u;
		Image img = new Image(this.u.getFotoPerfilURL(), null);
		img.setWidth("40px");
		img.setHeight("40px");
		this.getFotoPerfil_LY().add(img);
		this.getNickBT().setText(this.u.getNickname());
		this.getNickBT().addClickListener(event -> VerperfildeUsuario());
	}
	
	public void VerperfildeUsuario() {
		Ver_perfil_de_Usuario verPerfilUsuario = new Ver_perfil_de_Usuario(this, this.u);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(verPerfilUsuario.redirigirVerPerfilUsuario());
	}
}