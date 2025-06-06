package interfaz;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.PropiedadesSeguidos;
import twitter.MainView.Usuario;
import vistas.VistaListadeseguimiento;

public class Lista_de_seguimiento extends VistaListadeseguimiento{
	public Lista_de_notificaciones _listadenotificaciones;
	public Vector<Lista_de_seguimiento_item> _item = new Vector<Lista_de_seguimiento_item>();
	
	public Lista_de_seguimiento(Lista_de_notificaciones listadenotificaciones) {
		this._listadenotificaciones = listadenotificaciones;
		
		PropiedadesSeguidos[] seguidos = Usuario.user.seguidoresPropiedadesseguidoss.toArray();
		Arrays.sort(seguidos, Comparator.comparing(PropiedadesSeguidos::getFecha));
		for (int i = 0; i < seguidos.length; i++) {
			basededatos.Usuario_Registrado usuarioQueSigue = seguidos[i].getSeguidoresUsuario_registrado();
			Lista_de_seguimiento_item item = new Lista_de_seguimiento_item(this, usuarioQueSigue);
			this.getContenido().as(VerticalLayout.class).add(item);
		}
		
	}
}