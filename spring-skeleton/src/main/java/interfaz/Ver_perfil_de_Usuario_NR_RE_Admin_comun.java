package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import diagrama_bd.Usuario_Autentificado;

public class Ver_perfil_de_Usuario_NR_RE_Admin_comun extends Ver_perfil_de_Usuario_comun {
//	private Button _listadoDeTweetsPropiosB;
//	private Button _listadoDeTweetsMegustaB;
//	private Label _descripcion;
//	private Label _fechaDeRegistro;
//	private Label _seguidores;
//	private Label _numSeguidores;
//	private Label _seguidos;
//	private Label _numSeguidos;
	public Lista_de_tweets _listadetweets;

	public Ver_perfil_de_Usuario_NR_RE_Admin_comun(diagrama_bd.Usuario_Registrado u){
		super(u);
		this._listadetweets = new Lista_de_tweets(this);
		this.getDescripcion_LB().setText(u.getDescripcion());
//		Falta añadir fecha registro a la base de datos
//		this.getFechaRegistro_LB().setText(null);
		Listadetweets();
		this.getTweets_BT().addClickListener(event -> Tweets());
		this.getTweetsMeGusta_BT().addClickListener(event -> Megusta());
	}
	
	public void Listadetweets() {
		this.getListadoTweetsContent().as(VerticalLayout.class).add(this._listadetweets.redirigir_Lista_Tweets());
	}

	public void Tweets() {
		throw new UnsupportedOperationException();
	}

	public void Megusta() {
		throw new UnsupportedOperationException();
	}
}