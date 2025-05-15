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

import java.util.List;
import org.hibernate.criterion.DetachedCriteria;
import org.orm.PersistentSession;
import org.orm.criteria.*;

public class DocumentoDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_documento;
	public final StringExpression imagenVideoURL;
	public final StringExpression tipo;
	public final CollectionExpression tweets;
	public final CollectionExpression comentarios;
	
	public DocumentoDetachedCriteria() {
		super(diagrama_BD.Documento.class, diagrama_BD.DocumentoCriteria.class);
		id_documento = new IntegerExpression("id_documento", this.getDetachedCriteria());
		imagenVideoURL = new StringExpression("imagenVideoURL", this.getDetachedCriteria());
		tipo = new StringExpression("tipo", this.getDetachedCriteria());
		tweets = new CollectionExpression("ORM_tweets", this.getDetachedCriteria());
		comentarios = new CollectionExpression("ORM_comentarios", this.getDetachedCriteria());
	}
	
	public DocumentoDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, diagrama_BD.DocumentoCriteria.class);
		id_documento = new IntegerExpression("id_documento", this.getDetachedCriteria());
		imagenVideoURL = new StringExpression("imagenVideoURL", this.getDetachedCriteria());
		tipo = new StringExpression("tipo", this.getDetachedCriteria());
		tweets = new CollectionExpression("ORM_tweets", this.getDetachedCriteria());
		comentarios = new CollectionExpression("ORM_comentarios", this.getDetachedCriteria());
	}
	
	public diagrama_BD.TweetDetachedCriteria createTweetsCriteria() {
		return new diagrama_BD.TweetDetachedCriteria(createCriteria("ORM_tweets"));
	}
	
	public diagrama_BD.ComentarioDetachedCriteria createComentariosCriteria() {
		return new diagrama_BD.ComentarioDetachedCriteria(createCriteria("ORM_comentarios"));
	}
	
	public Documento uniqueDocumento(PersistentSession session) {
		return (Documento) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Documento[] listDocumento(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Documento[]) list.toArray(new Documento[list.size()]);
	}
}

