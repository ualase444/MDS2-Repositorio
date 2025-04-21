package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.template.Id;

@Tag("vista-retweetcomun")
@JsModule("./views/vista-retweetcomun.ts")
public class VistaRetweetcomun extends LitTemplate {

    @Id("cancelarBT")
	private Button cancelarBT;
	@Id("simpleBT")
	private Button simpleBT;
	@Id("citaBT")
	private Button citaBT;

	public VistaRetweetcomun() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getCancelarBT() {
		return cancelarBT;
	}

	public void setCancelarBT(Button cancelarBT) {
		this.cancelarBT = cancelarBT;
	}

	public Button getSimpleBT() {
		return simpleBT;
	}

	public void setSimpleBT(Button simpleBT) {
		this.simpleBT = simpleBT;
	}

	public Button getCitaBT() {
		return citaBT;
	}

	public void setCitaBT(Button citaBT) {
		this.citaBT = citaBT;
	}

}