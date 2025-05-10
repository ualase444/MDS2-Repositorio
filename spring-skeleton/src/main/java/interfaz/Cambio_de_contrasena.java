package interfaz;

import twitter.MainView.Pantalla;
import vistas.VistaCambiodecontrasena;

public class Cambio_de_contrasena extends VistaCambiodecontrasena{
//	private Label _cambioContrasena;
//	private Rectangle _seccionContrasenas;
//	private TextField _contrasena;
//	private TextField _repetirContrasena;
//	private Button _cancelar;
//	private Button _aceptar;
	public Codigo_de_verificacion _codigodeverificacion;
	public Contrasena_cambiada_con_exito _contrasenacambiadaconexito;
	
	public Cambio_de_contrasena(Codigo_de_verificacion codigodeverificacion) {
		this._codigodeverificacion = codigodeverificacion;
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(this._codigodeverificacion);
		});
		
		this.getAceptarBT().addClickListener(event -> ValidacionCambiocontrasena());
	}
	
	public void ValidacionCambiocontrasena() {
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		String regex = "^(?=.*[A-Z])(?=.*[¡!¿?@#$%^_\\+=;`<>&]).{8,14}$";
		if (!this.getNuevaContrasenaTextField().getValue().matches(regex)) {
			this.getErrorFormatoContrasena_LY().setVisible(true);
		} else if (!this.getNuevaContrasenaTextField().getValue().equals(this.getRepetirContrasenaTextField().getValue())) {
			this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		} else {
			/*
			 * Cambiar la contraseña en la base de datos
			 */
			Contrasenacambiadaconexito();
		}
	}
	
	public void Contrasenacambiadaconexito() {
		this._contrasenacambiadaconexito = new Contrasena_cambiada_con_exito(this);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._contrasenacambiadaconexito);
	}
}