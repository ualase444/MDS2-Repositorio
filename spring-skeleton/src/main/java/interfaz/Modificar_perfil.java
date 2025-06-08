package interfaz;

import com.vaadin.flow.component.notification.Notification;

import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;
import vistas.VistaModificarperfil;

public class Modificar_perfil extends VistaModificarperfil {
	//private Label _modificaTuPerfil;
	//private TextField _nick;
	//private TextField _descripcion;
	//private TextField _fotoDePerfil;
	//private TextField _imagenDeFondo;
	//private TextField _contrasena;
	//private TextField _repetirContrasena;
	//private Image _fotoDePerfilP;
	//private Image _imagenDeFondoP;
	//private Button _guardarCambios;
	//private Label _imagenDeFondoPL;
	//private Label _fotoDePerfilPL;
	//private TextField _correoElectronico;
	public Ver_mi_perfil _vermiperfil;
	public Modificado_perfil_con_exito _modificadoperfilconexito;
	public Codigo_de_verificacion_Modificar_correo _codigodeverificacionModificarcorreo;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;

	public Modificar_perfil(Ver_mi_perfil vermiperfil) {
		this.getErrorRelleneTodosLosCampos_LY().setVisible(false);
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		this._vermiperfil = vermiperfil;
		
		this.getNick_TF().setValue(Usuario.user.getNickname());
		this.getDescripcion_TF().setValue(Usuario.user.getDescripcion());
		this.getFotoDePerfilURL_TF().setValue(Usuario.user.getFotoPerfilURL());
		this.getImagenDeFondoURL_TF().setValue(Usuario.user.getImagenFondoURL());
		this.getEmail_TF().setValue(Usuario.user.getCorreoElectronico());
		
		EncabezadoUsuarioRegistrado();
		this.getGuardarCambios_BT().addClickListener(event -> Validarcambiodedatos());
	}
	
	public void Modificadoperfilconexito() {
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(new Modificado_perfil_con_exito(this));
	}

	public void CodigodeverificacionModificarcorreo() {
		this._codigodeverificacionModificarcorreo = new Codigo_de_verificacion_Modificar_correo(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._codigodeverificacionModificarcorreo);
	}

	public void Validarcambiodedatos() {
		this.getErrorRelleneTodosLosCampos_LY().setVisible(false);
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		
		String regexContrasena = "^(?=.*[A-Z])(?=.*[¡!¿?@#$%^_\\+=;`<>&]).{8,14}$";
		String regexEmail = "^[a-z0-9\\._-]+@[a-z0-9-.]+\\.[a-zA-Z]{2,}$";
		
		if (this.getNick_TF().getValue().trim().isEmpty() || this.getDescripcion_TF().getValue().trim().isEmpty() || this.getFotoDePerfilURL_TF().getValue().trim().isEmpty()
				|| this.getImagenDeFondoURL_TF().getValue().trim().isEmpty() || this.getEmail_TF().getValue().trim().isEmpty() || this.getContrasenaPF().getValue().trim().isEmpty() || this.getRepetirContrasenaPF().getValue().trim().isEmpty()) {
			this.getErrorRelleneTodosLosCampos_LY().setVisible(true);
		} else if (!this.getContrasenaPF().getValue().matches(regexContrasena)) {
			this.getErrorFormatoContrasena_LY().setVisible(true);
		} else if (!this.getContrasenaPF().getValue().equals(this.getRepetirContrasenaPF().getValue())) {
			this.getErrorLasContrasenasNoCoinciden_LY().setVisible(true);
		} else if (this.getEmail_TF().getValue().trim().matches(regexEmail)) {
			if (Usuario.iUsuarioRegistrado.validacionCorreo(this.getEmail_TF().getValue()) == null) {
				CodigodeverificacionModificarcorreo();
			} else if (Usuario.user.getCorreoElectronico().equals(this.getEmail_TF().getValue().trim())){
				basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.modificarPerfilSimple(Usuario.user.getId_usuario(),
						this.getNick_TF().getValue().trim(),
						this.getDescripcion_TF().getValue().trim(),
						this.getImagenDeFondoURL_TF().getValue().trim(),
						this.getFotoDePerfilURL_TF().getValue().trim(),
						this.getContrasenaPF().getValue().trim());
				if (aux != null) {
					Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
					Modificadoperfilconexito();
				} else {
					Notification.show("Ha habido un problema al modificar el perfil");
				}
			} else
				Notification.show("Este correo ya está registrado en otro usuario, ingresa un correo válido.");
		} else
			Notification.show("Por favor, ingresa un correo válido.");
	}

	public void EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioRegistrado);
	}
}