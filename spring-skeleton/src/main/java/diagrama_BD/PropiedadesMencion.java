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
package diagrama_BD;

import java.io.Serializable;
import javax.persistence.*;
@Entity
@org.hibernate.annotations.Proxy(lazy=false)
@Table(name="PropiedadesMencion")
public class PropiedadesMencion implements Serializable {
	public PropiedadesMencion() {
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == diagrama_BD.ORMConstants.KEY_PROPIEDADESMENCION_TWEET) {
			this.tweet = (diagrama_BD.Tweet) owner;
		}
		
		else if (key == diagrama_BD.ORMConstants.KEY_PROPIEDADESMENCION_USUARIO_REGISTRADO) {
			this.usuario_Registrado = (diagrama_BD.Usuario_Registrado) owner;
		}
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public void setOwner(Object owner, int key) {
			this_setOwner(owner, key);
		}
		
	};
	
	@Column(name="ID", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="DIAGRAMA_BD_PROPIEDADESMENCION_ID_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="DIAGRAMA_BD_PROPIEDADESMENCION_ID_GENERATOR", strategy="native")	
	private int ID;
	
	@Column(name="Fecha", nullable=true)	
	@Temporal(TemporalType.DATE)	
	private java.util.Date fecha;
	
	@ManyToOne(targetEntity=diagrama_BD.Usuario_Registrado.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns({ @JoinColumn(name="Usuario_RegistradoUsuario_AutentificadoId_usuario", referencedColumnName="Usuario_AutentificadoId_usuario", nullable=false) })	
	private diagrama_BD.Usuario_Registrado usuario_Registrado;
	
	@ManyToOne(targetEntity=diagrama_BD.Tweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns({ @JoinColumn(name="TweetId_tweet", referencedColumnName="Id_tweet", nullable=false) })	
	private diagrama_BD.Tweet tweet;
	
	private void setID(int value) {
		this.ID = value;
	}
	
	public int getID() {
		return ID;
	}
	
	public int getORMID() {
		return getID();
	}
	
	public void setFecha(java.util.Date value) {
		this.fecha = value;
	}
	
	public java.util.Date getFecha() {
		return fecha;
	}
	
	public void setTweet(diagrama_BD.Tweet value) {
		if (tweet != null) {
			tweet.propiedadesMencions.remove(this);
		}
		if (value != null) {
			value.propiedadesMencions.add(this);
		}
	}
	
	public diagrama_BD.Tweet getTweet() {
		return tweet;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Tweet(diagrama_BD.Tweet value) {
		this.tweet = value;
	}
	
	private diagrama_BD.Tweet getORM_Tweet() {
		return tweet;
	}
	
	public void setUsuario_Registrado(diagrama_BD.Usuario_Registrado value) {
		if (usuario_Registrado != null) {
			usuario_Registrado.propiedadesMencions.remove(this);
		}
		if (value != null) {
			value.propiedadesMencions.add(this);
		}
	}
	
	public diagrama_BD.Usuario_Registrado getUsuario_Registrado() {
		return usuario_Registrado;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Usuario_Registrado(diagrama_BD.Usuario_Registrado value) {
		this.usuario_Registrado = value;
	}
	
	private diagrama_BD.Usuario_Registrado getORM_Usuario_Registrado() {
		return usuario_Registrado;
	}
	
	public String toString() {
		return String.valueOf(getID());
	}
	
}
