package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;
import vistas.VistaModificadoperfilconexito;

public class Modificado_perfil_con_exito extends VistaModificadoperfilconexito{
//	private Label _modificacionPerfil;
//	private Image _tickVerde;
//	private Label _mensajeExito;
//	private Label _mensajeDatosActualizados;
//	private Button _aceptar;
	public Modificar_perfil _modificarperfil;
	public Codigo_de_verificacion_Modificar_correo _codigodeverificacionModificarcorreo;
	
	public Modificado_perfil_con_exito(Modificar_perfil modificarperfil) {
		this._modificarperfil = modificarperfil;
		inicializar();
	}
	
	public Modificado_perfil_con_exito(Codigo_de_verificacion_Modificar_correo codigodeverificacionModificarcorreo) {
		this._codigodeverificacionModificarcorreo = codigodeverificacionModificarcorreo;
		inicializar();
	}
	
	private void inicializar() {
		this.getAceptarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(new Ver_mi_perfil((Encabezado_Usuario_Registrado) null, Usuario.user));
			Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		});
	}
}