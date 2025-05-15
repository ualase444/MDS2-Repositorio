/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class CreateMDS12425PFMurilloSuanesData {
	public void createTestData() throws PersistentException {
		PersistentTransaction t = diagrama_BD.MDS12425PFMurilloSuanesPersistentManager.instance().getSession().beginTransaction();
		try {
			diagrama_BD.Documento ldiagrama_BDDocumento = diagrama_BD.DocumentoDAO.createDocumento();
			// Initialize the properties of the persistent object here
			diagrama_BD.DocumentoDAO.save(ldiagrama_BDDocumento);
			diagrama_BD.PropiedadesBaneo ldiagrama_BDPropiedadesBaneo = diagrama_BD.PropiedadesBaneoDAO.createPropiedadesBaneo();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : administrador, usuario_Registrado, duracion
			diagrama_BD.PropiedadesBaneoDAO.save(ldiagrama_BDPropiedadesBaneo);
			diagrama_BD.Usuario_Autentificado ldiagrama_BDUsuario_Autentificado = diagrama_BD.Usuario_AutentificadoDAO.createUsuario_Autentificado();
			// Initialize the properties of the persistent object here
			diagrama_BD.Usuario_AutentificadoDAO.save(ldiagrama_BDUsuario_Autentificado);
			diagrama_BD.Administrador ldiagrama_BDAdministrador = diagrama_BD.AdministradorDAO.createAdministrador();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : propiedadesBaneos
			diagrama_BD.AdministradorDAO.save(ldiagrama_BDAdministrador);
			diagrama_BD.Usuario_Registrado ldiagrama_BDUsuario_Registrado = diagrama_BD.Usuario_RegistradoDAO.createUsuario_Registrado();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : bloqueados, seguidosPropiedadesseguidoss, meTienenBloqueado, propiedadesBaneo, seguidoresPropiedadesseguidoss, me_gusta_tweets, retweets, propiedadesMencions, comentarios_publicados, tweets, me_gusta_Comentarios
			diagrama_BD.Usuario_RegistradoDAO.save(ldiagrama_BDUsuario_Registrado);
			diagrama_BD.Hashtag ldiagrama_BDHashtag = diagrama_BD.HashtagDAO.createHashtag();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : pertenece
			diagrama_BD.HashtagDAO.save(ldiagrama_BDHashtag);
			diagrama_BD.Tweet ldiagrama_BDTweet = diagrama_BD.TweetDAO.createTweet();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : recibe_me_gusta, retweets, propiedadesMencions, tiene, tiene_hashtag, publicado_por
			diagrama_BD.TweetDAO.save(ldiagrama_BDTweet);
			diagrama_BD.Retweet ldiagrama_BDRetweet = diagrama_BD.RetweetDAO.createRetweet();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : tweet, usuario_Registrado
			diagrama_BD.RetweetDAO.save(ldiagrama_BDRetweet);
			diagrama_BD.PropiedadesSeguidos ldiagrama_BDPropiedadesSeguidos = diagrama_BD.PropiedadesSeguidosDAO.createPropiedadesSeguidos();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : seguidoresUsuario_registrado, seguidosUsuario_registrado
			diagrama_BD.PropiedadesSeguidosDAO.save(ldiagrama_BDPropiedadesSeguidos);
			diagrama_BD.Comentario ldiagrama_BDComentario = diagrama_BD.ComentarioDAO.createComentario();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : recibe_me_gusta, pertenece, publicado_por
			diagrama_BD.ComentarioDAO.save(ldiagrama_BDComentario);
			diagrama_BD.PropiedadesMencion ldiagrama_BDPropiedadesMencion = diagrama_BD.PropiedadesMencionDAO.createPropiedadesMencion();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : tweet, usuario_Registrado
			diagrama_BD.PropiedadesMencionDAO.save(ldiagrama_BDPropiedadesMencion);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public static void main(String[] args) {
		try {
			CreateMDS12425PFMurilloSuanesData createMDS12425PFMurilloSuanesData = new CreateMDS12425PFMurilloSuanesData();
			try {
				createMDS12425PFMurilloSuanesData.createTestData();
			}
			finally {
				diagrama_BD.MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
