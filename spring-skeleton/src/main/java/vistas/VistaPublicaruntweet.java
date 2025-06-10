package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.button.Button;

@Tag("vista-publicaruntweet")
@JsModule("./views/vista-publicaruntweet.ts")
public class VistaPublicaruntweet extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("textoTweetTextArea")
	private TextArea textoTweetTextArea;
	@Id("URLImagenVideoTF")
	private TextField uRLImagenVideoTF;
	@Id("publicarBT")
	private Button publicarBT;
	@Id("imagenUser_LY")
	private HorizontalLayout imagenUser_LY;

	public VistaPublicaruntweet() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public HorizontalLayout getImagenUser_LY() {
		return imagenUser_LY;
	}

	public void setImagenUser_LY(HorizontalLayout imagenUser_LY) {
		this.imagenUser_LY = imagenUser_LY;
	}

	public TextArea getTextoTweetTextArea() {
		return textoTweetTextArea;
	}

	public void setTextoTweetTextArea(TextArea textoTweetTextArea) {
		this.textoTweetTextArea = textoTweetTextArea;
	}

	public TextField getuRLImagenVideoTF() {
		return uRLImagenVideoTF;
	}

	public void setuRLImagenVideoTF(TextField uRLImagenVideoTF) {
		this.uRLImagenVideoTF = uRLImagenVideoTF;
	}

	public Button getPublicarBT() {
		return publicarBT;
	}

	public void setPublicarBT(Button publicarBT) {
		this.publicarBT = publicarBT;
	}
	
}