package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;

@Tag("vista-listadetweetscomun_item")
@JsModule("./views/vista-listadetweetscomun_item.ts")
public class VistaListadetweetscomun_item extends LitTemplate {

    @Id("imagenPerfil")
	private Image imagenPerfil;
	@Id("fechaPublicacion")
	private Label fechaPublicacion;
	@Id("nickBT")
	private Button nickBT;
	@Id("numCom")
	private Label numCom;
	@Id("comentariosBT")
	private Button comentariosBT;
	@Id("ContenidoTweet")
	private Label contenidoTweet;
	@Id("meGustaBT")
	private Button meGustaBT;
	@Id("numRT")
	private Label numRT;
	@Id("retweetBT")
	private Button retweetBT;
	@Id("numMG")
	private Label numMG;

	public VistaListadetweetscomun_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Image getImagenPerfil() {
		return imagenPerfil;
	}

	public void setImagenPerfil(Image imagenPerfil) {
		this.imagenPerfil = imagenPerfil;
	}

	public Label getFechaPublicacion() {
		return fechaPublicacion;
	}

	public void setFechaPublicacion(Label fechaPublicacion) {
		this.fechaPublicacion = fechaPublicacion;
	}

	public Button getNickBT() {
		return nickBT;
	}

	public void setNickBT(Button nickBT) {
		this.nickBT = nickBT;
	}

	public Label getNumCom() {
		return numCom;
	}

	public void setNumCom(Label numCom) {
		this.numCom = numCom;
	}

	public Button getComentariosBT() {
		return comentariosBT;
	}

	public void setComentariosBT(Button comentariosBT) {
		this.comentariosBT = comentariosBT;
	}

	public Label getContenidoTweet() {
		return contenidoTweet;
	}

	public void setContenidoTweet(Label contenidoTweet) {
		this.contenidoTweet = contenidoTweet;
	}

	public Button getMeGustaBT() {
		return meGustaBT;
	}

	public void setMeGustaBT(Button meGustaBT) {
		this.meGustaBT = meGustaBT;
	}

	public Label getNumRT() {
		return numRT;
	}

	public void setNumRT(Label numRT) {
		this.numRT = numRT;
	}

	public Button getRetweetBT() {
		return retweetBT;
	}

	public void setRetweetBT(Button retweetBT) {
		this.retweetBT = retweetBT;
	}

	public Label getNumMG() {
		return numMG;
	}

	public void setNumMG(Label numMG) {
		this.numMG = numMG;
	}

}