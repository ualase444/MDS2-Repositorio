package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.template.Id;

@Tag("vista-encabezadocomun")
@JsModule("./views/vista-encabezadocomun.ts")
public class VistaEncabezadocomun extends LitTemplate {

	@Id("inicioUNoR_BT")
	private Button inicioUNoR_BT;
	@Id("inicioUR_BT")
	private Button inicioUR_BT;
	@Id("iniciarSesionBT")
	private Button iniciarSesionBT;
	@Id("inicioAdmin_BT")
	private Button inicioAdmin_BT;
	@Id("cerrarSesionBT")
	private Button cerrarSesionBT;
	@Id("registrarseBT")
	private Button registrarseBT;
	@Id("verMiPerfil_BT")
	private Button verMiPerfil_BT;

	public VistaEncabezadocomun() {
        // You can initialise any data required for the connected UI components here.
    }
	
	public Button getInicioUNoR_BT() {
		return inicioUNoR_BT;
	}

	public void setInicioUNoR_BT(Button inicioUNoR_BT) {
		this.inicioUNoR_BT = inicioUNoR_BT;
	}

	public Button getInicioUR_BT() {
		return inicioUR_BT;
	}

	public void setInicioUR_BT(Button inicioUR_BT) {
		this.inicioUR_BT = inicioUR_BT;
	}

	public Button getIniciarSesionBT() {
		return iniciarSesionBT;
	}

	public void setIniciarSesionBT(Button iniciarSesionBT) {
		this.iniciarSesionBT = iniciarSesionBT;
	}

	public Button getInicioAdmin_BT() {
		return inicioAdmin_BT;
	}

	public void setInicioAdmin_BT(Button inicioAdmin_BT) {
		this.inicioAdmin_BT = inicioAdmin_BT;
	}

	public Button getCerrarSesionBT() {
		return cerrarSesionBT;
	}

	public void setCerrarSesionBT(Button cerrarSesionBT) {
		this.cerrarSesionBT = cerrarSesionBT;
	}

	public Button getRegistrarseBT() {
		return registrarseBT;
	}

	public void setRegistrarseBT(Button registrarseBT) {
		this.registrarseBT = registrarseBT;
	}

	public Button getVerMiPerfil_BT() {
		return verMiPerfil_BT;
	}

	public void setVerMiPerfil_BT(Button verMiPerfil_BT) {
		this.verMiPerfil_BT = verMiPerfil_BT;
	}

}