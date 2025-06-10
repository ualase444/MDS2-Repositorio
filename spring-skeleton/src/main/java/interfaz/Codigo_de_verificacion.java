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

	basededatos.Usuario_Registrado usuario;
	public Codigo_de_verificacion(Recuperar_contrasena recuperarcontrasena, basededatos.Usuario_Registrado usuario) {
		this._recuperarcontrasena = recuperarcontrasena;
		this.usuario = usuario;
		this.getMensajeError_LY().setVisible(false);
		this._correo = new Correo(this, this._recuperarcontrasena.getEmailTF().getValue());
		this.getCancelar_BT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(this._recuperarcontrasena);
		});
		this.getReenviarCodigo_BT().addClickListener(event -> {
			this._correo = null;
			this._correo = new Correo(this, recuperarcontrasena.getEmailTF().getValue());
		});
		this.getSiguiente_BT().addClickListener(event -> Validacionverificacion());
	}
	
	public void Validacionverificacion() {
		this.getMensajeError_LY().setVisible(false);
		if (this.getCodigoDeVerificacion_TF().getValue().equals(this._correo.getCodigo())) {
			Cambiodecontrasena();
		} else
			this.getMensajeError_LY().setVisible(true);
	}

	public void Cambiodecontrasena() {
		this._cambiodecontrasena = new Cambio_de_contrasena(this, this.usuario);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._cambiodecontrasena);
	}
}