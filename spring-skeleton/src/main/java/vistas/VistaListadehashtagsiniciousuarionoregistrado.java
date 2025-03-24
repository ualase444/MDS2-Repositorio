package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listadehashtagsiniciousuarionoregistrado")
@JsModule("./views/vista-listadehashtagsiniciousuarionoregistrado.ts")
public class VistaListadehashtagsiniciousuarionoregistrado extends LitTemplate {

    @Id("contenido")
	private Element contenido;

	public VistaListadehashtagsiniciousuarionoregistrado() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getContenido() {
		return contenido;
	}

	public void setContenido(Element contenido) {
		this.contenido = contenido;
	}
}