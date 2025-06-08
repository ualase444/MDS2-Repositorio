package interfaz;

import java.util.Arrays;
import java.util.Date;

import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;

public class Ver_perfil_de_Usuario_Usuario_Registrado_normal extends Ver_perfil_de_Usuario_NR_RE_comun {
//	private Dropdown _desplegableBloqueo;
//	private Button _seguirUsuario;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;

	public Ver_perfil_de_Usuario_Usuario_Registrado_normal(Ver_perfil_de_Usuario_NR_RE verperfildeUsuarioNRRE, basededatos.Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuarioNRRE = verperfildeUsuarioNRRE;
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		
		boolean sigoAlUsuario = false;
		basededatos.Usuario_Registrado[] usuariosSeguidos = Usuario.user.getSeguidosUsuario_registrados();
		for (int i = 0; i < usuariosSeguidos.length; i++) {
			if (usuariosSeguidos[i].getId_usuario() == this.u.getId_usuario()) {
				sigoAlUsuario = true;
				break;
			}
		}
		System.out.println(sigoAlUsuario);
		System.out.println("Creada vista\nUsuario.user.getSeguidosUsuario_registrados()" + Arrays.toString(usuariosSeguidos));
		System.out.println("Usuario.user.getSeguidoresUsuario_registrados()" + Arrays.toString(Usuario.user.getSeguidoresUsuario_registrados()));
		if (sigoAlUsuario) {
			this.getSeguirUsuario_BT().setText("Dejar de seguir");
		} else {
			this.getSeguirUsuario_BT().setText("Seguir usuario");
		}
		
		this.getSeguirUsuario_BT().addClickListener(event -> Seguirusuario());
		this.getBloquearUsuario_BT().addClickListener(event -> Bloquear());
	}
	
	public void Bloquear() {
		basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.bloquear(Usuario.user.getId_usuario(), this.u.getId_usuario());
		if (aux != null) {
			Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
			this.u = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(this.u.getId_usuario());
			Ver_perfil_de_Usuario recarga = new Ver_perfil_de_Usuario((Listado_de_Usuarios_item) null, this.u);
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(recarga.redirigirVerPerfilUsuario());
		}
	}

	public void Seguirusuario() {
		boolean sigoAlUsuario = false;
		basededatos.Usuario_Registrado[] usuariosSeguidos = Usuario.user.getSeguidosUsuario_registrados();
		for (int i = 0; i < usuariosSeguidos.length; i++) {
			if (usuariosSeguidos[i].getId_usuario() == this.u.getId_usuario()) {
				sigoAlUsuario = true;
				break;
			}
		}
		System.out.println(sigoAlUsuario);
		System.out.println("Usuario.user.getSeguidosUsuario_registrados()" + Arrays.toString(usuariosSeguidos));
		System.out.println("Usuario.user.getSeguidoresUsuario_registrados()" + Arrays.toString(Usuario.user.getSeguidoresUsuario_registrados()));
		if (sigoAlUsuario) {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.quitarSeguimiento(Usuario.user.getId_usuario(), this.u.getId_usuario());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.u = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(this.u.getId_usuario());
				this.getSeguirUsuario_BT().setText("Seguir usuario");
				this.getNumSeguidores_LB().setText("" + this.u.getSeguidoresUsuario_registrados().length);
			}		
			System.out.println(aux.toString());
		} else {
			basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.seguir(Usuario.user.getId_usuario(), this.u.getId_usuario(), new Date());
			if (aux != null) {
				Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
				this.u = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(this.u.getId_usuario());
				this.getSeguirUsuario_BT().setText("Dejar de seguir");
				this.getNumSeguidores_LB().setText("" + this.u.getSeguidoresUsuario_registrados().length);
			}
			System.out.println(aux.toString());
					
		}
	}
}