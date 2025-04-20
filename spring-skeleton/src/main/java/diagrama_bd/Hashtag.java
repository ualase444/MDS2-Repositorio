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

public class Hashtag {
	public Hashtag() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == diagrama_bd.ORMConstants.KEY_HASHTAG_PERTENECE) {
			return ORM_pertenece;
		}
		
		return null;
	}
	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
	};
	
	private int id_hashtag;
	
	private String hashtag;
	
	private java.util.Set ORM_pertenece = new java.util.HashSet();
	
	private void setId_hashtag(int value) {
		this.id_hashtag = value;
	}
	
	public int getId_hashtag() {
		return id_hashtag;
	}
	
	public int getORMID() {
		return getId_hashtag();
	}
	
	public void setHashtag(String value) {
		this.hashtag = value;
	}
	
	public String getHashtag() {
		return hashtag;
	}
	
	private void setORM_Pertenece(java.util.Set value) {
		this.ORM_pertenece = value;
	}
	
	private java.util.Set getORM_Pertenece() {
		return ORM_pertenece;
	}
	
	public final diagrama_bd.TweetSetCollection pertenece = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_HASHTAG_PERTENECE, diagrama_bd.ORMConstants.KEY_TWEET_TIENE_HASHTAG, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public String toString() {
		return String.valueOf(getId_hashtag());
	}
	
}
