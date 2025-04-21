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

public class Documento {
	public Documento() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == diagrama_bd.ORMConstants.KEY_DOCUMENTO_TWEETS) {
			return ORM_tweets;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_DOCUMENTO_COMENTARIOS) {
			return ORM_comentarios;
		}
		
		return null;
	}
	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
	};
	
	private int id_documento;
	
	private String imagenVideoURL;
	
	private String tipo;
	
	private java.util.Set ORM_tweets = new java.util.HashSet();
	
	private java.util.Set ORM_comentarios = new java.util.HashSet();
	
	private void setId_documento(int value) {
		this.id_documento = value;
	}
	
	public int getId_documento() {
		return id_documento;
	}
	
	public int getORMID() {
		return getId_documento();
	}
	
	public void setImagenVideoURL(String value) {
		this.imagenVideoURL = value;
	}
	
	public String getImagenVideoURL() {
		return imagenVideoURL;
	}
	
	public void setTipo(String value) {
		this.tipo = value;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	private void setORM_Tweets(java.util.Set value) {
		this.ORM_tweets = value;
	}
	
	private java.util.Set getORM_Tweets() {
		return ORM_tweets;
	}
	
	public final diagrama_bd.TweetSetCollection tweets = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_DOCUMENTO_TWEETS, diagrama_bd.ORMConstants.KEY_TWEET_DOCUMENTO, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Comentarios(java.util.Set value) {
		this.ORM_comentarios = value;
	}
	
	private java.util.Set getORM_Comentarios() {
		return ORM_comentarios;
	}
	
	public final diagrama_bd.ComentarioSetCollection comentarios = new diagrama_bd.ComentarioSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_DOCUMENTO_COMENTARIOS, diagrama_bd.ORMConstants.KEY_COMENTARIO_DOCUMENTO, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public String toString() {
		return String.valueOf(getId_documento());
	}
	
}
