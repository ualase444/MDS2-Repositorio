package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.Date;
import java.util.Vector;


public class BD_Comentario {
	public BDPrincipal _bd_prin_comentario;
	public Vector<Comentario> _contiene_comentario = new Vector<Comentario>();

	public int nuevoComentario(int id_usuario, int id_tweet, String contenidoComentario, Date fechaPublicacion) {
		throw new UnsupportedOperationException();
	}
}