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

	public Codigo_de_verificacion_Modificar_correo(Modificar_perfil modificarperfil) {
		this._modificarperfil = modificarperfil;
		this.getMensajeError_LY().setVisible(false);
		//Aquí iría el código del botón Reenviar código
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getSiguienteBT().addClickListener(event -> Validarcambiodecorreo());
	}
	
	public void Validarcambiodecorreo() {
		/*
		 * Primero habría que validar el codigo y si está bien pasar de pantalla
		 */
		Modificadoperfilconexito();
	}

	public void Modificadoperfilconexito() {
		//(No se modifica el valor de Pantalla anterior para que la siguiente pantalla luego pueda volver a ver mi perfil)
		this._modificadoperfilconexito = new Modificado_perfil_con_exito(this);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._modificadoperfilconexito);
	}
}