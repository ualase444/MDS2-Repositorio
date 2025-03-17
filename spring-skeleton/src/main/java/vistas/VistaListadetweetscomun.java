package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listadetweetscomun")
@JsModule("./views/vista-listadetweetscomun.ts")
public class VistaListadetweetscomun extends LitTemplate {

	@Id("contenido")
	private Element contenido;

	public VistaListadetweetscomun() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getContenido() {
		return contenido;
	}

	public void setContenido(Element contenido) {
		this.contenido = contenido;
	}

}