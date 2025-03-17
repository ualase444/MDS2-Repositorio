package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;

@Tag("vista-listadecomentarioscomun_item")
@JsModule("./views/vista-listadecomentarioscomun_item.ts")
public class VistaListadecomentarioscomun_item extends LitTemplate {

    @Id("imagenUser")
	private Image imagenUser;
	@Id("fechaPublicacion")
	private Label fechaPublicacion;
	@Id("nickBT")
	private Button nickBT;
	@Id("papeleraBT")
	private Button papeleraBT;
	@Id("ContenidoTweet")
	private Label contenidoTweet;
	@Id("meGustaBT")
	private Button meGustaBT;
	@Id("numMG")
	private Label numMG;

	public VistaListadecomentarioscomun_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Image getImagenUser() {
		return imagenUser;
	}

	public void setImagenUser(Image imagenUser) {
		this.imagenUser = imagenUser;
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

	public Button getPapeleraBT() {
		return papeleraBT;
	}

	public void setPapeleraBT(Button papeleraBT) {
		this.papeleraBT = papeleraBT;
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

	public Label getNumMG() {
		return numMG;
	}

	public void setNumMG(Label numMG) {
		this.numMG = numMG;
	}

}