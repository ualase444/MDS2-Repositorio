package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;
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
	
	basededatos.Usuario_Registrado usuario;
	public Cambio_de_contrasena(Codigo_de_verificacion codigodeverificacion, basededatos.Usuario_Registrado usuario) {
		this._codigodeverificacion = codigodeverificacion;
		this.usuario = usuario;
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
		if (!this.getNuevaContrasenaPF().getValue().matches(regex)) {
			this.getErrorFormatoContrasena_LY().setVisible(true);
		} else if (!this.getNuevaContrasenaPF().getValue().equals(this.getRepetirContrasenaPF().getValue())) {
			this.getErrorLasContrasenasNoCoinciden_LY().setVisible(true);
		} else {
			Usuario.iUsuarioNoRegistrado.cambiarContrasena(this.usuario.getId_usuario(), this.getNuevaContrasenaPF().getValue());
			Contrasenacambiadaconexito();
		}
	}
	
	public void Contrasenacambiadaconexito() {
		this._contrasenacambiadaconexito = new Contrasena_cambiada_con_exito(this);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._contrasenacambiadaconexito);
	}
}