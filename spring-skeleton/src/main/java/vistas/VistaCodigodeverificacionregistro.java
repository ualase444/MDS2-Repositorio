package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-codigodeverificacionregistro")
@JsModule("./views/vista-codigodeverificacionregistro.ts")
public class VistaCodigodeverificacionregistro extends LitTemplate {

    @Id("codigoDeVerificacionTextField")
	private TextField codigoDeVerificacionTextField;
	@Id("reenviarCodigoBT")
	private Button reenviarCodigoBT;
	@Id("cancelarBT")
	private Button cancelarBT;
	@Id("siguienteBT")
	private Button siguienteBT;
	@Id("mensajeError_LY")
	private HorizontalLayout mensajeError_LY;

	public VistaCodigodeverificacionregistro() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getCodigoDeVerificacionTextField() {
		return codigoDeVerificacionTextField;
	}

	public void setCodigoDeVerificacionTextField(TextField codigoDeVerificacionTextField) {
		this.codigoDeVerificacionTextField = codigoDeVerificacionTextField;
	}

	public Button getReenviarCodigoBT() {
		return reenviarCodigoBT;
	}

	public void setReenviarCodigoBT(Button reenviarCodigoBT) {
		this.reenviarCodigoBT = reenviarCodigoBT;
	}

	public Button getCancelarBT() {
		return cancelarBT;
	}

	public void setCancelarBT(Button cancelarBT) {
		this.cancelarBT = cancelarBT;
	}

	public Button getSiguienteBT() {
		return siguienteBT;
	}

	public void setSiguienteBT(Button siguienteBT) {
		this.siguienteBT = siguienteBT;
	}

	public HorizontalLayout getMensajeError_LY() {
		return mensajeError_LY;
	}

	public void setMensajeError_LY(HorizontalLayout mensajeError_LY) {
		this.mensajeError_LY = mensajeError_LY;
	}
    
}