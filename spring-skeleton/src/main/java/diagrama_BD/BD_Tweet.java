package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.orm.PersistentException;
import org.orm.PersistentTransaction;


public class BD_Tweet {
	public BDPrincipal _bd_prin_tweet;
	public Vector<Tweet> _contiene_tweet = new Vector<Tweet>();

	public int nuevoTweet(int id_usuario, String contenidoTweet, Date fechaPublicacion, String[] menciones) {
		throw new UnsupportedOperationException();
	}

	public int nuevoRetweet(int id_usuario, int id_tweetRetweeteado, String contenidoRetweet, Date fechaPublicacion, String[] menciones) {
		throw new UnsupportedOperationException();
	}

	public Tweet[] cargarTweets() throws PersistentException {
		Tweet[] tweets = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			tweets = TweetDAO.listTweetByQuery(null, null);
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
		return tweets;
	}
	
	public void eliminarTweet(int id_tweet) throws PersistentException {
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			Tweet tweet = TweetDAO.getTweetByORMID(id_tweet);
			TweetDAO.delete(tweet);
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
	}
	
	public Usuario_Registrado eliminarRetweet(int id_usuario, int id_tweet) {
		throw new UnsupportedOperationException();
	}
	
}