package interfaz;

import twitter.MainView.Pantalla;
import vistas.VistaCodigodeverificacion;

public class Codigo_de_verificacion extends VistaCodigodeverificacion{
//	private Label _codigoDeVerficicacion;
//	private Label _instrucciones;
//	private Label _preguntarCodigo;
//	private TextField _codigoDeVerificacionTF;
//	private Button _reenviarCodigo;
//	private Button _cancelar;
//	private Button _siguiente;
	public Recuperar_contrasena _recuperarcontrasena;
	public Correo _correo;
	public Cambio_de_contrasena _cambiodecontrasena;

	public Codigo_de_verificacion(Recuperar_contrasena recuperarcontrasena) {
		this._recuperarcontrasena = recuperarcontrasena;
		this.getMensajeError_LY().setVisible(false);
		//Aquí iría el código del botón Reenviar código
		this.getCancelar_BT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getSiguiente_BT().addClickListener(event -> Validacionverificacion());
	}
	
	public void Validacionverificacion() {
		throw new UnsupportedOperationException();
	}

	public void Cambiodecontrasena() {
		throw new UnsupportedOperationException();
	}
}