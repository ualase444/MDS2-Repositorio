package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-codigodeverificacionmodificarcorreo")
@JsModule("./views/vista-codigodeverificacionmodificarcorreo.ts")
public class VistaCodigodeverificacionmodificarcorreo extends LitTemplate {

    @Id("codigoVerificacionTextField")
	private TextField codigoVerificacionTextField;
	@Id("cancelarBT")
	private Button cancelarBT;
	@Id("reenviarCodigoBT")
	private Button reenviarCodigoBT;
	@Id("siguienteBT")
	private Button siguienteBT;
	@Id("mensajeError_LY")
	private HorizontalLayout mensajeError_LY;

	public VistaCodigodeverificacionmodificarcorreo() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getCodigoVerificacionTextField() {
		return codigoVerificacionTextField;
	}

	public void setCodigoVerificacionTextField(TextField codigoVerificacionTextField) {
		this.codigoVerificacionTextField = codigoVerificacionTextField;
	}

	public Button getCancelarBT() {
		return cancelarBT;
	}

	public void setCancelarBT(Button cancelarBT) {
		this.cancelarBT = cancelarBT;
	}

	public Button getReenviarCodigoBT() {
		return reenviarCodigoBT;
	}

	public void setReenviarCodigoBT(Button reenviarCodigoBT) {
		this.reenviarCodigoBT = reenviarCodigoBT;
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