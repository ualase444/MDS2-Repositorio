package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaVertweetcomun;

public class Ver_tweet_comun extends VistaVertweetcomun{
//	private Image _fotoDePerfil;
//	private Button _nick;
//	private Label _fechDePublicacion;
//	private Label _contenidoTweet;
//	private Button _comentariosB;
//	private Label _numComentarios;
//	private Label _numRetweets;
//	private Label _numMegusta;
	public Lista_de_comentarios _listadecomentarios;
	public Ver_perfil_de_Usuario _verperfildeUsuario;
	public Encabezado _encabezado;
	
	public basededatos.Tweet t;
	public Ver_tweet_comun(basededatos.Tweet t) {
		this.t = t;
		Encabezado();
		Listadecomentarios();
	}
	
	public void Listadecomentarios() {
		this._listadecomentarios = new Lista_de_comentarios(this, this.t);
		this.getComentariosContent().as(VerticalLayout.class).add(this._listadecomentarios.redirigir_Lista_Comentarios());
	}

	public void VerperfildeUsuario() {
		throw new UnsupportedOperationException();
	}

	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}