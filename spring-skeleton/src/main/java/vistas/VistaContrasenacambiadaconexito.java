package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.template.Id;

@Tag("vista-contrasenacambiadaconexito")
@JsModule("./views/vista-contrasenacambiadaconexito.ts")
public class VistaContrasenacambiadaconexito extends LitTemplate {

    @Id("aceptar_BT")
	private Button aceptar_BT;

	public VistaContrasenacambiadaconexito() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getAceptar_BT() {
		return aceptar_BT;
	}

	public void setAceptar_BT(Button aceptar_BT) {
		this.aceptar_BT = aceptar_BT;
	}

}