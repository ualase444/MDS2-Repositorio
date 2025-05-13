package interfaz;

import twitter.MainView.Pantalla;
import vistas.VistaCodigodeverificacionmodificarcorreo;

public class Codigo_de_verificacion_Modificar_correo extends VistaCodigodeverificacionmodificarcorreo{
//	private Label _codigoDeVerificacion;
//	private Label _instrucciones;
//	private TextField _codigoDeVerificacionTF;
//	private Label _reenviarCodigo;
//	private Button _reenviarCodigoB;
//	private Button _cancelar;
//	private Button _siguiente;
	public Modificar_perfil _modificarperfil;
	public Modificado_perfil_con_exito _modificadoperfilconexito;
	public Correo _correo;
	
	public Codigo_de_verificacion_Modificar_correo(Modificar_perfil modificarperfil) {
		this._modificarperfil = modificarperfil;
		this.getMensajeError_LY().setVisible(false);
		this._correo = new Correo(this, _modificarperfil.getEmail_TF().getValue());
		
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getReenviarCodigoBT().addClickListener(event -> {
			this._correo = null;
			this._correo = new Correo(this, _modificarperfil.getEmail_TF().getValue());
		});
		this.getSiguienteBT().addClickListener(event -> Validarcambiodecorreo());
	}
	
	public void Validarcambiodecorreo() {
		this.getMensajeError_LY().setVisible(false);
		if (this.getCodigoVerificacionTextField().getValue().equals(this._correo.getCodigo())) {
			Modificadoperfilconexito();
		} else
			this.getMensajeError_LY().setVisible(true);
	}

	public void Modificadoperfilconexito() {
		//(No se modifica el valor de Pantalla anterior para que la siguiente pantalla luego pueda volver a ver mi perfil)
		this._modificadoperfilconexito = new Modificado_perfil_con_exito(this);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._modificadoperfilconexito);
	}
}