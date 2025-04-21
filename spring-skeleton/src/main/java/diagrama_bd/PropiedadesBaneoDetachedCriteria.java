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

public class PropiedadesBaneoDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression ID;
	public final IntegerExpression duracion;
	
	public PropiedadesBaneoDetachedCriteria() {
		super(diagrama_bd.PropiedadesBaneo.class, diagrama_bd.PropiedadesBaneoCriteria.class);
		ID = new IntegerExpression("ID", this.getDetachedCriteria());
		duracion = new IntegerExpression("duracion", this.getDetachedCriteria());
	}
	
	public PropiedadesBaneoDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, diagrama_bd.PropiedadesBaneoCriteria.class);
		ID = new IntegerExpression("ID", this.getDetachedCriteria());
		duracion = new IntegerExpression("duracion", this.getDetachedCriteria());
	}
	
	public PropiedadesBaneo uniquePropiedadesBaneo(PersistentSession session) {
		return (PropiedadesBaneo) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public PropiedadesBaneo[] listPropiedadesBaneo(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (PropiedadesBaneo[]) list.toArray(new PropiedadesBaneo[list.size()]);
	}
}

