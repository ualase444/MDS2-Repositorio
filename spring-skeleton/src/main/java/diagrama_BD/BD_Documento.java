package diagrama_BD;

import basededatos.BDPrincipal;
import java.util.Vector;
import diagrama_BD.Documento;

public class BD_Documento {
	public BDPrincipal _bd_prin_documento;
	public Vector<Documento> _contiene_Documento = new Vector<Documento>();

	public void nuevoDocumentoTweet(int aId_tweet, String aURLDocumento, String aTipoDocumento) {
		throw new UnsupportedOperationException();
	}

	public void nuevoDocumentoComentario(int aId_usuario, int aId_comentario, String aURLDocumento, String aTipoDocumento) {
		throw new UnsupportedOperationException();
	}
}