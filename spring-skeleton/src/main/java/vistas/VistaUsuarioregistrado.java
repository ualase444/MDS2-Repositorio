package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.button.Button;

@Tag("vista-usuarioregistrado")
@JsModule("./views/vista-usuarioregistrado.ts")
public class VistaUsuarioregistrado extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("MuralTweetsContent")
	private Element muralTweetsContent;
	@Id("listadoDeHashtagsBT")
	private Button listadoDeHashtagsBT;
	@Id("listadoDeUsuariosBT")
	private Button listadoDeUsuariosBT;
	@Id("listadoHG_US_Content")
	private Element listadoHG_US_Content;
	@Id("publicarTweetBT")
	private Button publicarTweetBT;

	public VistaUsuarioregistrado() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public Element getMuralTweetsContent() {
		return muralTweetsContent;
	}

	public void setMuralTweetsContent(Element muralTweetsContent) {
		this.muralTweetsContent = muralTweetsContent;
	}

	public Button getListadoDeHashtagsBT() {
		return listadoDeHashtagsBT;
	}

	public void setListadoDeHashtagsBT(Button listadoDeHashtagsBT) {
		this.listadoDeHashtagsBT = listadoDeHashtagsBT;
	}

	public Button getListadoDeUsuariosBT() {
		return listadoDeUsuariosBT;
	}

	public void setListadoDeUsuariosBT(Button listadoDeUsuariosBT) {
		this.listadoDeUsuariosBT = listadoDeUsuariosBT;
	}

	public Element getListadoHG_US_Content() {
		return listadoHG_US_Content;
	}

	public void setListadoHG_US_Content(Element listadoHG_US_Content) {
		this.listadoHG_US_Content = listadoHG_US_Content;
	}

	public Button getPublicarTweetBT() {
		return publicarTweetBT;
	}

	public void setPublicarTweetBT(Button publicarTweetBT) {
		this.publicarTweetBT = publicarTweetBT;
	}

}