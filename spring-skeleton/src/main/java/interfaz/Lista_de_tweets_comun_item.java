package interfaz;

import com.vaadin.flow.component.html.IFrame;
import com.vaadin.flow.component.html.Image;

import twitter.MainView.Pantalla;
import vistas.VistaListadetweetscomun_item;

public class Lista_de_tweets_comun_item extends VistaListadetweetscomun_item{
//	private Button _nick;
//	private Label _fechaDePublicacion;
//	private Image _fotoDePerfil;
//	private Label _contenidoTweet;
//	private Button _comentariosB;
//	private Label _numComentarios;
//	private Label _numMegusta;
//	private Label _numRetweets;
	public Lista_de_tweets_comun _listadetweetscomun;
	public Ver_tweet _vertweet;
	public Ver_perfil_de_Usuario _verperfildeUsuario;

	public basededatos.Tweet t;
	public Lista_de_tweets_comun_item(Lista_de_tweets_comun listadetweetscomun, basededatos.Tweet t) {
		this._listadetweetscomun = listadetweetscomun;
		this.t = t;
		this.getDocumentoContent_LY().setVisible(false);
		this.getRetweetContent_LY().setMaxWidth("600px");
		this.getRetweetContent_LY().setMaxHeight("400px");
		this.getRetweetContent_LY().setVisible(false);
		
		Image img = new Image(this.t.getPublicado_por().getFotoPerfilURL(), null);
		img.setWidth("50px");
		img.setHeight("50px");
		this.getFotoPerfil_LY().add(img);
		this.getNickBT().setText(this.t.getPublicado_por().getNickname());
		this.getFechaPublicacion().setText(this.t.getFechaPublicacion().toString());
		this.getContenidoTweet().setText(this.t.getContenidoTweet());
		if (this.getContenidoTweet().getText().isBlank()) {
			this.getContenidoTweet().setVisible(false);
		}
		this.getNumCom().setText("" + this.t.tiene.size());
		this.getNumRT().setText("" + this.t.retweets.size());
		this.getNumMG().setText("" + this.t.recibe_me_gusta.size());
		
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
		this.getComentariosBT().addClickListener(event -> Vertweet());
	}
	
	public void Vertweet() {
		this._vertweet = new Ver_tweet(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._vertweet.redirigir_Ver_Tweet());
	}

	public void VerperfildeUsuario() {
		this._verperfildeUsuario = new Ver_perfil_de_Usuario(this, this.t.getPublicado_por());
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._verperfildeUsuario.redirigirVerPerfilUsuario());
	}
}