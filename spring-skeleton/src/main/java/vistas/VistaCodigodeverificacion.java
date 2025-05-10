package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;

@Tag("vista-codigodeverificacion")
@JsModule("./views/vista-codigodeverificacion.ts")
public class VistaCodigodeverificacion extends LitTemplate {

    @Id("codigoDeVerificacion_TF")
	private TextField codigoDeVerificacion_TF;
	@Id("reenviarCodigo_BT")
	private Button reenviarCodigo_BT;
	@Id("cancelar_BT")
	private Button cancelar_BT;
	@Id("siguiente_BT")
	private Button siguiente_BT;
	@Id("mensajeError_LY")
	private HorizontalLayout mensajeError_LY;

	public VistaCodigodeverificacion() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getCodigoDeVerificacion_TF() {
		return codigoDeVerificacion_TF;
	}

	public void setCodigoDeVerificacion_TF(TextField codigoDeVerificacion_TF) {
		this.codigoDeVerificacion_TF = codigoDeVerificacion_TF;
	}

	public Button getReenviarCodigo_BT() {
		return reenviarCodigo_BT;
	}

	public void setReenviarCodigo_BT(Button reenviarCodigo_BT) {
		this.reenviarCodigo_BT = reenviarCodigo_BT;
	}

	public Button getCancelar_BT() {
		return cancelar_BT;
	}

	public void setCancelar_BT(Button cancelar_BT) {
		this.cancelar_BT = cancelar_BT;
	}

	public Button getSiguiente_BT() {
		return siguiente_BT;
	}

	public void setSiguiente_BT(Button siguiente_BT) {
		this.siguiente_BT = siguiente_BT;
	}

	public HorizontalLayout getMensajeError_LY() {
		return mensajeError_LY;
	}

	public void setMensajeError_LY(HorizontalLayout mensajeError_LY) {
		this.mensajeError_LY = mensajeError_LY;
	}

}