package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.dom.Element;

@Tag("vista-vertweetcomun")
@JsModule("./views/vista-vertweetcomun.ts")
public class VistaVertweetcomun extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("nickBT")
	private Button nickBT;
	@Id("fechaPublicacionLabel")
	private Label fechaPublicacionLabel;
	@Id("papeleraBT")
	private Button papeleraBT;
	@Id("contenidoTweetLabel")
	private Label contenidoTweetLabel;
	@Id("comentariosBT")
	private Button comentariosBT;
	@Id("numComentariosLabel")
	private Label numComentariosLabel;
	@Id("retweetUserRegistradoBT")
	private Button retweetUserRegistradoBT;
	@Id("imagenRetweetAdminIMG")
	private Image imagenRetweetAdminIMG;
	@Id("retweetUserNoRegistradoBT")
	private Button retweetUserNoRegistradoBT;
	@Id("meGustaUserRegistradoBT")
	private Button meGustaUserRegistradoBT;
	@Id("meGustaUserNoRegistradoBT")
	private Button meGustaUserNoRegistradoBT;
	@Id("meGustaImagenAdminIMG")
	private Image meGustaImagenAdminIMG;
	@Id("numMeGustaLabel")
	private Label numMeGustaLabel;
	@Id("textoComentarioTF")
	private TextField textoComentarioTF;
	@Id("URLImagenVideoTF")
	private TextField uRLImagenVideoTF;
	@Id("publicarComentarioUR")
	private Button publicarComentarioUR;
	@Id("publicarComentarioUNR")
	private Button publicarComentarioUNR;
	@Id("comentariosContent")
	private Element comentariosContent;
	@Id("fotoPerfil_LY")
	private HorizontalLayout fotoPerfil_LY;
	@Id("numRTLabel")
	private Label numRTLabel;
	@Id("documentoContent_LY")
	private HorizontalLayout documentoContent_LY;
	@Id("retweetContent_LY")
	private HorizontalLayout retweetContent_LY;

	public VistaVertweetcomun() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public Button getNickBT() {
		return nickBT;
	}

	public void setNickBT(Button nickBT) {
		this.nickBT = nickBT;
	}

	public Label getFechaPublicacionLabel() {
		return fechaPublicacionLabel;
	}

	public void setFechaPublicacionLabel(Label fechaPublicacionLabel) {
		this.fechaPublicacionLabel = fechaPublicacionLabel;
	}

	public Button getPapeleraBT() {
		return papeleraBT;
	}

	public void setPapeleraBT(Button papeleraBT) {
		this.papeleraBT = papeleraBT;
	}

	public Label getContenidoTweetLabel() {
		return contenidoTweetLabel;
	}

	public void setContenidoTweetLabel(Label contenidoTweetLabel) {
		this.contenidoTweetLabel = contenidoTweetLabel;
	}

	public Button getComentariosBT() {
		return comentariosBT;
	}

	public void setComentariosBT(Button comentariosBT) {
		this.comentariosBT = comentariosBT;
	}

	public Label getNumComentariosLabel() {
		return numComentariosLabel;
	}

	public void setNumComentariosLabel(Label numComentariosLabel) {
		this.numComentariosLabel = numComentariosLabel;
	}

	public Button getRetweetUserRegistradoBT() {
		return retweetUserRegistradoBT;
	}

	public void setRetweetUserRegistradoBT(Button retweetUserRegistradoBT) {
		this.retweetUserRegistradoBT = retweetUserRegistradoBT;
	}

	public Image getImagenRetweetAdminIMG() {
		return imagenRetweetAdminIMG;
	}

	public void setImagenRetweetAdminIMG(Image imagenRetweetAdminIMG) {
		this.imagenRetweetAdminIMG = imagenRetweetAdminIMG;
	}

	public Button getRetweetUserNoRegistradoBT() {
		return retweetUserNoRegistradoBT;
	}

	public void setRetweetUserNoRegistradoBT(Button retweetUserNoRegistradoBT) {
		this.retweetUserNoRegistradoBT = retweetUserNoRegistradoBT;
	}

	public Label getNumRTLabel() {
		return numRTLabel;
	}

	public void setNumRTLabel(Label numRTLabel) {
		this.numRTLabel = numRTLabel;
	}

	public Button getMeGustaUserRegistradoBT() {
		return meGustaUserRegistradoBT;
	}

	public void setMeGustaUserRegistradoBT(Button meGustaUserRegistradoBT) {
		this.meGustaUserRegistradoBT = meGustaUserRegistradoBT;
	}

	public Button getMeGustaUserNoRegistradoBT() {
		return meGustaUserNoRegistradoBT;
	}

	public void setMeGustaUserNoRegistradoBT(Button meGustaUserNoRegistradoBT) {
		this.meGustaUserNoRegistradoBT = meGustaUserNoRegistradoBT;
	}

	public Image getMeGustaImagenAdminIMG() {
		return meGustaImagenAdminIMG;
	}

	public void setMeGustaImagenAdminIMG(Image meGustaImagenAdminIMG) {
		this.meGustaImagenAdminIMG = meGustaImagenAdminIMG;
	}

	public Label getNumMeGustaLabel() {
		return numMeGustaLabel;
	}

	public void setNumMeGustaLabel(Label numMeGustaLabel) {
		this.numMeGustaLabel = numMeGustaLabel;
	}

	public TextField getTextoComentarioTF() {
		return textoComentarioTF;
	}

	public void setTextoComentarioTF(TextField textoComentarioTF) {
		this.textoComentarioTF = textoComentarioTF;
	}

	public TextField getuRLImagenVideoTF() {
		return uRLImagenVideoTF;
	}

	public void setuRLImagenVideoTF(TextField uRLImagenVideoTF) {
		this.uRLImagenVideoTF = uRLImagenVideoTF;
	}

	public Button getPublicarComentarioUR() {
		return publicarComentarioUR;
	}

	public void setPublicarComentarioUR(Button publicarComentarioUR) {
		this.publicarComentarioUR = publicarComentarioUR;
	}

	public Button getPublicarComentarioUNR() {
		return publicarComentarioUNR;
	}

	public void setPublicarComentarioUNR(Button publicarComentarioUNR) {
		this.publicarComentarioUNR = publicarComentarioUNR;
	}

	public Element getComentariosContent() {
		return comentariosContent;
	}

	public void setComentariosContent(Element comentariosContent) {
		this.comentariosContent = comentariosContent;
	}

	public HorizontalLayout getFotoPerfil_LY() {
		return fotoPerfil_LY;
	}

	public void setFotoPerfil_LY(HorizontalLayout fotoPerfil_LY) {
		this.fotoPerfil_LY = fotoPerfil_LY;
	}

	public HorizontalLayout getDocumentoContent_LY() {
		return documentoContent_LY;
	}

	public void setDocumentoContent_LY(HorizontalLayout documentoContent_LY) {
		this.documentoContent_LY = documentoContent_LY;
	}

	public HorizontalLayout getRetweetContent_LY() {
		return retweetContent_LY;
	}

	public void setRetweetContent_LY(HorizontalLayout retweetContent_LY) {
		this.retweetContent_LY = retweetContent_LY;
	}
	
}