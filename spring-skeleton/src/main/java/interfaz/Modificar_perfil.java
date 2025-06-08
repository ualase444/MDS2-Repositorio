package interfaz;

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
		
		EncabezadoUsuarioRegistrado();
		this.getGuardarCambios_BT().addClickListener(event -> Validarcambiodedatos());
	}
	
	public void Modificadoperfilconexito() {
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(new Modificado_perfil_con_exito(this));
	}

	public void CodigodeverificacionModificarcorreo() {
		throw new UnsupportedOperationException();
	}

	public void Validarcambiodedatos() {
		this.getErrorRelleneTodosLosCampos_LY().setVisible(false);
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		String regex = "^(?=.*[A-Z])(?=.*[¡!¿?@#$%^_\\+=;`<>&]).{8,14}$";
		if (this.getNick_TF().getValue().trim().isEmpty() || this.getDescripcion_TF().getValue().trim().isEmpty() || this.getFotoDePerfilURL_TF().getValue().trim().isEmpty()
				|| this.getImagenDeFondoURL_TF().getValue().trim().isEmpty() || this.getEmail_TF().getValue().trim().isEmpty() || this.getContrasenaPF().getValue().trim().isEmpty() || this.getRepetirContrasenaPF().getValue().trim().isEmpty()) {
			this.getErrorRelleneTodosLosCampos_LY().setVisible(true);
		} else if (!this.getContrasenaPF().getValue().matches(regex)) {
			this.getErrorFormatoContrasena_LY().setVisible(true);
		} else if (!this.getContrasenaPF().getValue().equals(this.getRepetirContrasenaPF().getValue())) {
			this.getErrorLasContrasenasNoCoinciden_LY().setVisible(true);
		} else if (Usuario.iUsuarioNoRegistrado.validacionCorreo(this.getEmail_TF().getValue()) == null) {
			
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.modificarPerfilSimple(Usuario.user.getId_usuario(),
					this.getNick_TF().getValue().trim(),
					this.getDescripcion_TF().getValue().trim(),
					this.getImagenDeFondoURL_TF().getValue().trim(),
					this.getFotoDePerfilURL_TF().getValue().trim(),
					this.getContrasenaPF().getValue().trim());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				Modificadoperfilconexito();
			}
		}
			
	}

	public void EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioRegistrado);
	}
}