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

public class RetweetCriteria extends AbstractORMCriteria {
	public final IntegerExpression ID;
	public final StringExpression tipo;
	
	public RetweetCriteria(Criteria criteria) {
		super(criteria);
		ID = new IntegerExpression("ID", this);
		tipo = new StringExpression("tipo", this);
	}
	
	public RetweetCriteria(PersistentSession session) {
		this(session.createCriteria(Retweet.class));
	}
	
	public RetweetCriteria() throws PersistentException {
		this(diagrama_bd.MDS12425PFMurilloSuanesPersistentManager.instance().getSession());
	}
	
	public Retweet uniqueRetweet() {
		return (Retweet) super.uniqueResult();
	}
	
	public Retweet[] listRetweet() {
		java.util.List list = super.list();
		return (Retweet[]) list.toArray(new Retweet[list.size()]);
	}
}

