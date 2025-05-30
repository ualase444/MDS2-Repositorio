package diagrama_BD;

import basededatos.BDPrincipal;

import java.util.List;
import java.util.Vector;

import org.orm.PersistentException;
import org.orm.PersistentTransaction;

import diagrama_BD.Hashtag;

public class BD_Hashtag {
	public BDPrincipal _bd_prin_hashtag;
	public Vector<Hashtag> _contiene_hashtag = new Vector<Hashtag>();

	public void nuevoTweetHashtag(int id_tweet, String[] hashtags) throws PersistentException {
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			Tweet tweet = TweetDAO.getTweetByORMID(id_tweet);
			for (int i = 0; i < hashtags.length; i++) {
				Hashtag hashtag = HashtagDAO.createHashtag();
				hashtag.setHashtag(hashtags[i]);
				hashtag.pertenece.add(tweet);
				HashtagDAO.save(hashtag);
			}
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
		MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
	}

	public List<Hashtag> cargarHashtags() throws PersistentException {
		List<Hashtag> hashtags = null;
		PersistentTransaction t = MDS12425PFMurilloSuanesPersistentManager.instance()
				.getSession().beginTransaction();
		try {
			hashtags = HashtagDAO.queryHashtag(null, null);
			t.commit();
		} catch (Exception e) {
			t.rollback();
		}
		return hashtags;
	}
}