package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;

@Tag("vista-accederahashtag")
@JsModule("./views/vista-accederahashtag.ts")
public class VistaAccederahashtag extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("listaTweetsContent")
	private Element listaTweetsContent;
	@Id("listaHashtagsContent")
	private Element listaHashtagsContent;

	public VistaAccederahashtag() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public Element getListaTweetsContent() {
		return listaTweetsContent;
	}

	public void setListaTweetsContent(Element listaTweetsContent) {
		this.listaTweetsContent = listaTweetsContent;
	}

	public Element getListaHashtagsContent() {
		return listaHashtagsContent;
	}

	public void setListaHashtagsContent(Element listaHashtagsContent) {
		this.listaHashtagsContent = listaHashtagsContent;
	}
	
}