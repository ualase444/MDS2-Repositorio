package interfaz;

import java.util.Date;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;

public class Ver_perfil_de_Usuario_Administrador extends Ver_perfil_de_Usuario_NR_RE_Admin_comun {
//	private Button _banearUsuario;
//	private Button _eliminarUsuario;
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;

	public Ver_perfil_de_Usuario_Administrador(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin, basededatos.Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
		
		this.getContenidoListados_LAYOUT().setVisible(false);
		this.getSeguirUsuario_BT().setVisible(false);
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		this.getModificarPerfil_BT().setVisible(false);
		this.getEliminarPerfil_BT().setVisible(false);
		
		if (this.u.getPropiedadesBaneo() == null) {
			this.getBanearUsuario_BT().setVisible(false);
		}
		
		this.getBanearUsuario_BT().addClickListener(event -> Banearusuario());
		this.getEliminarUsuario_BT().addClickListener(event -> Eliminarusuario());
	}
	
	public void Banearusuario() {
		Dialog dialog = new Dialog();
		dialog.setWidth("400px"); // Configura el ancho del pop-up
		dialog.setHeight("200px"); // Configura la altura del pop-up
		dialog.setCloseOnOutsideClick(false); // Desactiva el cierre al hacer clic fuera del pop-up

		// Crear el layout para organizar los elementos
		VerticalLayout layout = new VerticalLayout();
		layout.setAlignItems(Alignment.CENTER);

		// Añadir mensaje de advertencia
		HorizontalLayout textoImagenLayout = new HorizontalLayout();
		textoImagenLayout.setWidth("100%");
		textoImagenLayout.setAlignItems(Alignment.CENTER);

		Label mensaje = new Label("Selecciona duración del baneo");
		mensaje.getStyle().set("font-weight", "bold");
		textoImagenLayout.add(mensaje);

		// Botón de cancelar con icono
		Button cancelarButton = new Button();
		Image cerrarIcono = new Image("https://icons.getbootstrap.com/assets/icons/x-lg.svg", "Cerrar");
		cerrarIcono.setWidth("40px");
		cerrarIcono.setHeight("40px");

		cancelarButton.setIcon(cerrarIcono);
		cancelarButton.addClickListener(e -> dialog.close());

		textoImagenLayout.add(cancelarButton);
		layout.add(textoImagenLayout);

		// ComboBox para seleccionar la duración del baneo
		ComboBox<String> duracionComboBox = new ComboBox<>("Duración");
		duracionComboBox.setItems("1 día", "1 semana", "1 mes", "1 año");
		duracionComboBox.setWidth("200px");

		// Botón para ejecutar el baneo
		HorizontalLayout botonesLayout = new HorizontalLayout();
		botonesLayout.setJustifyContentMode(JustifyContentMode.CENTER);

		Button banearButton = new Button("Banear");
		banearButton.getStyle().set("color", "white").set("background-color", "red");
		banearButton.addClickListener(e -> {
		    String seleccion = duracionComboBox.getValue();

		    int duracionDias = 0; // Valor por defecto

		    if ("1 día".equals(seleccion)) {
		        duracionDias = 1;
		    } else if ("1 semana".equals(seleccion)) {
		        duracionDias = 7;
		    } else if ("1 mes".equals(seleccion)) {
		        duracionDias = 30;
		    } else if ("1 año".equals(seleccion)) {
		        duracionDias = 365;
		    }
		    
		    if (duracionDias > 0) {
		    	Usuario.iAdministrador.banear(Usuario.admin.getId_usuario(), this.u.getId_usuario(), duracionDias, new Date());
		    	this.getBanearUsuario_BT().setVisible(false);
		        dialog.close();
		    }
		});

		// Añadir icono de advertencia
		Image warningIcon = new Image("https://thumbs.dreamstime.com/b/se%C3%B1al-de-advertencia-aislado-rojo-vector-ilustraci%C3%B3n-cautela-imagen-disponible-en-eps-formato-totalmente-editable-216588546.jpg", "Advertencia");
		warningIcon.setWidth("60px");
		warningIcon.setHeight("60px");

		botonesLayout.add(banearButton, warningIcon);
		layout.add(duracionComboBox, botonesLayout);

		// Añadir el layout al diálogo
		dialog.add(layout);
		dialog.open(); // Abre el pop-up
	}

	public void Eliminarusuario() {
	    Dialog dialog = new Dialog();
	    dialog.setWidth("400px"); // Configura el ancho del pop-up
	    dialog.setHeight("180px"); // Configura la altura del pop-up
	    dialog.setCloseOnOutsideClick(false); // Desactiva el cierre al hacer clic fuera del pop-up

	    // Crear el layout para organizar los elementos
	    VerticalLayout layout = new VerticalLayout();
	    layout.setAlignItems(Alignment.CENTER);

	    // Añadir botones
	    HorizontalLayout textoImagenLayout = new HorizontalLayout();
	    textoImagenLayout.setWidth("100%");
	    textoImagenLayout.setAlignItems(Alignment.CENTER);
	    // Añadir el mensaje de advertencia
	    Label mensaje = new Label("¿Seguro que desea eliminar el usuario?");
	    mensaje.getStyle().set("font-weight", "bold");
	    textoImagenLayout.add(mensaje);
	    
	    Button cancelarButton = new Button();
	    Image cerrarIcono = new Image("https://icons.getbootstrap.com/assets/icons/x-lg.svg", "Cerrar");
	    cerrarIcono.setWidth("40px"); // Ajusta el tamaño de la imagen
	    cerrarIcono.setHeight("40px");

	    cancelarButton.setIcon(cerrarIcono);
	    cancelarButton.addClickListener(e -> dialog.close());

	    textoImagenLayout.add(cancelarButton);

	    layout.add(textoImagenLayout);
	    
	    // Añadir botones
	    HorizontalLayout botonesLayout = new HorizontalLayout();
	    botonesLayout.setJustifyContentMode(JustifyContentMode.CENTER);
	    Button eliminarButton = new Button("Eliminar");
	    eliminarButton.getStyle().set("color", "white").set("background-color", "red");
	    eliminarButton.addClickListener(e -> {
	        // Aquí puedes añadir la lógica para eliminar el perfil
	    	Usuario.iAdministrador.eliminarUsuario(this.u.getId_usuario());
	    	Administrador inicioAdmin = new Administrador((MainView) (Pantalla.MainView));
			Pantalla.MainView.removeAll();
	        dialog.close();  
			Pantalla.MainView.add(inicioAdmin);
			Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
	    });

	 // Añadir el icono de advertencia
	    Image warningIcon = new Image("https://thumbs.dreamstime.com/b/se%C3%B1al-de-advertencia-aislado-rojo-vector-ilustraci%C3%B3n-cautela-imagen-disponible-en-eps-formato-totalmente-editable-216588546.jpg", "Advertencia");
	    warningIcon.setWidth("60px"); // Ajusta el tamaño de la imagen
	    warningIcon.setHeight("60px");

	    botonesLayout.add(eliminarButton, warningIcon);
	    layout.add(botonesLayout);

	    // Añadir el botones al diálogo
	    dialog.add(layout);
	    
	    dialog.open(); // Abre el pop-up
	}
}