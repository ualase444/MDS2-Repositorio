package interfaz;

import twitter.MainView;
import twitter.MainView.Pantalla;

public class Encabezado_Usuario_No_Registrado extends Encabezado_comun {
//	private Button _iniciarSesion;
//	private Button _registrarse;
	public Usuario_No_Registrado _usuarioNoRegistrado;
	public Encabezado _encabezado;
	public Registrarse _registrarse;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;
	
    public Encabezado_Usuario_No_Registrado(Usuario_No_Registrado usuarioNoRegistrado) {
        this._usuarioNoRegistrado = usuarioNoRegistrado;
        inicializar();
    }

    public Encabezado_Usuario_No_Registrado(Encabezado encabezado) {
        this._encabezado = encabezado;
        inicializar();
    }

    public Encabezado_Usuario_No_Registrado(API_Google aPIGoogle) {
        this._aPIGoogle = aPIGoogle;
        inicializar();
    }

    private void inicializar() {
        eliminarElementosRegistradoAdmin();
        this.getIniciarSesionBT().addClickListener(event -> IniciarSesion());
        this.getRegistrarseBT().addClickListener(event -> Registrarse());
        this.getInicioUNoR_BT().addClickListener(event -> {
        	Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
    		Pantalla.MainView.removeAll();
    		Pantalla.MainView.add(new Usuario_No_Registrado());
        });
    }
	
	private void eliminarElementosRegistradoAdmin() {
		this.getInicioAdmin_BT().setVisible(false);
		this.getInicioUR_BT().setVisible(false);
		this.getVerMiPerfil_BT().setVisible(false);
		this.getCerrarSesionBT().setVisible(false);
	}
	
	public void Registrarse() {
		this._registrarse = new Registrarse(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._registrarse);
	}

	public void IniciarSesion() {
		this._iniciarSesion = new Iniciar_Sesion(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._iniciarSesion);
	}
}