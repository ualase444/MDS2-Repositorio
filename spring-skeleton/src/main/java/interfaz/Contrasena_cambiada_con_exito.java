package interfaz;

import twitter.MainView.Pantalla;
import vistas.VistaContrasenacambiadaconexito;

public class Contrasena_cambiada_con_exito extends VistaContrasenacambiadaconexito {
//	private Label _cambioContrasena;
//	private Image _tickVerde;
//	private Label _cambioConExito;
//	private Label _mensajeCambioExito;
//	private Button _aceptar;
	public Cambio_de_contrasena _cambiodecontrasena;
	
	public Contrasena_cambiada_con_exito(Cambio_de_contrasena cambiodecontrasena) {
		this._cambiodecontrasena = cambiodecontrasena;
		this.getAceptar_BT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
	}
	
}