package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.Date;
import java.util.Vector;

public class BD_Administrador {
	public BDPrincipal _bd_prin_admin;
	public Vector<Administrador> _contiene_admin = new Vector<Administrador>();

	public Administrador loginAdmin(String aNombreUsuario, String aContrasena) {
		throw new UnsupportedOperationException();
	}

	public Administrador banear(int aId_administrador, int aId_usuarioBaneado, int aDuracionBaneo, Date aFechaInicioBaneo) {
		throw new UnsupportedOperationException();
	}
}