package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.PasswordField;

@Tag("vista-iniciarsesion")
@JsModule("./views/vista-iniciarsesion.ts")
public class VistaIniciarsesion extends LitTemplate {

    @Id("nombreUsuarioTF")
	private TextField nombreUsuarioTF;
	@Id("recordarContrasenaCheckBox")
	private Checkbox recordarContrasenaCheckBox;
	@Id("contrasenaOlvidadaBT")
	private Button contrasenaOlvidadaBT;
	@Id("accederBT")
	private Button accederBT;
	@Id("inicioSesionGoogleBT")
	private Button inicioSesionGoogleBT;
	@Id("registrateBT")
	private Button registrateBT;
	@Id("cancelarBT")
	private Button cancelarBT;
	@Id("mensajeError_LY")
	private HorizontalLayout mensajeError_LY;
	@Id("contrasenaPF")
	private PasswordField contrasenaPF;
	public VistaIniciarsesion() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getNombreUsuarioTF() {
		return nombreUsuarioTF;
	}

	public void setNombreUsuarioTF(TextField nombreUsuarioTF) {
		this.nombreUsuarioTF = nombreUsuarioTF;
	}

	public PasswordField getContrasenaPF() {
		return contrasenaPF;
	}

	public void setContrasenaPF(PasswordField contrasenaPF) {
		this.contrasenaPF = contrasenaPF;
	}

	public Checkbox getRecordarContrasenaCheckBox() {
		return recordarContrasenaCheckBox;
	}

	public void setRecordarContrasenaCheckBox(Checkbox recordarContrasenaCheckBox) {
		this.recordarContrasenaCheckBox = recordarContrasenaCheckBox;
	}

	public Button getContrasenaOlvidadaBT() {
		return contrasenaOlvidadaBT;
	}

	public void setContrasenaOlvidadaBT(Button contrasenaOlvidadaBT) {
		this.contrasenaOlvidadaBT = contrasenaOlvidadaBT;
	}

	public Button getAccederBT() {
		return accederBT;
	}

	public void setAccederBT(Button accederBT) {
		this.accederBT = accederBT;
	}

	public Button getInicioSesionGoogleBT() {
		return inicioSesionGoogleBT;
	}

	public void setInicioSesionGoogleBT(Button inicioSesionGoogleBT) {
		this.inicioSesionGoogleBT = inicioSesionGoogleBT;
	}

	public Button getRegistrateBT() {
		return registrateBT;
	}

	public void setRegistrateBT(Button registrateBT) {
		this.registrateBT = registrateBT;
	}

	public Button getCancelarBT() {
		return cancelarBT;
	}

	public void setCancelarBT(Button cancelarBT) {
		this.cancelarBT = cancelarBT;
	}

	public HorizontalLayout getMensajeError_LY() {
		return mensajeError_LY;
	}

	public void setMensajeError_LY(HorizontalLayout mensajeError_LY) {
		this.mensajeError_LY = mensajeError_LY;
	}
	
}