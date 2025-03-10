package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;

@Tag("vista-administrador")
@JsModule("./views/vista-administrador.ts")
public class VistaAdministrador extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("ListaTweets1Content")
	private Element listaTweets1Content;
	@Id("ListaTweets2Content")
	private Element listaTweets2Content;

	public VistaAdministrador() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public Element getListaTweets1Content() {
		return listaTweets1Content;
	}

	public void setListaTweets1Content(Element listaTweets1Content) {
		this.listaTweets1Content = listaTweets1Content;
	}

	public Element getListaTweets2Content() {
		return listaTweets2Content;
	}

	public void setListaTweets2Content(Element listaTweets2Content) {
		this.listaTweets2Content = listaTweets2Content;
	}
}