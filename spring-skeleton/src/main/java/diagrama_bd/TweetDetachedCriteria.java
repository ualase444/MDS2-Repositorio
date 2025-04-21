/**
 * "Visual Paradigm: DO NOT MODIFY THIS FILE!"
 * 
 * This is an automatic generated file. It will be regenerated every time 
 * you generate persistence class.
 * 
 * Modifying its content may cause the program not work, or your work may lost.
 */

/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package diagrama_bd;

import java.util.List;
import org.hibernate.criterion.DetachedCriteria;
import org.orm.PersistentSession;
import org.orm.criteria.*;

public class TweetDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_tweet;
	public final IntegerExpression publicado_porId;
	public final AssociationExpression publicado_por;
	public final IntegerExpression documentoId;
	public final AssociationExpression documento;
	public final IntegerExpression tweet_retweeteadoId;
	public final AssociationExpression tweet_retweeteado;
	public final StringExpression contenidoTweet;
	public final DateExpression fechaPublicacion;
	public final CollectionExpression tiene_hashtag;
	public final CollectionExpression retweets_Cita;
	public final CollectionExpression tiene;
	public final CollectionExpression menciones;
	public final CollectionExpression retweet_hecho_por;
	public final CollectionExpression recibe_me_gusta;
	
	public TweetDetachedCriteria() {
		super(diagrama_bd.Tweet.class, diagrama_bd.TweetCriteria.class);
		id_tweet = new IntegerExpression("id_tweet", this.getDetachedCriteria());
		publicado_porId = new IntegerExpression("publicado_por.", this.getDetachedCriteria());
		publicado_por = new AssociationExpression("publicado_por", this.getDetachedCriteria());
		documentoId = new IntegerExpression("documento.id_documento", this.getDetachedCriteria());
		documento = new AssociationExpression("documento", this.getDetachedCriteria());
		tweet_retweeteadoId = new IntegerExpression("tweet_retweeteado.id_tweet", this.getDetachedCriteria());
		tweet_retweeteado = new AssociationExpression("tweet_retweeteado", this.getDetachedCriteria());
		contenidoTweet = new StringExpression("contenidoTweet", this.getDetachedCriteria());
		fechaPublicacion = new DateExpression("fechaPublicacion", this.getDetachedCriteria());
		tiene_hashtag = new CollectionExpression("ORM_Tiene_hashtag", this.getDetachedCriteria());
		retweets_Cita = new CollectionExpression("ORM_Retweets_Cita", this.getDetachedCriteria());
		tiene = new CollectionExpression("ORM_Tiene", this.getDetachedCriteria());
		menciones = new CollectionExpression("ORM_Menciones", this.getDetachedCriteria());
		retweet_hecho_por = new CollectionExpression("ORM_Retweet_hecho_por", this.getDetachedCriteria());
		recibe_me_gusta = new CollectionExpression("ORM_Recibe_me_gusta", this.getDetachedCriteria());
	}
	
	public TweetDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, diagrama_bd.TweetCriteria.class);
		id_tweet = new IntegerExpression("id_tweet", this.getDetachedCriteria());
		publicado_porId = new IntegerExpression("publicado_por.", this.getDetachedCriteria());
		publicado_por = new AssociationExpression("publicado_por", this.getDetachedCriteria());
		documentoId = new IntegerExpression("documento.id_documento", this.getDetachedCriteria());
		documento = new AssociationExpression("documento", this.getDetachedCriteria());
		tweet_retweeteadoId = new IntegerExpression("tweet_retweeteado.id_tweet", this.getDetachedCriteria());
		tweet_retweeteado = new AssociationExpression("tweet_retweeteado", this.getDetachedCriteria());
		contenidoTweet = new StringExpression("contenidoTweet", this.getDetachedCriteria());
		fechaPublicacion = new DateExpression("fechaPublicacion", this.getDetachedCriteria());
		tiene_hashtag = new CollectionExpression("ORM_Tiene_hashtag", this.getDetachedCriteria());
		retweets_Cita = new CollectionExpression("ORM_Retweets_Cita", this.getDetachedCriteria());
		tiene = new CollectionExpression("ORM_Tiene", this.getDetachedCriteria());
		menciones = new CollectionExpression("ORM_Menciones", this.getDetachedCriteria());
		retweet_hecho_por = new CollectionExpression("ORM_Retweet_hecho_por", this.getDetachedCriteria());
		recibe_me_gusta = new CollectionExpression("ORM_Recibe_me_gusta", this.getDetachedCriteria());
	}
	
	public Usuario_RegistradoDetachedCriteria createPublicado_porCriteria() {
		return new Usuario_RegistradoDetachedCriteria(createCriteria("publicado_por"));
	}
	
	public DocumentoDetachedCriteria createDocumentoCriteria() {
		return new DocumentoDetachedCriteria(createCriteria("documento"));
	}
	
	public TweetDetachedCriteria createTweet_retweeteadoCriteria() {
		return new TweetDetachedCriteria(createCriteria("tweet_retweeteado"));
	}
	
	public diagrama_bd.HashtagDetachedCriteria createTiene_hashtagCriteria() {
		return new diagrama_bd.HashtagDetachedCriteria(createCriteria("ORM_Tiene_hashtag"));
	}
	
	public diagrama_bd.TweetDetachedCriteria createRetweets_CitaCriteria() {
		return new diagrama_bd.TweetDetachedCriteria(createCriteria("ORM_Retweets_Cita"));
	}
	
	public diagrama_bd.ComentarioDetachedCriteria createTieneCriteria() {
		return new diagrama_bd.ComentarioDetachedCriteria(createCriteria("ORM_Tiene"));
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createMencionesCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_Menciones"));
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createRetweet_hecho_porCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_Retweet_hecho_por"));
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createRecibe_me_gustaCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_Recibe_me_gusta"));
	}
	
	public Tweet uniqueTweet(PersistentSession session) {
		return (Tweet) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Tweet[] listTweet(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Tweet[]) list.toArray(new Tweet[list.size()]);
	}
}

