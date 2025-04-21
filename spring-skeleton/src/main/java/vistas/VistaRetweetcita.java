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
	@Id("fotoPerfil_IMG")
	private Image fotoPerfil_IMG;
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

	public VistaRetweetcita() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public Image getFotoPerfil_IMG() {
		return fotoPerfil_IMG;
	}

	public void setFotoPerfil_IMG(Image fotoPerfil_IMG) {
		this.fotoPerfil_IMG = fotoPerfil_IMG;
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