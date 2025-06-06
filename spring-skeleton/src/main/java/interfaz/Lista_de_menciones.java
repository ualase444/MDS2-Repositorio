package interfaz;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.PropiedadesMencion;
import basededatos.PropiedadesMencionSetCollection;
import twitter.MainView.Usuario;
import vistas.VistaListademenciones;

public class Lista_de_menciones extends VistaListademenciones{
	public Lista_de_notificaciones _listadenotificaciones;
	public Vector<Lista_de_menciones_item> _item = new Vector<Lista_de_menciones_item>();
	
	public Lista_de_menciones(Lista_de_notificaciones listadenotificaciones) {
		this._listadenotificaciones = listadenotificaciones;
		
		PropiedadesMencion[] menciones = Usuario.user.propiedadesMencions.toArray();
		Arrays.sort(menciones, Comparator.comparing(PropiedadesMencion::getFecha));
		for (int i = 0; i < menciones.length; i++) {
			basededatos.Usuario_Registrado usuarioQueMenciona = menciones[i].getTweet().getPublicado_por();
			Lista_de_menciones_item item = new Lista_de_menciones_item(this, usuarioQueMenciona);
			this.getContenido().as(VerticalLayout.class).add(item);	
		}
	}
}