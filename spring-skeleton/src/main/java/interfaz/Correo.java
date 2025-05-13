package interfaz;

import java.security.SecureRandom;
import java.util.Properties;

import com.vaadin.flow.component.notification.Notification;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class Correo {
	public Codigo_de_verificacion _codigodeverificacion;
	public Codigo_de_verificacion_Registro _codigodeverificacionRegistro;
	public Codigo_de_verificacion_Modificar_correo _codigodeverificacionmodificarcorreo;
	
	private String codigo;
	public Correo(Codigo_de_verificacion codigodeverificacion, String email) {
		this._codigodeverificacion = codigodeverificacion;
		Validacionverificacion(email);
	}
	
	public Correo(Codigo_de_verificacion_Registro codigodeverificacionRegistro, String email) {
		this._codigodeverificacionRegistro = codigodeverificacionRegistro;
		ValidacionverificacionRegistro(email);
	}
	
	public Correo(Codigo_de_verificacion_Modificar_correo codigodeverificacionmodificarcorreo, String email) {
		this._codigodeverificacionmodificarcorreo = codigodeverificacionmodificarcorreo;
		Validarcambiodecorreo(email);
	}
	
	public void ValidacionverificacionRegistro(String email) {
		this.codigo = generarCodigo();
		enviarCorreo(email, codigo);
		Notification.show("Código enviado a " + email); // Muestra el mensaje
	}

	public void Validacionverificacion(String email) {
		this.codigo = generarCodigo();
		enviarCorreo(email, codigo);
		Notification.show("Código enviado a " + email); // Muestra el mensaje
	}
	
	public void Validarcambiodecorreo(String email) {
		this.codigo = generarCodigo();
		enviarCorreo(email, codigo);
		Notification.show("Código enviado a " + email); // Muestra el mensaje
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
	    final String remitente = "tate111104@gmail.com"; // Coloca tu correo
	    final String contraseña = "nhvflcjrelbnnbng";    // ⚠ NO compartas tu contraseña en código público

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

	public String getCodigo() {
		return codigo;
	}
	
}