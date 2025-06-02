package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.Date;
import java.util.List;
import java.util.Vector;


public class BD_Tweet {
	public BDPrincipal _bd_prin_tweet;
	public Vector<Tweet> _contiene_tweet = new Vector<Tweet>();

	public int nuevoTweet(int id_usuario, String contenidoTweet, Date fechaPublicacion, String[] menciones) {
		throw new UnsupportedOperationException();
	}

	public int nuevoRetweet(int id_usuario, int id_tweetRetweeteado, String contenidoRetweet, Date fechaPublicacion, String[] menciones) {
		throw new UnsupportedOperationException();
	}

	public Tweet[] cargarTweets() {
		throw new UnsupportedOperationException();
	}
	
	public void eliminarTweet(int id_tweet) {
		throw new UnsupportedOperationException();
	}
	
	public Usuario_Registrado eliminarRetweet(int id_usuario, int id_tweet) {
		throw new UnsupportedOperationException();
	}
	
}