package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-recuperarcontrasena")
@JsModule("./views/vista-recuperarcontrasena.ts")
public class VistaRecuperarcontrasena extends LitTemplate {

    @Id("emailTF")
	private TextField emailTF;
	@Id("salirBT")
	private Button salirBT;
	@Id("enviarLinkBT")
	private Button enviarLinkBT;
	@Id("mensajeError_Layout")
	private HorizontalLayout mensajeError_Layout;

	public VistaRecuperarcontrasena() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getEmailTF() {
		return emailTF;
	}

	public void setEmailTF(TextField emailTF) {
		this.emailTF = emailTF;
	}

	public Button getSalirBT() {
		return salirBT;
	}

	public void setSalirBT(Button salirBT) {
		this.salirBT = salirBT;
	}

	public Button getEnviarLinkBT() {
		return enviarLinkBT;
	}

	public void setEnviarLinkBT(Button enviarLinkBT) {
		this.enviarLinkBT = enviarLinkBT;
	}

	public HorizontalLayout getMensajeError_Layout() {
		return mensajeError_Layout;
	}

	public void setMensajeError_Layout(HorizontalLayout mensajeError_Layout) {
		this.mensajeError_Layout = mensajeError_Layout;
	}
	
}