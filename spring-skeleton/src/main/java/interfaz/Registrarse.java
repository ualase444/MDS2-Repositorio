package interfaz;

import java.security.SecureRandom;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

import com.vaadin.flow.component.notification.Notification;

import basededatos.iUsuarioRegistrado;
import twitter.MainView.Pantalla;
import vistas.VistaRegistrarse;

public class Registrarse extends VistaRegistrarse{
//	private Label _registrarse;
//	private TextField _nick;
//	private TextField _descripcion;
//	private TextField _imagenDeFondo;
//	private TextField _fotoDePerfil;
//	private TextField _correoElectronico;
//	private TextField _contrasena;
//	private TextField _repetirContrasena;
//	private Image _fotoDePerfilP;
//	private Image _imagenDeFondoP;
//	private Button _cancelar;
//	private Button _registrarseB;
//	private Label _fotoDePerfilPL;
//	private Label _imagenDeFondoPL;
	public Iniciar_Sesion _iniciarSesion;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;
	public Codigo_de_verificacion_Registro _codigodeverificacionRegistro;
	
	public Registrarse(Iniciar_Sesion iniciarSesion) {
		this._iniciarSesion = iniciarSesion;
		inicializar();
	}
	
	public Registrarse(Encabezado_Usuario_No_Registrado encabezadoUsuarioNoRegistrado) {
		this._encabezadoUsuarioNoRegistrado = encabezadoUsuarioNoRegistrado;
		inicializar();
	}
	
	private void inicializar() {
		this.getErrorRelleneTodosLosCampos_LY().setVisible(false);
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getRegistrarseBT().addClickListener(event -> ValidacionRegistro());
	}
	
	public void CodigodeverificacionRegistro() {
		String email = this.getEmailTF().getValue();
		String regex = "^[a-z0-9\\._-]+@[a-z0-9-.]+\\.[a-zA-Z]{2,}$";
		if (email.matches(regex)) {
			basededatos.BDPrincipal bd = new basededatos.BDPrincipal();
			if (bd.validacionCorreo(email) == null) {
				Pantalla.MainView.removeAll();
				this._codigodeverificacionRegistro = new Codigo_de_verificacion_Registro(this);
				Pantalla.MainView.add(this._codigodeverificacionRegistro);
			} else
				Notification.show("Este correo ya está registrado, ingresa un correo válido.");
		} else
			Notification.show("Por favor, ingresa un correo válido.");
	}

	public void ValidacionRegistro() {
		this.getErrorRelleneTodosLosCampos_LY().setVisible(false);
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		String regex = "^(?=.*[A-Z])(?=.*[¡!¿?@#$%^_\\+=;`<>&]).{8,14}$";
		if (this.getNickTF().getValue().trim().isEmpty() || this.getDescripcionTF().getValue().trim().isEmpty() || this.getuRLFotoDePerfilTF().getValue().trim().isEmpty()
				|| this.getuRLImagenDeFondoTF().getValue().trim().isEmpty() || this.getEmailTF().getValue().trim().isEmpty() || this.getContrasenaTF().getValue().trim().isEmpty() || this.getRepetirContrasenaTF().getValue().trim().isEmpty()) {
			this.getErrorRelleneTodosLosCampos_LY().setVisible(true);
		} else if (!this.getContrasenaTF().getValue().matches(regex)) {
			this.getErrorFormatoContrasena_LY().setVisible(true);
		} else if (!this.getContrasenaTF().getValue().equals(this.getRepetirContrasenaTF().getValue())) {
			this.getErrorLasContrasenasNoCoinciden_LY().setVisible(true);
		} else
			CodigodeverificacionRegistro();	
	}
}