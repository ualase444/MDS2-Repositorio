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

public class RetweetDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression ID;
	public final StringExpression tipo;
	
	public RetweetDetachedCriteria() {
		super(diagrama_bd.Retweet.class, diagrama_bd.RetweetCriteria.class);
		ID = new IntegerExpression("ID", this.getDetachedCriteria());
		tipo = new StringExpression("tipo", this.getDetachedCriteria());
	}
	
	public RetweetDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, diagrama_bd.RetweetCriteria.class);
		ID = new IntegerExpression("ID", this.getDetachedCriteria());
		tipo = new StringExpression("tipo", this.getDetachedCriteria());
	}
	
	public Retweet uniqueRetweet(PersistentSession session) {
		return (Retweet) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Retweet[] listRetweet(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Retweet[]) list.toArray(new Retweet[list.size()]);
	}
}

