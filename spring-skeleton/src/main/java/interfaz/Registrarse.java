package interfaz;

import java.security.SecureRandom;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

import com.vaadin.flow.component.notification.Notification;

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
	
	protected String codigo;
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
		this._codigodeverificacionRegistro = new Codigo_de_verificacion_Registro(this);
		//Falta añadir el código que envíe el codigo de verificación al correo
		String email = this.getEmailTF().getValue();
		String regex = "^[a-z0-9\\._-]+@[a-z0-9-.]+\\.[a-zA-Z]{2,}$";
		if (email.matches(regex)) {
			this.codigo = generarCodigo();
			enviarCorreo(email, codigo);
			Notification.show("Código enviado a " + email); // Muestra el mensaje
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(this._codigodeverificacionRegistro);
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
	
	private String generarCodigo() {
	    String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%";
	    SecureRandom random = new SecureRandom();
	    StringBuilder codigo = new StringBuilder();
	    
	    for (int i = 0; i < 6; i++) { // Código de 6 caracteres
	        int index = random.nextInt(caracteres.length());
	        codigo.append(caracteres.charAt(index));
	    }
	    
	    return codigo.toString();
	}
	
	private void enviarCorreo(String destinatario, String codigo) {
	    final String remitente = "tuemail@gmail.com"; // Coloca tu correo
	    final String contraseña = "tu_contraseña";    // ⚠ NO compartas tu contraseña en código público

	    Properties prop = new Properties();
	    prop.put("mail.smtp.host", "smtp.gmail.com"); // Servidor SMTP de Gmail
	    prop.put("mail.smtp.port", "587");
	    prop.put("mail.smtp.auth", "true");
	    prop.put("mail.smtp.starttls.enable", "true");
	    
	    Session session = Session.getInstance(prop, new Authenticator() {
	        protected PasswordAuthentication getPasswordAuthentication() {
	            return new PasswordAuthentication(remitente, contraseña);
	        }
	    });

	    try {
	        Message mensaje = new MimeMessage(session);
	        mensaje.setFrom(new InternetAddress(remitente));
	        mensaje.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
	        mensaje.setSubject("Código de Verificación");
	        mensaje.setText("Tu código de verificación es: " + codigo);

	        Transport.send(mensaje);
	        System.out.println("Correo enviado con éxito.");
	    } catch (MessagingException e) {
	        e.printStackTrace();
	    }
	}
	
}