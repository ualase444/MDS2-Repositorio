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
	@Id("contenidoTweet")
	private Label contenidoTweet;
	@Id("numRT")
	private Label numRT;
	@Id("numMG")
	private Label numMG;
	@Id("comentariosBT")
	private Button comentariosBT;
	@Id("retweet_UNR_BT")
	private Button retweet_UNR_BT;
	@Id("imagenRetweetAdminIMG")
	private Image imagenRetweetAdminIMG;
	@Id("retweet_UR_BT")
	private Button retweet_UR_BT;
	@Id("meGusta_UNR_BT")
	private Button meGusta_UNR_BT;
	@Id("meGustaImagenAdminIMG")
	private Image meGustaImagenAdminIMG;
	@Id("meGusta_UR_BT")
	private Button meGusta_UR_BT;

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

	public Label getContenidoTweet() {
		return contenidoTweet;
	}

	public void setContenidoTweet(Label contenidoTweet) {
		this.contenidoTweet = contenidoTweet;
	}

	public Label getNumRT() {
		return numRT;
	}

	public void setNumRT(Label numRT) {
		this.numRT = numRT;
	}

	public Label getNumMG() {
		return numMG;
	}

	public void setNumMG(Label numMG) {
		this.numMG = numMG;
	}

	public Button getComentariosBT() {
		return comentariosBT;
	}

	public void setComentariosBT(Button comentariosBT) {
		this.comentariosBT = comentariosBT;
	}

	public Button getRetweet_UNR_BT() {
		return retweet_UNR_BT;
	}

	public void setRetweet_UNR_BT(Button retweet_UNR_BT) {
		this.retweet_UNR_BT = retweet_UNR_BT;
	}

	public Image getImagenRetweetAdminIMG() {
		return imagenRetweetAdminIMG;
	}

	public void setImagenRetweetAdminIMG(Image imagenRetweetAdminIMG) {
		this.imagenRetweetAdminIMG = imagenRetweetAdminIMG;
	}

	public Button getRetweet_UR_BT() {
		return retweet_UR_BT;
	}

	public void setRetweet_UR_BT(Button retweet_UR_BT) {
		this.retweet_UR_BT = retweet_UR_BT;
	}

	public Button getMeGusta_UNR_BT() {
		return meGusta_UNR_BT;
	}

	public void setMeGusta_UNR_BT(Button meGusta_UNR_BT) {
		this.meGusta_UNR_BT = meGusta_UNR_BT;
	}

	public Image getMeGustaImagenAdminIMG() {
		return meGustaImagenAdminIMG;
	}

	public void setMeGustaImagenAdminIMG(Image meGustaImagenAdminIMG) {
		this.meGustaImagenAdminIMG = meGustaImagenAdminIMG;
	}

	public Button getMeGusta_UR_BT() {
		return meGusta_UR_BT;
	}

	public void setMeGusta_UR_BT(Button meGusta_UR_BT) {
		this.meGusta_UR_BT = meGusta_UR_BT;
	}

}