package interfaz;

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
		//Aquí iría el código del botón Reenviar código
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getSiguienteBT().addClickListener(event -> ValidacionverificacionRegistro());
	}
	
	public void ValidacionverificacionRegistro() {
		throw new UnsupportedOperationException();
	}
}