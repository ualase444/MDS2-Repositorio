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

public class ComentarioDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_comentario;
	public final CollectionExpression recibe_me_gusta;
	public final IntegerExpression perteneceId;
	public final AssociationExpression pertenece;
	public final IntegerExpression documentoId;
	public final AssociationExpression documento;
	public final StringExpression contenidoComentario;
	public final DateExpression fechaPublicacion;
	public final IntegerExpression publicado_porId;
	public final AssociationExpression publicado_por;
	
	public ComentarioDetachedCriteria() {
		super(diagrama_bd.Comentario.class, diagrama_bd.ComentarioCriteria.class);
		id_comentario = new IntegerExpression("id_comentario", this.getDetachedCriteria());
		recibe_me_gusta = new CollectionExpression("ORM_Recibe_me_gusta", this.getDetachedCriteria());
		perteneceId = new IntegerExpression("pertenece.id_tweet", this.getDetachedCriteria());
		pertenece = new AssociationExpression("pertenece", this.getDetachedCriteria());
		documentoId = new IntegerExpression("documento.id_documento", this.getDetachedCriteria());
		documento = new AssociationExpression("documento", this.getDetachedCriteria());
		contenidoComentario = new StringExpression("contenidoComentario", this.getDetachedCriteria());
		fechaPublicacion = new DateExpression("fechaPublicacion", this.getDetachedCriteria());
		publicado_porId = new IntegerExpression("publicado_por.", this.getDetachedCriteria());
		publicado_por = new AssociationExpression("publicado_por", this.getDetachedCriteria());
	}
	
	public ComentarioDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, diagrama_bd.ComentarioCriteria.class);
		id_comentario = new IntegerExpression("id_comentario", this.getDetachedCriteria());
		recibe_me_gusta = new CollectionExpression("ORM_Recibe_me_gusta", this.getDetachedCriteria());
		perteneceId = new IntegerExpression("pertenece.id_tweet", this.getDetachedCriteria());
		pertenece = new AssociationExpression("pertenece", this.getDetachedCriteria());
		documentoId = new IntegerExpression("documento.id_documento", this.getDetachedCriteria());
		documento = new AssociationExpression("documento", this.getDetachedCriteria());
		contenidoComentario = new StringExpression("contenidoComentario", this.getDetachedCriteria());
		fechaPublicacion = new DateExpression("fechaPublicacion", this.getDetachedCriteria());
		publicado_porId = new IntegerExpression("publicado_por.", this.getDetachedCriteria());
		publicado_por = new AssociationExpression("publicado_por", this.getDetachedCriteria());
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createRecibe_me_gustaCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_Recibe_me_gusta"));
	}
	
	public TweetDetachedCriteria createPerteneceCriteria() {
		return new TweetDetachedCriteria(createCriteria("pertenece"));
	}
	
	public DocumentoDetachedCriteria createDocumentoCriteria() {
		return new DocumentoDetachedCriteria(createCriteria("documento"));
	}
	
	public Usuario_RegistradoDetachedCriteria createPublicado_porCriteria() {
		return new Usuario_RegistradoDetachedCriteria(createCriteria("publicado_por"));
	}
	
	public Comentario uniqueComentario(PersistentSession session) {
		return (Comentario) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Comentario[] listComentario(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Comentario[]) list.toArray(new Comentario[list.size()]);
	}
}

