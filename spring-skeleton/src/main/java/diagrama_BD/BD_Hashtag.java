package diagrama_BD;

import basededatos.BDPrincipal;
import java.util.Vector;
import diagrama_BD.Hashtag;

public class BD_Hashtag {
	public BDPrincipal _bd_prin_hashtag;
	public Vector<Hashtag> _contiene_hashtag = new Vector<Hashtag>();

	public void nuevoTweetHashtag(int aId_tweet, String[] aHashtags) {
		throw new UnsupportedOperationException();
	}

	public Hashtag[] cargarHashtags() {
		throw new UnsupportedOperationException();
	}
}