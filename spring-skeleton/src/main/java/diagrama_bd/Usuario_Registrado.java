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

public class Usuario_Registrado extends diagrama_bd.Usuario_Autentificado {
	public Usuario_Registrado() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_COMENTARIOS) {
			return ORM_me_gusta_Comentarios;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_TWEETS) {
			return ORM_tweets;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_MENCIONADO_EN) {
			return ORM_mencionado_en;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_COMENTARIOS_PUBLICADOS) {
			return ORM_comentarios_publicados;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_RETWEET_HECHOS) {
			return ORM_retweet_hechos;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_TWEETS) {
			return ORM_me_gusta_tweets;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDORES) {
			return ORM_seguidores;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_METIENENBLOQUEADO) {
			return ORM_meTienenBloqueado;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDOS) {
			return ORM_seguidos;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BLOQUEADOS) {
			return ORM_bloqueados;
		}
		
		return null;
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BANEADO_POR) {
			this.baneado_por = (diagrama_bd.Administrador) owner;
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
	
	private String descripcion;
	
	private String imagenFondoURL;
	
	private String fotoPerfilURL;
	
	private String correoElectronico;
	
	private diagrama_bd.Administrador baneado_por;
	
	private java.util.Set ORM_me_gusta_Comentarios = new java.util.HashSet();
	
	private java.util.Set ORM_tweets = new java.util.HashSet();
	
	private java.util.Set ORM_mencionado_en = new java.util.HashSet();
	
	private java.util.Set ORM_comentarios_publicados = new java.util.HashSet();
	
	private java.util.Set ORM_retweet_hechos = new java.util.HashSet();
	
	private java.util.Set ORM_me_gusta_tweets = new java.util.HashSet();
	
	private java.util.Set ORM_seguidores = new java.util.HashSet();
	
	private java.util.Set ORM_meTienenBloqueado = new java.util.HashSet();
	
	private java.util.Set ORM_seguidos = new java.util.HashSet();
	
	private java.util.Set ORM_bloqueados = new java.util.HashSet();
	
	public void setDescripcion(String value) {
		this.descripcion = value;
	}
	
	public String getDescripcion() {
		return descripcion;
	}
	
	public void setImagenFondoURL(String value) {
		this.imagenFondoURL = value;
	}
	
	public String getImagenFondoURL() {
		return imagenFondoURL;
	}
	
	public void setFotoPerfilURL(String value) {
		this.fotoPerfilURL = value;
	}
	
	public String getFotoPerfilURL() {
		return fotoPerfilURL;
	}
	
	public void setCorreoElectronico(String value) {
		this.correoElectronico = value;
	}
	
	public String getCorreoElectronico() {
		return correoElectronico;
	}
	
	private void setORM_Me_gusta_Comentarios(java.util.Set value) {
		this.ORM_me_gusta_Comentarios = value;
	}
	
	private java.util.Set getORM_Me_gusta_Comentarios() {
		return ORM_me_gusta_Comentarios;
	}
	
	public final diagrama_bd.ComentarioSetCollection me_gusta_Comentarios = new diagrama_bd.ComentarioSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_COMENTARIOS, diagrama_bd.ORMConstants.KEY_COMENTARIO_RECIBE_ME_GUSTA, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Tweets(java.util.Set value) {
		this.ORM_tweets = value;
	}
	
	private java.util.Set getORM_Tweets() {
		return ORM_tweets;
	}
	
	public final diagrama_bd.TweetSetCollection tweets = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_TWEETS, diagrama_bd.ORMConstants.KEY_TWEET_PUBLICADO_POR, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Mencionado_en(java.util.Set value) {
		this.ORM_mencionado_en = value;
	}
	
	private java.util.Set getORM_Mencionado_en() {
		return ORM_mencionado_en;
	}
	
	public final diagrama_bd.TweetSetCollection mencionado_en = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_MENCIONADO_EN, diagrama_bd.ORMConstants.KEY_TWEET_MENCIONES, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Comentarios_publicados(java.util.Set value) {
		this.ORM_comentarios_publicados = value;
	}
	
	private java.util.Set getORM_Comentarios_publicados() {
		return ORM_comentarios_publicados;
	}
	
	public final diagrama_bd.ComentarioSetCollection comentarios_publicados = new diagrama_bd.ComentarioSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_COMENTARIOS_PUBLICADOS, diagrama_bd.ORMConstants.KEY_COMENTARIO_PUBLICADO_POR, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Retweet_hechos(java.util.Set value) {
		this.ORM_retweet_hechos = value;
	}
	
	private java.util.Set getORM_Retweet_hechos() {
		return ORM_retweet_hechos;
	}
	
	public final diagrama_bd.TweetSetCollection retweet_hechos = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_RETWEET_HECHOS, diagrama_bd.ORMConstants.KEY_TWEET_RETWEET_HECHO_POR, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Me_gusta_tweets(java.util.Set value) {
		this.ORM_me_gusta_tweets = value;
	}
	
	private java.util.Set getORM_Me_gusta_tweets() {
		return ORM_me_gusta_tweets;
	}
	
	public final diagrama_bd.TweetSetCollection me_gusta_tweets = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_TWEETS, diagrama_bd.ORMConstants.KEY_TWEET_RECIBE_ME_GUSTA, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Seguidores(java.util.Set value) {
		this.ORM_seguidores = value;
	}
	
	private java.util.Set getORM_Seguidores() {
		return ORM_seguidores;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection seguidores = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDORES, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDOS, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public void setBaneado_por(diagrama_bd.Administrador value) {
		if (baneado_por != null) {
			baneado_por.baneados.remove(this);
		}
		if (value != null) {
			value.baneados.add(this);
		}
	}
	
	public diagrama_bd.Administrador getBaneado_por() {
		return baneado_por;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Baneado_por(diagrama_bd.Administrador value) {
		this.baneado_por = value;
	}
	
	private diagrama_bd.Administrador getORM_Baneado_por() {
		return baneado_por;
	}
	
	private void setORM_MeTienenBloqueado(java.util.Set value) {
		this.ORM_meTienenBloqueado = value;
	}
	
	private java.util.Set getORM_MeTienenBloqueado() {
		return ORM_meTienenBloqueado;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection meTienenBloqueado = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_METIENENBLOQUEADO, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BLOQUEADOS, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Seguidos(java.util.Set value) {
		this.ORM_seguidos = value;
	}
	
	private java.util.Set getORM_Seguidos() {
		return ORM_seguidos;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection seguidos = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDOS, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDORES, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Bloqueados(java.util.Set value) {
		this.ORM_bloqueados = value;
	}
	
	private java.util.Set getORM_Bloqueados() {
		return ORM_bloqueados;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection bloqueados = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BLOQUEADOS, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_METIENENBLOQUEADO, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public String toString() {
		return super.toString();
	}
	
}
