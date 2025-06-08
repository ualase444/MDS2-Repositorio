package interfaz;

import java.util.Date;

import com.vaadin.flow.component.notification.Notification;

import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;
import vistas.VistaCodigodeverificacionregistro;

public class Codigo_de_verificacion_Registro extends VistaCodigodeverificacionregistro{
//	private Label _codigoDeVerificacion;
//	private Label _instrucciones;
//	private TextField _codigoDeVerificacionTF;
//	private Label _preguntaCodigo;
//	private Button _reenviarCodigo;
//	private Button _cancelar;
//	private Button _siguiente;
	public Registrarse _registrarse;
	public Correo _correo;

	public Codigo_de_verificacion_Registro(Registrarse registrarse) {
		this._registrarse = registrarse;
		this.getMensajeError_LY().setVisible(false);
		this._correo = new Correo(this, this._registrarse.getEmailTF().getValue());
		
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(this._registrarse);
		});
		this.getReenviarCodigoBT().addClickListener(event -> {
			this._correo = null;
			this._correo = new Correo(this, registrarse.getEmailTF().getValue());
		});
		this.getSiguienteBT().addClickListener(event -> ValidacionverificacionRegistro());
	}
	
	public void ValidacionverificacionRegistro() {
		this.getMensajeError_LY().setVisible(false);
		if (this.getCodigoDeVerificacionTextField().getValue().trim().equals(this._correo.getCodigo())) {
			Usuario.iUsuarioNoRegistrado.registrar(this._registrarse.getNickTF().getValue().trim(),
					this._registrarse.getDescripcionTF().getValue().trim(), 
					this._registrarse.getuRLImagenDeFondoTF().getValue().trim(), 
					this._registrarse.getuRLFotoDePerfilTF().getValue().trim(), 
					this._registrarse.getEmailTF().getValue().trim(), 
					this._registrarse.getContrasenaPF().getValue().trim(),
					new Date());
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(new Usuario_No_Registrado());
			Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		} else
			this.getMensajeError_LY().setVisible(true);
	}
}