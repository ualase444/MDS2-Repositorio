package interfaz;

public class Correo {
	public Codigo_de_verificacion _codigodeverificacion;
	public Codigo_de_verificacion_Registro _codigodeverificacionRegistro;

	public Correo(Codigo_de_verificacion codigodeverificacion) {
		this._codigodeverificacion = codigodeverificacion;
	}
	
	public Correo(Codigo_de_verificacion_Registro codigodeverificacionRegistro) {
		this._codigodeverificacionRegistro = codigodeverificacionRegistro;
	}
	
	public void ValidacionverificacionRegistro() {
		throw new UnsupportedOperationException();
	}

	public void Validacionverificacion() {
		throw new UnsupportedOperationException();
	}
}