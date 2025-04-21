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

public class Tweet {
	public Tweet() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == diagrama_bd.ORMConstants.KEY_TWEET_TIENE_HASHTAG) {
			return ORM_tiene_hashtag;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_TWEET_RETWEETS_CITA) {
			return ORM_retweets_Cita;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_TWEET_TIENE) {
			return ORM_tiene;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_TWEET_MENCIONES) {
			return ORM_menciones;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_TWEET_RETWEET_HECHO_POR) {
			return ORM_retweet_hecho_por;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_TWEET_RECIBE_ME_GUSTA) {
			return ORM_recibe_me_gusta;
		}
		
		return null;
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == diagrama_bd.ORMConstants.KEY_TWEET_PUBLICADO_POR) {
			this.publicado_por = (diagrama_bd.Usuario_Registrado) owner;
		}
		
		else if (key == diagrama_bd.ORMConstants.KEY_TWEET_DOCUMENTO) {
			this.documento = (diagrama_bd.Documento) owner;
		}
		
		else if (key == diagrama_bd.ORMConstants.KEY_TWEET_TWEET_RETWEETEADO) {
			this.tweet_retweeteado = (diagrama_bd.Tweet) owner;
		}
	}
	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
		public void setOwner(Object owner, int key) {
			this_setOwner(owner, key);
		}
		
	};
	
	private int id_tweet;
	
	private diagrama_bd.Usuario_Registrado publicado_por;
	
	private diagrama_bd.Documento documento;
	
	private diagrama_bd.Tweet tweet_retweeteado;
	
	private String contenidoTweet;
	
	private java.util.Date fechaPublicacion;
	
	private java.util.Set ORM_tiene_hashtag = new java.util.HashSet();
	
	private java.util.Set ORM_retweets_Cita = new java.util.HashSet();
	
	private java.util.Set ORM_tiene = new java.util.HashSet();
	
	private java.util.Set ORM_menciones = new java.util.HashSet();
	
	private java.util.Set ORM_retweet_hecho_por = new java.util.HashSet();
	
	private java.util.Set ORM_recibe_me_gusta = new java.util.HashSet();
	
	private void setId_tweet(int value) {
		this.id_tweet = value;
	}
	
	public int getId_tweet() {
		return id_tweet;
	}
	
	public int getORMID() {
		return getId_tweet();
	}
	
	public void setContenidoTweet(String value) {
		this.contenidoTweet = value;
	}
	
	public String getContenidoTweet() {
		return contenidoTweet;
	}
	
	public void setFechaPublicacion(java.util.Date value) {
		this.fechaPublicacion = value;
	}
	
	public java.util.Date getFechaPublicacion() {
		return fechaPublicacion;
	}
	
	private void setORM_Tiene_hashtag(java.util.Set value) {
		this.ORM_tiene_hashtag = value;
	}
	
	private java.util.Set getORM_Tiene_hashtag() {
		return ORM_tiene_hashtag;
	}
	
	public final diagrama_bd.HashtagSetCollection tiene_hashtag = new diagrama_bd.HashtagSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_TWEET_TIENE_HASHTAG, diagrama_bd.ORMConstants.KEY_HASHTAG_PERTENECE, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Retweets_Cita(java.util.Set value) {
		this.ORM_retweets_Cita = value;
	}
	
	private java.util.Set getORM_Retweets_Cita() {
		return ORM_retweets_Cita;
	}
	
	public final diagrama_bd.TweetSetCollection retweets_Cita = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_TWEET_RETWEETS_CITA, diagrama_bd.ORMConstants.KEY_TWEET_TWEET_RETWEETEADO, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Tiene(java.util.Set value) {
		this.ORM_tiene = value;
	}
	
	private java.util.Set getORM_Tiene() {
		return ORM_tiene;
	}
	
	public final diagrama_bd.ComentarioSetCollection tiene = new diagrama_bd.ComentarioSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_TWEET_TIENE, diagrama_bd.ORMConstants.KEY_COMENTARIO_PERTENECE, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public void setPublicado_por(diagrama_bd.Usuario_Registrado value) {
		if (publicado_por != null) {
			publicado_por.tweets.remove(this);
		}
		if (value != null) {
			value.tweets.add(this);
		}
	}
	
	public diagrama_bd.Usuario_Registrado getPublicado_por() {
		return publicado_por;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Publicado_por(diagrama_bd.Usuario_Registrado value) {
		this.publicado_por = value;
	}
	
	private diagrama_bd.Usuario_Registrado getORM_Publicado_por() {
		return publicado_por;
	}
	
	private void setORM_Menciones(java.util.Set value) {
		this.ORM_menciones = value;
	}
	
	private java.util.Set getORM_Menciones() {
		return ORM_menciones;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection menciones = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_TWEET_MENCIONES, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_MENCIONADO_EN, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Retweet_hecho_por(java.util.Set value) {
		this.ORM_retweet_hecho_por = value;
	}
	
	private java.util.Set getORM_Retweet_hecho_por() {
		return ORM_retweet_hecho_por;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection retweet_hecho_por = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_TWEET_RETWEET_HECHO_POR, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_RETWEET_HECHOS, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Recibe_me_gusta(java.util.Set value) {
		this.ORM_recibe_me_gusta = value;
	}
	
	private java.util.Set getORM_Recibe_me_gusta() {
		return ORM_recibe_me_gusta;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection recibe_me_gusta = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_TWEET_RECIBE_ME_GUSTA, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_TWEETS, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public void setDocumento(diagrama_bd.Documento value) {
		if (documento != null) {
			documento.tweets.remove(this);
		}
		if (value != null) {
			value.tweets.add(this);
		}
	}
	
	public diagrama_bd.Documento getDocumento() {
		return documento;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Documento(diagrama_bd.Documento value) {
		this.documento = value;
	}
	
	private diagrama_bd.Documento getORM_Documento() {
		return documento;
	}
	
	public void setTweet_retweeteado(diagrama_bd.Tweet value) {
		if (tweet_retweeteado != null) {
			tweet_retweeteado.retweets_Cita.remove(this);
		}
		if (value != null) {
			value.retweets_Cita.add(this);
		}
	}
	
	public diagrama_bd.Tweet getTweet_retweeteado() {
		return tweet_retweeteado;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Tweet_retweeteado(diagrama_bd.Tweet value) {
		this.tweet_retweeteado = value;
	}
	
	private diagrama_bd.Tweet getORM_Tweet_retweeteado() {
		return tweet_retweeteado;
	}
	
	public String toString() {
		return String.valueOf(getId_tweet());
	}
	
}
