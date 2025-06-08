package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;

@Tag("vista-retweetcita")
@JsModule("./views/vista-retweetcita.ts")
public class VistaRetweetcita extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("textoTweet_TA")
	private TextArea textoTweet_TA;
	@Id("URLImagenVideo_TA")
	private TextArea uRLImagenVideo_TA;
	@Id("tweetRetweeteadoContent")
	private Element tweetRetweeteadoContent;
	@Id("publicarBT")
	private Button publicarBT;
	@Id("cancelarBT")
	private Button cancelarBT;
	@Id("imagenUser_LY")
	private HorizontalLayout imagenUser_LY;

	public VistaRetweetcita() {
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

	public TextArea getTextoTweet_TA() {
		return textoTweet_TA;
	}

	public void setTextoTweet_TA(TextArea textoTweet_TA) {
		this.textoTweet_TA = textoTweet_TA;
	}

	public Button getPublicarBT() {
		return publicarBT;
	}

	public void setPublicarBT(Button publicarBT) {
		this.publicarBT = publicarBT;
	}

	public TextArea getuRLImagenVideo_TA() {
		return uRLImagenVideo_TA;
	}

	public void setuRLImagenVideo_TA(TextArea uRLImagenVideo_TA) {
		this.uRLImagenVideo_TA = uRLImagenVideo_TA;
	}

	public Element getTweetRetweeteadoContent() {
		return tweetRetweeteadoContent;
	}

	public void setTweetRetweeteadoContent(Element tweetRetweeteadoContent) {
		this.tweetRetweeteadoContent = tweetRetweeteadoContent;
	}

	public Button getCancelarBT() {
		return cancelarBT;
	}

	public void setCancelarBT(Button cancelarBT) {
		this.cancelarBT = cancelarBT;
	}

}