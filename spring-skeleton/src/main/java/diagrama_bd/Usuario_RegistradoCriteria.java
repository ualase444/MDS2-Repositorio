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

public class Usuario_RegistradoCriteria extends AbstractORMCriteria {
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
	
	public Usuario_RegistradoCriteria(Criteria criteria) {
		super(criteria);
		id_usuario = new IntegerExpression("id_usuario", this);
		nickname = new StringExpression("nickname", this);
		contrasena = new StringExpression("contrasena", this);
		descripcion = new StringExpression("descripcion", this);
		imagenFondoURL = new StringExpression("imagenFondoURL", this);
		fotoPerfilURL = new StringExpression("fotoPerfilURL", this);
		correoElectronico = new StringExpression("correoElectronico", this);
		baneado_porId = new IntegerExpression("baneado_por.", this);
		baneado_por = new AssociationExpression("baneado_por", this);
		me_gusta_Comentarios = new CollectionExpression("ORM_Me_gusta_Comentarios", this);
		tweets = new CollectionExpression("ORM_Tweets", this);
		mencionado_en = new CollectionExpression("ORM_Mencionado_en", this);
		comentarios_publicados = new CollectionExpression("ORM_Comentarios_publicados", this);
		retweet_hechos = new CollectionExpression("ORM_Retweet_hechos", this);
		me_gusta_tweets = new CollectionExpression("ORM_Me_gusta_tweets", this);
		seguidores = new CollectionExpression("ORM_Seguidores", this);
		meTienenBloqueado = new CollectionExpression("ORM_MeTienenBloqueado", this);
		seguidos = new CollectionExpression("ORM_Seguidos", this);
		bloqueados = new CollectionExpression("ORM_Bloqueados", this);
	}
	
	public Usuario_RegistradoCriteria(PersistentSession session) {
		this(session.createCriteria(Usuario_Registrado.class));
	}
	
	public Usuario_RegistradoCriteria() throws PersistentException {
		this(diagrama_bd.MDS12425PFMurilloSuanesPersistentManager.instance().getSession());
	}
	
	public AdministradorCriteria createBaneado_porCriteria() {
		return new AdministradorCriteria(createCriteria("baneado_por"));
	}
	
	public diagrama_bd.ComentarioCriteria createMe_gusta_ComentariosCriteria() {
		return new diagrama_bd.ComentarioCriteria(createCriteria("ORM_Me_gusta_Comentarios"));
	}
	
	public diagrama_bd.TweetCriteria createTweetsCriteria() {
		return new diagrama_bd.TweetCriteria(createCriteria("ORM_Tweets"));
	}
	
	public diagrama_bd.TweetCriteria createMencionado_enCriteria() {
		return new diagrama_bd.TweetCriteria(createCriteria("ORM_Mencionado_en"));
	}
	
	public diagrama_bd.ComentarioCriteria createComentarios_publicadosCriteria() {
		return new diagrama_bd.ComentarioCriteria(createCriteria("ORM_Comentarios_publicados"));
	}
	
	public diagrama_bd.TweetCriteria createRetweet_hechosCriteria() {
		return new diagrama_bd.TweetCriteria(createCriteria("ORM_Retweet_hechos"));
	}
	
	public diagrama_bd.TweetCriteria createMe_gusta_tweetsCriteria() {
		return new diagrama_bd.TweetCriteria(createCriteria("ORM_Me_gusta_tweets"));
	}
	
	public diagrama_bd.Usuario_RegistradoCriteria createSeguidoresCriteria() {
		return new diagrama_bd.Usuario_RegistradoCriteria(createCriteria("ORM_Seguidores"));
	}
	
	public diagrama_bd.Usuario_RegistradoCriteria createMeTienenBloqueadoCriteria() {
		return new diagrama_bd.Usuario_RegistradoCriteria(createCriteria("ORM_MeTienenBloqueado"));
	}
	
	public diagrama_bd.Usuario_RegistradoCriteria createSeguidosCriteria() {
		return new diagrama_bd.Usuario_RegistradoCriteria(createCriteria("ORM_Seguidos"));
	}
	
	public diagrama_bd.Usuario_RegistradoCriteria createBloqueadosCriteria() {
		return new diagrama_bd.Usuario_RegistradoCriteria(createCriteria("ORM_Bloqueados"));
	}
	
	public Usuario_Registrado uniqueUsuario_Registrado() {
		return (Usuario_Registrado) super.uniqueResult();
	}
	
	public Usuario_Registrado[] listUsuario_Registrado() {
		java.util.List list = super.list();
		return (Usuario_Registrado[]) list.toArray(new Usuario_Registrado[list.size()]);
	}
}

