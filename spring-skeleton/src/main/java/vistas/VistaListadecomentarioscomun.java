package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listadecomentarioscomun")
@JsModule("./views/vista-listadecomentarioscomun.ts")
public class VistaListadecomentarioscomun extends LitTemplate {

    @Id("contenido")
	private Element contenido;

	public VistaListadecomentarioscomun() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getContenido() {
		return contenido;
	}

	public void setContenido(Element contenido) {
		this.contenido = contenido;
	}

}