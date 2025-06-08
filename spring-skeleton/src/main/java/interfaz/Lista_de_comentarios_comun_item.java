package interfaz;

import com.vaadin.flow.component.html.IFrame;
import com.vaadin.flow.component.html.Image;

import basededatos.Comentario;
import twitter.MainView.Pantalla;
import vistas.VistaListadecomentarioscomun_item;

public class Lista_de_comentarios_comun_item extends VistaListadecomentarioscomun_item{
//	private Label _numMegusta;
//	private Image _fotoDePerfil;
//	private Label _fechaPublicacion;
//	private Label _contenidoComentario;
//	private Button _nickB;
	public Lista_de_comentarios_comun _listadecomentarioscomun;
	public Ver_perfil_de_Usuario _verperfildeUsuario;

	public Comentario c;
	public Lista_de_comentarios_comun_item(Lista_de_comentarios_comun listadecomentarioscomun, Comentario c) {
		this._listadecomentarioscomun = listadecomentarioscomun;
		this.c = c;
		this.getDocumentoContent_LY().setVisible(false);
		Image imgAdminMG = new Image("https://tse2.mm.bing.net/th?id=OIP.VcofcgNgYt2Cb1PW5K-VhgHaHa&pid=Api&P=0&h=180", null);
		imgAdminMG.setWidth("40px");
		imgAdminMG.setHeight("40px");
		this.getMeGustaImagenAdminIMG().add(imgAdminMG); // getMeGustaImagenAdminIMG en verdad es un LY Horizontal
		
		Image img = new Image(this.c.getPublicado_por().getFotoPerfilURL(), null);
		img.setWidth("50px");
		img.setHeight("50px");
		this.getFotoPerfil_LY().add(img);
		this.getNickBT().setText(this.c.getPublicado_por().getNickname());
		this.getFechaPublicacion().setText(this.c.getFechaPublicacion().toString());
		this.getContenidoComentarioLB().setText(this.c.getContenidoComentario());
		if (this.getContenidoComentarioLB().getText().isBlank()) {
			this.getContenidoComentarioLB();
		}
		this.getNumMG().setText("" + this.c.recibe_me_gusta.size());
		
		String tipoDocumento = null;
		basededatos.Documento doc = this.c.getDocumento();
		if (doc != null) {
			tipoDocumento = doc.getTipo();
		}
		
		if (tipoDocumento != null) {
			if (tipoDocumento.equals("IMAGEN")) {
				Image imgComentario = new Image(this.c.getDocumento().getImagenVideoURL(), null);
				imgComentario.setMaxWidth("400px");
				imgComentario.setMaxHeight("200px");
				this.getDocumentoContent_LY().add(imgComentario);
			} else if (tipoDocumento.equals("VIDEO")) {
				IFrame videoFrame = new IFrame(this.c.getDocumento().getImagenVideoURL());
				videoFrame.setMaxWidth("400px");
				videoFrame.setMaxHeight("200px");
				this.getDocumentoContent_LY().add(videoFrame);
			}
			this.getDocumentoContent_LY().setVisible(true);
		}
		
		this.getNickBT().addClickListener(event -> VerperfildeUsuario());
	}
	
	public void VerperfildeUsuario() {
		this._verperfildeUsuario = new Ver_perfil_de_Usuario(this, this.c.getPublicado_por());
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._verperfildeUsuario.redirigirVerPerfilUsuario());
	}
}