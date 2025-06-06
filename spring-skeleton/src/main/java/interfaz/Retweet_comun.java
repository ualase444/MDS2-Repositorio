package interfaz;

import com.vaadin.flow.component.dialog.Dialog;

import twitter.MainView.Pantalla;
import vistas.VistaRetweetcomun;

public class Retweet_comun extends VistaRetweetcomun{
//	private Button _retweetSimple;
//	private Button _retweetCita;
//	private Button _cancelar;
	public Retweet_Cita _retweetCita;

	basededatos.Tweet t;
	public Retweet_comun(Dialog popUp, basededatos.Tweet t) {
		this.t = t;
		this.getCancelarBT().addClickListener(event -> {
			popUp.close();
		});
		this.getSimpleBT().addClickListener(event -> {
			popUp.close();
			Simple();
		});
		this.getCitaBT().addClickListener(event -> {
			popUp.close();
			RetweetCita();
		});
	}
	
	public void Simple() {
		throw new UnsupportedOperationException();
	}

	public void RetweetCita() {
		this._retweetCita = new Retweet_Cita(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._retweetCita);
	}
}