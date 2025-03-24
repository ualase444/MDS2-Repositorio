package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.template.Id;

@Tag("vista-modificadoperfilconexito")
@JsModule("./views/vista-modificadoperfilconexito.ts")
public class VistaModificadoperfilconexito extends LitTemplate {

    @Id("aceptarBT")
	private Button aceptarBT;

	public VistaModificadoperfilconexito() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getAceptarBT() {
		return aceptarBT;
	}

	public void setAceptarBT(Button aceptarBT) {
		this.aceptarBT = aceptarBT;
	}
	
}