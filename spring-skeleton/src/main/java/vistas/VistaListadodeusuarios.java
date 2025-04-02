package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listadodeusuarios")
@JsModule("./views/vista-listadodeusuarios.ts")
public class VistaListadodeusuarios extends LitTemplate {

    @Id("contenido")
	private Element contenido;

	public VistaListadodeusuarios() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getContenido() {
		return contenido;
	}

	public void setContenido(Element contenido) {
		this.contenido = contenido;
	}

}