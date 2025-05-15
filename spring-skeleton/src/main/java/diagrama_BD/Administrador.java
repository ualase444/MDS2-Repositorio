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
@Table(name="Administrador")
@Inheritance(strategy=InheritanceType.JOINED)
@PrimaryKeyJoinColumn(name="Usuario_AutentificadoId_usuario", referencedColumnName="Id_usuario")
public class Administrador extends diagrama_BD.Usuario_Autentificado implements Serializable {
	public Administrador() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == diagrama_BD.ORMConstants.KEY_ADMINISTRADOR_PROPIEDADESBANEOS) {
			return ORM_propiedadesBaneos;
		}
		
		return null;
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
	};
	
	@OneToMany(mappedBy="administrador", targetEntity=diagrama_BD.PropiedadesBaneo.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_propiedadesBaneos = new java.util.HashSet();
	
	public diagrama_BD.Usuario_Registrado[] getUsuario_Registrados() {
		java.util.ArrayList lValues = new java.util.ArrayList(5);
		for(java.util.Iterator lIter = propiedadesBaneos.getIterator();lIter.hasNext();) {
			lValues.add(((diagrama_BD.PropiedadesBaneo)lIter.next()).getUsuario_Registrado());
		}
		return (diagrama_BD.Usuario_Registrado[])lValues.toArray(new diagrama_BD.Usuario_Registrado[lValues.size()]);
	}
	
	public void removeUsuario_Registrado(diagrama_BD.Usuario_Registrado aUsuario_Registrado) {
		diagrama_BD.PropiedadesBaneo[] lPropiedadesBaneos = propiedadesBaneos.toArray();
		for(int i = 0; i < lPropiedadesBaneos.length; i++) {
			if(lPropiedadesBaneos[i].getUsuario_Registrado().equals(aUsuario_Registrado)) {
				propiedadesBaneos.remove(lPropiedadesBaneos[i]);
			}
		}
	}
	
	public void addUsuario_Registrado(diagrama_BD.PropiedadesBaneo aPropiedadesBaneo, diagrama_BD.Usuario_Registrado aUsuario_Registrado) {
		aPropiedadesBaneo.setUsuario_Registrado(aUsuario_Registrado);
		propiedadesBaneos.add(aPropiedadesBaneo);
	}
	
	public diagrama_BD.PropiedadesBaneo getPropiedadesBaneoByUsuario_Registrado(diagrama_BD.Usuario_Registrado aUsuario_Registrado) {
		diagrama_BD.PropiedadesBaneo[] lPropiedadesBaneos = propiedadesBaneos.toArray();
		for(int i = 0; i < lPropiedadesBaneos.length; i++) {
			if(lPropiedadesBaneos[i].getUsuario_Registrado().equals(aUsuario_Registrado)) {
				return lPropiedadesBaneos[i];
			}
		}
		return null;
	}
	
	private void setORM_PropiedadesBaneos(java.util.Set value) {
		this.ORM_propiedadesBaneos = value;
	}
	
	private java.util.Set getORM_PropiedadesBaneos() {
		return ORM_propiedadesBaneos;
	}
	
	@Transient	
	public final diagrama_BD.PropiedadesBaneoSetCollection propiedadesBaneos = new diagrama_BD.PropiedadesBaneoSetCollection(this, _ormAdapter, diagrama_BD.ORMConstants.KEY_ADMINISTRADOR_PROPIEDADESBANEOS, diagrama_BD.ORMConstants.KEY_PROPIEDADESBANEO_ADMINISTRADOR, diagrama_BD.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public String toString() {
		return super.toString();
	}
	
}
