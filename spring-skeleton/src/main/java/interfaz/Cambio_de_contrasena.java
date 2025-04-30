package interfaz;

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
	}
	
	public void ValidacionCambiocontrasena() {
		throw new UnsupportedOperationException();
	}

	public void Contrasenacambiadaconexito() {
		throw new UnsupportedOperationException();
	}
}