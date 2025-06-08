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
	@Id("ListaTweetsContent")
	private Element listaTweetsContent;
	public VistaAdministrador() {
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

}