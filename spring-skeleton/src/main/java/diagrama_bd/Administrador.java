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

public class Administrador extends diagrama_bd.Usuario_Autentificado {
	public Administrador() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == diagrama_bd.ORMConstants.KEY_ADMINISTRADOR_BANEADOS) {
			return ORM_baneados;
		}
		
		return null;
	}
	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
	};
	
	private java.util.Set ORM_baneados = new java.util.HashSet();
	
	private void setORM_Baneados(java.util.Set value) {
		this.ORM_baneados = value;
	}
	
	private java.util.Set getORM_Baneados() {
		return ORM_baneados;
	}
	
	public final diagrama_bd.Usuario_RegistradoSetCollection baneados = new diagrama_bd.Usuario_RegistradoSetCollection(this, _ormAdapter, diagrama_bd.ORMConstants.KEY_ADMINISTRADOR_BANEADOS, diagrama_bd.ORMConstants.KEY_USUARIO_REGISTRADO_BANEADO_POR, diagrama_bd.ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public String toString() {
		return super.toString();
	}
	
}
