package interfaz;

import com.vaadin.flow.component.html.IFrame;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.Pantalla;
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
		this.getDocumentoContent_LY().setVisible(false);
		this.getRetweetContent_LY().setMaxWidth("600px");
		this.getRetweetContent_LY().setMaxHeight("400px");
		this.getRetweetContent_LY().setVisible(false);
		
		Encabezado();
		Listadecomentarios();
		
		Image img = new Image(this.t.getPublicado_por().getFotoPerfilURL(), null);
		img.setWidth("50px");
		img.setHeight("50px");
		this.getFotoPerfil_LY().add(img);
		this.getNickBT().setText(this.t.getPublicado_por().getNickname());
		this.getFechaPublicacionLabel().setText(this.t.getFechaPublicacion().toString());
		this.getContenidoTweetLabel().setText(this.t.getContenidoTweet());
		if (this.getContenidoTweetLabel().getText().isBlank()) {
			this.getContenidoTweetLabel().setVisible(false);
		}
		this.getNumComentariosLabel().setText("" + this.t.tiene.size());
		this.getNumRTLabel().setText("" + this.t.retweets.size());
		this.getNumMeGustaLabel().setText("" + this.t.recibe_me_gusta.size());
		
		String tipoDocumento = null;
		basededatos.Documento doc = this.t.getDocumento();
		if (doc != null) {
			tipoDocumento = doc.getTipo();
		}
		
		if (tipoDocumento != null) {
			if (tipoDocumento.equals("IMAGEN")) {
				Image imgComentario = new Image(this.t.getDocumento().getImagenVideoURL(), null);
				imgComentario.setMaxWidth("400px");
				imgComentario.setMaxHeight("200px");
				this.getDocumentoContent_LY().add(imgComentario);
			} else if (tipoDocumento.equals("VIDEO")) {
				IFrame videoFrame = new IFrame(this.t.getDocumento().getImagenVideoURL());
				videoFrame.setMaxWidth("400px");
				videoFrame.setMaxHeight("200px");
				this.getDocumentoContent_LY().add(videoFrame);
			}
			this.getDocumentoContent_LY().setVisible(true);
		}
		
		this.getNickBT().addClickListener(event -> VerperfildeUsuario());
	}
	
	public void Listadecomentarios() {
		this._listadecomentarios = new Lista_de_comentarios(this, this.t);
		this.getComentariosContent().as(VerticalLayout.class).add(this._listadecomentarios.redirigir_Lista_Comentarios());
	}

	public void VerperfildeUsuario() {
		this._verperfildeUsuario = new Ver_perfil_de_Usuario(this, this.t.getPublicado_por());
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._verperfildeUsuario.redirigirVerPerfilUsuario());
	}

	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}