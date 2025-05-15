package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.Date;
import java.util.Vector;


public class BD_Tweet {
	public BDPrincipal _bd_prin_tweet;
	public Vector<Tweet> _contiene_tweet = new Vector<Tweet>();

	public int nuevoTweet(int aId_usuario, String aContenidoTweet, Date aFechaPublicacion, String[] aMenciones) {
		throw new UnsupportedOperationException();
	}

	public int nuevoRetweet(int aId_usuario, int aId_tweetRetweeteado, String aContenidoRetweet, Date aFechaPublicacion, String[] aMenciones) {
		throw new UnsupportedOperationException();
	}

	public Tweet[] cargarTweets() {
		throw new UnsupportedOperationException();
	}
}