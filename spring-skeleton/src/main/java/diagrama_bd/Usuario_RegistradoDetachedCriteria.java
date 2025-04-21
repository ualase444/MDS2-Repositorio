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

public class Usuario_RegistradoDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_usuario;
	public final StringExpression nickname;
	public final StringExpression contrasena;
	public final StringExpression descripcion;
	public final StringExpression imagenFondoURL;
	public final StringExpression fotoPerfilURL;
	public final StringExpression correoElectronico;
	public final IntegerExpression baneado_porId;
	public final AssociationExpression baneado_por;
	public final CollectionExpression me_gusta_Comentarios;
	public final CollectionExpression tweets;
	public final CollectionExpression mencionado_en;
	public final CollectionExpression comentarios_publicados;
	public final CollectionExpression retweet_hechos;
	public final CollectionExpression me_gusta_tweets;
	public final CollectionExpression seguidores;
	public final CollectionExpression meTienenBloqueado;
	public final CollectionExpression seguidos;
	public final CollectionExpression bloqueados;
	
	public Usuario_RegistradoDetachedCriteria() {
		super(diagrama_bd.Usuario_Registrado.class, diagrama_bd.Usuario_RegistradoCriteria.class);
		id_usuario = new IntegerExpression("id_usuario", this.getDetachedCriteria());
		nickname = new StringExpression("nickname", this.getDetachedCriteria());
		contrasena = new StringExpression("contrasena", this.getDetachedCriteria());
		descripcion = new StringExpression("descripcion", this.getDetachedCriteria());
		imagenFondoURL = new StringExpression("imagenFondoURL", this.getDetachedCriteria());
		fotoPerfilURL = new StringExpression("fotoPerfilURL", this.getDetachedCriteria());
		correoElectronico = new StringExpression("correoElectronico", this.getDetachedCriteria());
		baneado_porId = new IntegerExpression("baneado_por.", this.getDetachedCriteria());
		baneado_por = new AssociationExpression("baneado_por", this.getDetachedCriteria());
		me_gusta_Comentarios = new CollectionExpression("ORM_Me_gusta_Comentarios", this.getDetachedCriteria());
		tweets = new CollectionExpression("ORM_Tweets", this.getDetachedCriteria());
		mencionado_en = new CollectionExpression("ORM_Mencionado_en", this.getDetachedCriteria());
		comentarios_publicados = new CollectionExpression("ORM_Comentarios_publicados", this.getDetachedCriteria());
		retweet_hechos = new CollectionExpression("ORM_Retweet_hechos", this.getDetachedCriteria());
		me_gusta_tweets = new CollectionExpression("ORM_Me_gusta_tweets", this.getDetachedCriteria());
		seguidores = new CollectionExpression("ORM_Seguidores", this.getDetachedCriteria());
		meTienenBloqueado = new CollectionExpression("ORM_MeTienenBloqueado", this.getDetachedCriteria());
		seguidos = new CollectionExpression("ORM_Seguidos", this.getDetachedCriteria());
		bloqueados = new CollectionExpression("ORM_Bloqueados", this.getDetachedCriteria());
	}
	
	public Usuario_RegistradoDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, diagrama_bd.Usuario_RegistradoCriteria.class);
		id_usuario = new IntegerExpression("id_usuario", this.getDetachedCriteria());
		nickname = new StringExpression("nickname", this.getDetachedCriteria());
		contrasena = new StringExpression("contrasena", this.getDetachedCriteria());
		descripcion = new StringExpression("descripcion", this.getDetachedCriteria());
		imagenFondoURL = new StringExpression("imagenFondoURL", this.getDetachedCriteria());
		fotoPerfilURL = new StringExpression("fotoPerfilURL", this.getDetachedCriteria());
		correoElectronico = new StringExpression("correoElectronico", this.getDetachedCriteria());
		baneado_porId = new IntegerExpression("baneado_por.", this.getDetachedCriteria());
		baneado_por = new AssociationExpression("baneado_por", this.getDetachedCriteria());
		me_gusta_Comentarios = new CollectionExpression("ORM_Me_gusta_Comentarios", this.getDetachedCriteria());
		tweets = new CollectionExpression("ORM_Tweets", this.getDetachedCriteria());
		mencionado_en = new CollectionExpression("ORM_Mencionado_en", this.getDetachedCriteria());
		comentarios_publicados = new CollectionExpression("ORM_Comentarios_publicados", this.getDetachedCriteria());
		retweet_hechos = new CollectionExpression("ORM_Retweet_hechos", this.getDetachedCriteria());
		me_gusta_tweets = new CollectionExpression("ORM_Me_gusta_tweets", this.getDetachedCriteria());
		seguidores = new CollectionExpression("ORM_Seguidores", this.getDetachedCriteria());
		meTienenBloqueado = new CollectionExpression("ORM_MeTienenBloqueado", this.getDetachedCriteria());
		seguidos = new CollectionExpression("ORM_Seguidos", this.getDetachedCriteria());
		bloqueados = new CollectionExpression("ORM_Bloqueados", this.getDetachedCriteria());
	}
	
	public AdministradorDetachedCriteria createBaneado_porCriteria() {
		return new AdministradorDetachedCriteria(createCriteria("baneado_por"));
	}
	
	public diagrama_bd.ComentarioDetachedCriteria createMe_gusta_ComentariosCriteria() {
		return new diagrama_bd.ComentarioDetachedCriteria(createCriteria("ORM_Me_gusta_Comentarios"));
	}
	
	public diagrama_bd.TweetDetachedCriteria createTweetsCriteria() {
		return new diagrama_bd.TweetDetachedCriteria(createCriteria("ORM_Tweets"));
	}
	
	public diagrama_bd.TweetDetachedCriteria createMencionado_enCriteria() {
		return new diagrama_bd.TweetDetachedCriteria(createCriteria("ORM_Mencionado_en"));
	}
	
	public diagrama_bd.ComentarioDetachedCriteria createComentarios_publicadosCriteria() {
		return new diagrama_bd.ComentarioDetachedCriteria(createCriteria("ORM_Comentarios_publicados"));
	}
	
	public diagrama_bd.TweetDetachedCriteria createRetweet_hechosCriteria() {
		return new diagrama_bd.TweetDetachedCriteria(createCriteria("ORM_Retweet_hechos"));
	}
	
	public diagrama_bd.TweetDetachedCriteria createMe_gusta_tweetsCriteria() {
		return new diagrama_bd.TweetDetachedCriteria(createCriteria("ORM_Me_gusta_tweets"));
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createSeguidoresCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_Seguidores"));
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createMeTienenBloqueadoCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_MeTienenBloqueado"));
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createSeguidosCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_Seguidos"));
	}
	
	public diagrama_bd.Usuario_RegistradoDetachedCriteria createBloqueadosCriteria() {
		return new diagrama_bd.Usuario_RegistradoDetachedCriteria(createCriteria("ORM_Bloqueados"));
	}
	
	public Usuario_Registrado uniqueUsuario_Registrado(PersistentSession session) {
		return (Usuario_Registrado) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Usuario_Registrado[] listUsuario_Registrado(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Usuario_Registrado[]) list.toArray(new Usuario_Registrado[list.size()]);
	}
}

