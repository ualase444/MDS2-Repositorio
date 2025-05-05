package interfaz;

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
		this._vermiperfil = vermiperfil;
		
		EncabezadoUsuarioRegistrado();
		this.getGuardarCambios_BT().addClickListener(event -> Validarcambiodedatos());
	}
	
	public void Modificadoperfilconexito() {
		throw new UnsupportedOperationException();
	}

	public void CodigodeverificacionModificarcorreo() {
		throw new UnsupportedOperationException();
	}

	public void Validarcambiodedatos() {
		throw new UnsupportedOperationException();
	}

	public void EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioRegistrado);
	}
}