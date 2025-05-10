package interfaz;

import com.vaadin.flow.component.notification.Notification;

import twitter.MainView.Pantalla;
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
		this._correo = new Correo(this, registrarse.getEmailTF().getValue());
		//Aquí iría el código del botón Reenviar código
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getReenviarCodigoBT().addClickListener(event -> {
			this._correo = null;
			this._correo = new Correo(this, registrarse.getEmailTF().getValue());
		});
		this.getSiguienteBT().addClickListener(event -> ValidacionverificacionRegistro());
	}
	
	public void ValidacionverificacionRegistro() {
		if (this.getCodigoDeVerificacionTextField().getValue().equals(this._correo.getCodigo())) {
			/*
			 * Hacer interacción con la base de datos para añadir el usuario
			 * y actualizar los parámetros de la clase static Usuario
			 */
		} else
			this.getMensajeError_LY().setVisible(true);
	}
}