package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.textfield.PasswordField;

@Tag("vista-cambiodecontrasena")
@JsModule("./views/vista-cambiodecontrasena.ts")
public class VistaCambiodecontrasena extends LitTemplate {

    @Id("cancelarBT")
	private Button cancelarBT;
	@Id("aceptarBT")
	private Button aceptarBT;
	@Id("errorFormatoContrasena_LY")
	private HorizontalLayout errorFormatoContrasena_LY;
	@Id("errorLasContrasenasNoCoinciden_LY")
	private HorizontalLayout errorLasContrasenasNoCoinciden_LY;
	@Id("nuevaContrasenaPF")
	private PasswordField nuevaContrasenaPF;
	@Id("repetirContrasenaPF")
	private PasswordField repetirContrasenaPF;

	public VistaCambiodecontrasena() {
        // You can initialise any data required for the connected UI components here.
    }

	public PasswordField getNuevaContrasenaPF() {
		return nuevaContrasenaPF;
	}

	public void setNuevaContrasenaPF(PasswordField nuevaContrasenaPF) {
		this.nuevaContrasenaPF = nuevaContrasenaPF;
	}

	public PasswordField getRepetirContrasenaPF() {
		return repetirContrasenaPF;
	}

	public void setRepetirContrasenaPF(PasswordField repetirContrasenaPF) {
		this.repetirContrasenaPF = repetirContrasenaPF;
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