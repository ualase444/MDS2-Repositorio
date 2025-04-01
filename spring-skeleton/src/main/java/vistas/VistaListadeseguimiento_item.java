package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listadeseguimiento_item")
@JsModule("./views/vista-listadeseguimiento_item.ts")
public class VistaListadeseguimiento_item extends LitTemplate {

    @Id("notificacionSeguimientoLB")
	private Label notificacionSeguimientoLB;

	public VistaListadeseguimiento_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Label getNotificacionSeguimientoLB() {
		return notificacionSeguimientoLB;
	}

	public void setNotificacionSeguimientoLB(Label notificacionSeguimientoLB) {
		this.notificacionSeguimientoLB = notificacionSeguimientoLB;
	}

}