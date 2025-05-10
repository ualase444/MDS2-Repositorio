package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;

@Tag("vista-cambiodecontrasena")
@JsModule("./views/vista-cambiodecontrasena.ts")
public class VistaCambiodecontrasena extends LitTemplate {

    @Id("repetirContrasenaTextField")
	private TextField repetirContrasenaTextField;
	@Id("nuevaContrasenaTextField")
	private TextField nuevaContrasenaTextField;
	@Id("cancelarBT")
	private Button cancelarBT;
	@Id("aceptarBT")
	private Button aceptarBT;
	@Id("errorFormatoContrasena_LY")
	private HorizontalLayout errorFormatoContrasena_LY;
	@Id("errorLasContrasenasNoCoinciden_LY")
	private HorizontalLayout errorLasContrasenasNoCoinciden_LY;

	public VistaCambiodecontrasena() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getRepetirContrasenaTextField() {
		return repetirContrasenaTextField;
	}

	public void setRepetirContrasenaTextField(TextField repetirContrasenaTextField) {
		this.repetirContrasenaTextField = repetirContrasenaTextField;
	}

	public TextField getNuevaContrasenaTextField() {
		return nuevaContrasenaTextField;
	}

	public void setNuevaContrasenaTextField(TextField nuevaContrasenaTextField) {
		this.nuevaContrasenaTextField = nuevaContrasenaTextField;
	}

	public Button getCancelarBT() {
		return cancelarBT;
	}

	public void setCancelarBT(Button cancelarBT) {
		this.cancelarBT = cancelarBT;
	}

	public Button getAceptarBT() {
		return aceptarBT;
	}

	public void setAceptarBT(Button aceptarBT) {
		this.aceptarBT = aceptarBT;
	}

	public HorizontalLayout getErrorFormatoContrasena_LY() {
		return errorFormatoContrasena_LY;
	}

	public void setErrorFormatoContrasena_LY(HorizontalLayout errorFormatoContrasena_LY) {
		this.errorFormatoContrasena_LY = errorFormatoContrasena_LY;
	}

	public HorizontalLayout getErrorLasContrasenasNoCoinciden_LY() {
		return errorLasContrasenasNoCoinciden_LY;
	}

	public void setErrorLasContrasenasNoCoinciden_LY(HorizontalLayout errorLasContrasenasNoCoinciden_LY) {
		this.errorLasContrasenasNoCoinciden_LY = errorLasContrasenasNoCoinciden_LY;
	}

}