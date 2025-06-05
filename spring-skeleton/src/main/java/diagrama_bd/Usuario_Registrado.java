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

import java.io.Serializable;
import javax.persistence.*;
@Entity
@org.hibernate.annotations.Proxy(lazy=false)
@Table(name="Usuario_Registrado")
@Inheritance(strategy=InheritanceType.JOINED)
@PrimaryKeyJoinColumn(name="Usuario_AutentificadoId_usuario", referencedColumnName="Id_usuario")
public class Usuario_Registrado extends diagrama_bd.Usuario_Autentificado implements Serializable {
	public Usuario_Registrado() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_COMENTARIOS) {
			return ORM_me_gusta_Comentarios;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_TWEETS) {
			return ORM_tweets;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_COMENTARIOS_PUBLICADOS) {
			return ORM_comentarios_publicados;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_PROPIEDADESMENCIONS) {
			return ORM_propiedadesMencions;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_RETWEETS) {
			return ORM_retweets;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_TWEETS) {
			return ORM_me_gusta_tweets;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDORESPROPIEDADESSEGUIDOSS) {
			return ORM_seguidoresPropiedadesseguidoss;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_METIENENBLOQUEADO) {
			return ORM_meTienenBloqueado;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDOSPROPIEDADESSEGUIDOSS) {
			return ORM_seguidosPropiedadesseguidoss;
		}
		else if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BLOQUEADOS) {
			return ORM_bloqueados;
		}
		
		return null;
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_PROPIEDADESBANEO) {
			this.propiedadesBaneo = (diagrama_bd.PropiedadesBaneo) owner;
		}
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
		public void setOwner(Object owner, int key) {
			this_setOwner(owner, key);
		}
		
	};
	
	@Column(name="Descripcion", nullable=true, length=255)	
	private String descripcion;
	
	@Column(name="ImagenFondoURL", nullable=true, length=255)	
	private String imagenFondoURL;
	
	@Column(name="FotoPerfilURL", nullable=true, length=255)	
	private String fotoPerfilURL;
	
	@Column(name="CorreoElectronico", nullable=true, length=255)	
	private String correoElectronico;
	
	@ManyToMany(targetEntity=diagrama_bd.Comentario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Comentario_Usuario_Registrado2", joinColumns={ @JoinColumn(name="Usuario_RegistradoUsuario_AutentificadoId_usuario") }, inverseJoinColumns={ @JoinColumn(name="ComentarioId_comentario") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_me_gusta_Comentarios = new java.util.HashSet();
	
	@OneToMany(mappedBy="publicado_por", targetEntity=diagrama_bd.Tweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_tweets = new java.util.HashSet();
	
	@OneToMany(mappedBy="publicado_por", targetEntity=diagrama_bd.Comentario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_comentarios_publicados = new java.util.HashSet();
	
	@OneToMany(mappedBy="usuario_Registrado", targetEntity=diagrama_bd.PropiedadesMencion.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_propiedadesMencions = new java.util.HashSet();
	
	@OneToMany(mappedBy="usuario_Registrado", targetEntity=diagrama_bd.Retweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_retweets = new java.util.HashSet();
	
	@ManyToMany(targetEntity=diagrama_bd.Tweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Tweet_Usuario_Registrado2", joinColumns={ @JoinColumn(name="Usuario_RegistradoUsuario_AutentificadoId_usuario") }, inverseJoinColumns={ @JoinColumn(name="TweetId_tweet") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_me_gusta_tweets = new java.util.HashSet();
	
	@OneToMany(mappedBy="seguidosUsuario_registrado", targetEntity=diagrama_bd.PropiedadesSeguidos.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_seguidoresPropiedadesseguidoss = new java.util.HashSet();
	
	@OneToOne(mappedBy="usuario_Registrado", targetEntity=diagrama_bd.PropiedadesBaneo.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	private diagrama_bd.PropiedadesBaneo propiedadesBaneo;
	
	@ManyToMany(targetEntity=diagrama_bd.Usuario_Registrado.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Usuario_Registrado_Usuario_Registrado2", joinColumns={ @JoinColumn(name="Usuario_RegistradoUsuario_AutentificadoId_usuario2") }, inverseJoinColumns={ @JoinColumn(name="Usuario_RegistradoUsuario_AutentificadoId_usuario") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_meTienenBloqueado = new java.util.HashSet();
	
	@OneToMany(mappedBy="seguidoresUsuario_registrado", targetEntity=diagrama_bd.PropiedadesSeguidos.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_seguidosPropiedadesseguidoss = new java.util.HashSet();
	
	@ManyToMany(mappedBy="ORM_meTienenBloqueado", targetEntity=diagrama_bd.Usuario_Registrado.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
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
	
	@Transient	
	public final diagrama_bd.ComentarioSetCollection me_gusta_Comentarios = new diagrama_bd.ComentarioSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_COMENTARIOS, diagrama_bd.ORMConstants.KEY_COMENTARIO_RECIBE_ME_GUSTA, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Tweets(java.util.Set value) {
		this.ORM_tweets = value;
	}
	
	private java.util.Set getORM_Tweets() {
		return ORM_tweets;
	}
	
	@Transient	
	public final diagrama_bd.TweetSetCollection tweets = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_TWEETS, diagrama_bd.ORMConstants.KEY_TWEET_PUBLICADO_POR, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Comentarios_publicados(java.util.Set value) {
		this.ORM_comentarios_publicados = value;
	}
	
	private java.util.Set getORM_Comentarios_publicados() {
		return ORM_comentarios_publicados;
	}
	
	@Transient	
	public final diagrama_bd.ComentarioSetCollection comentarios_publicados = new diagrama_bd.ComentarioSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_COMENTARIOS_PUBLICADOS, diagrama_bd.ORMConstants.KEY_COMENTARIO_PUBLICADO_POR, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public diagrama_bd.Tweet[] getMencionado_enTweets() {
		java.util.ArrayList lValues = new java.util.ArrayList(5);
		for(java.util.Iterator lIter = propiedadesMencions.getIterator();lIter.hasNext();) {
			lValues.add(((diagrama_bd.PropiedadesMencion)lIter.next()).getTweet());
		}
		return (diagrama_bd.Tweet[])lValues.toArray(new diagrama_bd.Tweet[lValues.size()]);
	}
	
	public void removeMencionado_enTweet(diagrama_bd.Tweet aTweet) {
		diagrama_bd.PropiedadesMencion[] lPropiedadesMencions = propiedadesMencions.toArray();
		for(int i = 0; i < lPropiedadesMencions.length; i++) {
			if(lPropiedadesMencions[i].getTweet().equals(aTweet)) {
				propiedadesMencions.remove(lPropiedadesMencions[i]);
			}
		}
	}
	
	public void addMencionado_enTweet(diagrama_bd.PropiedadesMencion aPropiedadesMencion, diagrama_bd.Tweet aTweet) {
		aPropiedadesMencion.setTweet(aTweet);
		propiedadesMencions.add(aPropiedadesMencion);
	}
	
	public diagrama_bd.PropiedadesMencion getPropiedadesMencionByMencionado_enTweet(diagrama_bd.Tweet aTweet) {
		diagrama_bd.PropiedadesMencion[] lPropiedadesMencions = propiedadesMencions.toArray();
		for(int i = 0; i < lPropiedadesMencions.length; i++) {
			if(lPropiedadesMencions[i].getTweet().equals(aTweet)) {
				return lPropiedadesMencions[i];
			}
		}
		return null;
	}
	
	private void setORM_PropiedadesMencions(java.util.Set value) {
		this.ORM_propiedadesMencions = value;
	}
	
	private java.util.Set getORM_PropiedadesMencions() {
		return ORM_propiedadesMencions;
	}
	
	@Transient	
	public final diagrama_bd.PropiedadesMencionSetCollection propiedadesMencions = new diagrama_bd.PropiedadesMencionSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_PROPIEDADESMENCIONS, diagrama_bd.ORMConstants.KEY_PROPIEDADESMENCION_USUARIO_REGISTRADO, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public diagrama_bd.Tweet[] getRetweet_hechosTweets() {
		java.util.ArrayList lValues = new java.util.ArrayList(5);
		for(java.util.Iterator lIter = retweets.getIterator();lIter.hasNext();) {
			lValues.add(((diagrama_bd.Retweet)lIter.next()).getTweet());
		}
		return (diagrama_bd.Tweet[])lValues.toArray(new diagrama_bd.Tweet[lValues.size()]);
	}
	
	public void removeRetweet_hechosTweet(diagrama_bd.Tweet aTweet) {
		diagrama_bd.Retweet[] lRetweets = retweets.toArray();
		for(int i = 0; i < lRetweets.length; i++) {
			if(lRetweets[i].getTweet().equals(aTweet)) {
				retweets.remove(lRetweets[i]);
			}
		}
	}
	
	public void addRetweet_hechosTweet(diagrama_bd.Retweet aRetweet, diagrama_bd.Tweet aTweet) {
		aRetweet.setTweet(aTweet);
		retweets.add(aRetweet);
	}
	
	public diagrama_bd.Retweet getRetweetByRetweet_hechosTweet(diagrama_bd.Tweet aTweet) {
		diagrama_bd.Retweet[] lRetweets = retweets.toArray();
		for(int i = 0; i < lRetweets.length; i++) {
			if(lRetweets[i].getTweet().equals(aTweet)) {
				return lRetweets[i];
			}
		}
		return null;
	}
	
	private void setORM_Retweets(java.util.Set value) {
		this.ORM_retweets = value;
	}
	
	private java.util.Set getORM_Retweets() {
		return ORM_retweets;
	}
	
	@Transient	
	public final diagrama_bd.RetweetSetCollection retweets = new diagrama_bd.RetweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_RETWEETS, diagrama_bd.ORMConstants.KEY_RETWEET_USUARIO_REGISTRADO, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Me_gusta_tweets(java.util.Set value) {
		this.ORM_me_gusta_tweets = value;
	}
	
	private java.util.Set getORM_Me_gusta_tweets() {
		return ORM_me_gusta_tweets;
	}
	
	@Transient	
	public final diagrama_bd.TweetSetCollection me_gusta_tweets = new diagrama_bd.TweetSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_ME_GUSTA_TWEETS, diagrama_bd.ORMConstants.KEY_TWEET_RECIBE_ME_GUSTA, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public diagrama_bd.Usuario_Registrado[] getSeguidoresUsuario_registrados() {
		java.util.ArrayList lValues = new java.util.ArrayList(5);
		for(java.util.Iterator lIter = seguidoresPropiedadesseguidoss.getIterator();lIter.hasNext();) {
			lValues.add(((diagrama_bd.PropiedadesSeguidos)lIter.next()).getSeguidoresUsuario_registrado());
		}
		return (diagrama_bd.Usuario_Registrado[])lValues.toArray(new diagrama_bd.Usuario_Registrado[lValues.size()]);
	}
	
	public void removeSeguidoresUsuario_registrado(diagrama_bd.Usuario_Registrado aSeguidoresUsuario_registrado) {
		diagrama_bd.PropiedadesSeguidos[] lSeguidoresPropiedadesseguidoss = seguidoresPropiedadesseguidoss.toArray();
		for(int i = 0; i < lSeguidoresPropiedadesseguidoss.length; i++) {
			if(lSeguidoresPropiedadesseguidoss[i].getSeguidoresUsuario_registrado().equals(aSeguidoresUsuario_registrado)) {
				seguidoresPropiedadesseguidoss.remove(lSeguidoresPropiedadesseguidoss[i]);
			}
		}
	}
	
	public void addSeguidoresUsuario_registrado(diagrama_bd.PropiedadesSeguidos aPropiedadesSeguidos, diagrama_bd.Usuario_Registrado aSeguidoresUsuario_registrado) {
		aPropiedadesSeguidos.setSeguidoresUsuario_registrado(aSeguidoresUsuario_registrado);
		seguidoresPropiedadesseguidoss.add(aPropiedadesSeguidos);
	}
	
	public diagrama_bd.PropiedadesSeguidos getPropiedadesSeguidosBySeguidoresUsuario_registrado(diagrama_bd.Usuario_Registrado aSeguidoresUsuario_registrado) {
		diagrama_bd.PropiedadesSeguidos[] lSeguidoresPropiedadesseguidoss = seguidoresPropiedadesseguidoss.toArray();
		for(int i = 0; i < lSeguidoresPropiedadesseguidoss.length; i++) {
			if(lSeguidoresPropiedadesseguidoss[i].getSeguidoresUsuario_registrado().equals(aSeguidoresUsuario_registrado)) {
				return lSeguidoresPropiedadesseguidoss[i];
			}
		}
		return null;
	}
	
	private void setORM_SeguidoresPropiedadesseguidoss(java.util.Set value) {
		this.ORM_seguidoresPropiedadesseguidoss = value;
	}
	
	private java.util.Set getORM_SeguidoresPropiedadesseguidoss() {
		return ORM_seguidoresPropiedadesseguidoss;
	}
	
	@Transient	
	public final diagrama_bd.PropiedadesSeguidosSetCollection seguidoresPropiedadesseguidoss = new diagrama_bd.PropiedadesSeguidosSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDORESPROPIEDADESSEGUIDOSS, diagrama_bd.ORMConstants.KEY_PROPIEDADESSEGUIDOS_SEGUIDOSUSUARIO_REGISTRADO, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public diagrama_bd.Administrador getAdministrador() {
		if(propiedadesBaneo != null) {
			return propiedadesBaneo.getAdministrador();
		}
		else {
			return null;
		}
	}
	
	public void removeAdministrador() {
		if(propiedadesBaneo!= null) {
			propiedadesBaneo.setAdministrador(null);
			this.setPropiedadesBaneo(null);
		}
	}
	
	public void addAdministrador(diagrama_bd.PropiedadesBaneo aPropiedadesBaneo, diagrama_bd.Administrador aAdministrador) {
		this.setPropiedadesBaneo(aPropiedadesBaneo);
		aPropiedadesBaneo.setAdministrador(aAdministrador);
	}
	
	public void setPropiedadesBaneo(diagrama_bd.PropiedadesBaneo value) {
		if (this.propiedadesBaneo != value) {
			diagrama_bd.PropiedadesBaneo lpropiedadesBaneo = this.propiedadesBaneo;
			this.propiedadesBaneo = value;
			if (value != null) {
				propiedadesBaneo.setUsuario_Registrado(this);
			}
			if (lpropiedadesBaneo != null && lpropiedadesBaneo.getUsuario_Registrado() == this) {
				lpropiedadesBaneo.setUsuario_Registrado(null);
			}
		}
	}
	
	public diagrama_bd.PropiedadesBaneo getPropiedadesBaneo() {
		return propiedadesBaneo;
	}
	
	private void setORM_MeTienenBloqueado(java.util.Set value) {
		this.ORM_meTienenBloqueado = value;
	}
	
	private java.util.Set getORM_MeTienenBloqueado() {
		return ORM_meTienenBloqueado;
	}
	
	@Transient	
	public final diagrama_bd.Usuario_RegistradoSetCollection meTienenBloqueado = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_METIENENBLOQUEADO, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BLOQUEADOS, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public diagrama_bd.Usuario_Registrado[] getSeguidosUsuario_registrados() {
		java.util.ArrayList lValues = new java.util.ArrayList(5);
		for(java.util.Iterator lIter = seguidosPropiedadesseguidoss.getIterator();lIter.hasNext();) {
			lValues.add(((diagrama_bd.PropiedadesSeguidos)lIter.next()).getSeguidosUsuario_registrado());
		}
		return (diagrama_bd.Usuario_Registrado[])lValues.toArray(new diagrama_bd.Usuario_Registrado[lValues.size()]);
	}
	
	public void removeSeguidosUsuario_registrado(diagrama_bd.Usuario_Registrado aSeguidosUsuario_registrado) {
		diagrama_bd.PropiedadesSeguidos[] lSeguidosPropiedadesseguidoss = seguidosPropiedadesseguidoss.toArray();
		for(int i = 0; i < lSeguidosPropiedadesseguidoss.length; i++) {
			if(lSeguidosPropiedadesseguidoss[i].getSeguidosUsuario_registrado().equals(aSeguidosUsuario_registrado)) {
				seguidosPropiedadesseguidoss.remove(lSeguidosPropiedadesseguidoss[i]);
			}
		}
	}
	
	public void addSeguidosUsuario_registrado(diagrama_bd.PropiedadesSeguidos aPropiedadesSeguidos, diagrama_bd.Usuario_Registrado aSeguidosUsuario_registrado) {
		aPropiedadesSeguidos.setSeguidosUsuario_registrado(aSeguidosUsuario_registrado);
		seguidosPropiedadesseguidoss.add(aPropiedadesSeguidos);
	}
	
	public diagrama_bd.PropiedadesSeguidos getPropiedadesSeguidosBySeguidosUsuario_registrado(diagrama_bd.Usuario_Registrado aSeguidosUsuario_registrado) {
		diagrama_bd.PropiedadesSeguidos[] lSeguidosPropiedadesseguidoss = seguidosPropiedadesseguidoss.toArray();
		for(int i = 0; i < lSeguidosPropiedadesseguidoss.length; i++) {
			if(lSeguidosPropiedadesseguidoss[i].getSeguidosUsuario_registrado().equals(aSeguidosUsuario_registrado)) {
				return lSeguidosPropiedadesseguidoss[i];
			}
		}
		return null;
	}
	
	private void setORM_SeguidosPropiedadesseguidoss(java.util.Set value) {
		this.ORM_seguidosPropiedadesseguidoss = value;
	}
	
	private java.util.Set getORM_SeguidosPropiedadesseguidoss() {
		return ORM_seguidosPropiedadesseguidoss;
	}
	
	@Transient	
	public final diagrama_bd.PropiedadesSeguidosSetCollection seguidosPropiedadesseguidoss = new diagrama_bd.PropiedadesSeguidosSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_SEGUIDOSPROPIEDADESSEGUIDOSS, diagrama_bd.ORMConstants.KEY_PROPIEDADESSEGUIDOS_SEGUIDORESUSUARIO_REGISTRADO, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Bloqueados(java.util.Set value) {
		this.ORM_bloqueados = value;
	}
	
	private java.util.Set getORM_Bloqueados() {
		return ORM_bloqueados;
	}
	
	@Transient	
	public final diagrama_bd.Usuario_RegistradoSetCollection bloqueados = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BLOQUEADOS, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_METIENENBLOQUEADO, diagrama_bd.ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public String toString() {
		return super.toString();
	}
	
}
