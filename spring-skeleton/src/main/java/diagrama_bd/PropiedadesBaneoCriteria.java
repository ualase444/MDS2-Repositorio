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

import org.hibernate.Criteria;
import org.orm.PersistentException;
import org.orm.PersistentSession;
import org.orm.criteria.*;

public class PropiedadesBaneoCriteria extends AbstractORMCriteria {
	public final IntegerExpression ID;
	public final IntegerExpression duracion;
	
	public PropiedadesBaneoCriteria(Criteria criteria) {
		super(criteria);
		ID = new IntegerExpression("ID", this);
		duracion = new IntegerExpression("duracion", this);
	}
	
	public PropiedadesBaneoCriteria(PersistentSession session) {
		this(session.createCriteria(PropiedadesBaneo.class));
	}
	
	public PropiedadesBaneoCriteria() throws PersistentException {
		this(diagrama_bd.MDS12425PFMurilloSuanesPersistentManager.instance().getSession());
	}
	
	public PropiedadesBaneo uniquePropiedadesBaneo() {
		return (PropiedadesBaneo) super.uniqueResult();
	}
	
	public PropiedadesBaneo[] listPropiedadesBaneo() {
		java.util.List list = super.list();
		return (PropiedadesBaneo[]) list.toArray(new PropiedadesBaneo[list.size()]);
	}
}

