package interfaz;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Ver_mi_perfil extends Ver_perfil_de_Usuario_NR_RE_Admin_comun {
//	private Button _publicarTweet;
//	private Button _listadoDeMenciones;
//	private Button _listadoDeSeguimiento;
//	private Button _listadoDeRetweets;
//	private Dropdown _desplegableEliminarPerfil;
//	private Button _modificarPerfil;
//	private Label _notificaciones;
//	private Label _publicarTweetL;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;
	public Lista_de_notificaciones _listadenotificaciones;
	public Modificar_perfil _modificarperfil;
	public Publicar_un_tweet _publicaruntweet;

	public Ver_mi_perfil(Encabezado_Usuario_Registrado encabezadoUsuarioRegistrado, basededatos.Usuario_Registrado u) {
		super(u);
		this._encabezadoUsuarioRegistrado = encabezadoUsuarioRegistrado;
		inicializar();
	}
	
	public Ver_mi_perfil(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin, basededatos.Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
		inicializar();
	}
	
	private void inicializar(){
		this.getSeguirUsuario_BT().setVisible(false);
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		this.getBanearUsuario_BT().setVisible(false);
		this.getEliminarUsuario_BT().setVisible(false);
		this.getListadoUsuariosTexto_H3().setVisible(false);
		this.getListadoUsuariosContent().setVisible(false);
		
		Listadenotificaciones();
		this.getModificarPerfil_BT().addClickListener(event -> Modificarperfil());
		this.getEliminarPerfil_BT().addClickListener(event -> Eliminarperfil());
		this.getMenciones_BT().addClickListener(event -> Listadodemenciones());
		this.getSeguimiento_BT().addClickListener(event -> Listadodeseguimiento());
		this.getRetweets_BT().addClickListener(event -> Listadoderetweets());
		this.getPublicarTweet_BT().addClickListener(event -> Publicaruntweet());
	}
	
	public void Eliminarperfil() {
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
	    Label mensaje = new Label("¿Seguro que desea eliminar el perfil?");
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
	    	Usuario.iUsuarioRegistrado.eliminarPerfil(Usuario.user.getId_usuario());
	    	Usuario.user = null;
	    	Usuario.tipoUsuario = TipoUsuario.NO_REGISTRADO;
	    	Usuario_No_Registrado inicioNoRegistrado = new Usuario_No_Registrado();
			Pantalla.MainView.removeAll();
	        dialog.close();  
			Pantalla.MainView.add(inicioNoRegistrado);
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


	public void Listadenotificaciones() {
		this._listadenotificaciones = new Lista_de_notificaciones(this);		
		this.getNotificacionesContent().as(VerticalLayout.class).add(this._listadenotificaciones.redirigirLista(1));
	}

	public void Listadodemenciones() {
		this.getNotificacionesContent().removeAllChildren();
		this.getNotificacionesContent().as(VerticalLayout.class).add(this._listadenotificaciones.redirigirLista(0));
	}

	public void Listadodeseguimiento() {
		this.getNotificacionesContent().removeAllChildren();
		this.getNotificacionesContent().as(VerticalLayout.class).add(this._listadenotificaciones.redirigirLista(1));
	}

	public void Listadoderetweets() {
		this.getNotificacionesContent().removeAllChildren();
		this.getNotificacionesContent().as(VerticalLayout.class).add(this._listadenotificaciones.redirigirLista(2));
	}

	public void Modificarperfil() {
		this._modificarperfil = new Modificar_perfil(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._modificarperfil);
	}

	public void Publicaruntweet() {
		this._publicaruntweet = new Publicar_un_tweet(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._publicaruntweet);
	}
}