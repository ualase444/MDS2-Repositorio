package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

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

	public Ver_perfil_de_Usuario_NR_RE_Admin_comun(basededatos.Usuario_Registrado u){
		super(u);
		this._listadetweets = new Lista_de_tweets(this);
		this.getMensajeBloqueado_LY().setVisible(false);
		this.getDescripcion_LB().setText(u.getDescripcion());
		this.getFechaRegistro_LB().setText(u.getFechaDeRegistro().toString());
		this.getNumSeguidores_LB().setText("" + this.u.getSeguidoresUsuario_registrados().length);
		this.getNumSeguidos_LB().setText("" + this.u.getSeguidosUsuario_registrados().length);
		Listadetweets();
		this.getTweets_BT().addClickListener(event -> Tweets());
		this.getTweetsMeGusta_BT().addClickListener(event -> Megusta());
	}
	
	public void Listadetweets() {
		this.getListadoTweetsContent().as(VerticalLayout.class).add(this._listadetweets.redirigir_Lista_Tweets(this.u, 0, null));
	}

	public void Tweets() {
		this.getListadoTweetsContent().removeAllChildren();
		this.getListadoTweetsContent().as(VerticalLayout.class).add(this._listadetweets.redirigir_Lista_Tweets(this.u, 0, null));
	}

	public void Megusta() {
		this.getListadoTweetsContent().removeAllChildren();
		this.getListadoTweetsContent().as(VerticalLayout.class).add(this._listadetweets.redirigir_Lista_Tweets(this.u, 1, null));
	}
}