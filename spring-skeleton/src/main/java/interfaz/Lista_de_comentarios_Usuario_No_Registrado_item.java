package interfaz;

import basededatos.Comentario;
import twitter.MainView.Pantalla;

public class Lista_de_comentarios_Usuario_No_Registrado_item extends Lista_de_comentarios_comun_item {

	//	private Button _megustaB;
//	private Label _numMegusta;
	public Lista_de_comentarios_Usuario_No_Registrado _listadecomentariosUsuarioNoRegistrado;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;

	public Lista_de_comentarios_Usuario_No_Registrado_item(Lista_de_comentarios_Usuario_No_Registrado listadecomentariosUsuarioNoRegistrado, Comentario c) {
		super(listadecomentariosUsuarioNoRegistrado, c);
		this.getPapeleraBT().setVisible(false);
		this.getMeGustaImagenAdminIMG().setVisible(false);
		this.getMeGusta_UR_BT().setVisible(false);
		
		this.getMeGusta_UNR_BT().addClickListener(event -> IniciarSesion());
	}
	
	public void IniciarSesion() {
		this._iniciarSesion = new Iniciar_Sesion(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._iniciarSesion);
	}
}