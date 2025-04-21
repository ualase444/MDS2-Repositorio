/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class CreateMDS12425PFMurilloSuanesData {
	public void createTestData() throws PersistentException {
		PersistentTransaction t = diagrama_bd.MDS12425PFMurilloSuanesPersistentManager.instance().getSession().beginTransaction();
		try {
			diagrama_bd.Documento ldiagrama_BDDocumento = diagrama_bd.DocumentoDAO.createDocumento();
			// Initialize the properties of the persistent object here
			diagrama_bd.DocumentoDAO.save(ldiagrama_BDDocumento);
			diagrama_bd.PropiedadesBaneo ldiagrama_BDPropiedadesBaneo = diagrama_bd.PropiedadesBaneoDAO.createPropiedadesBaneo();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : duracion
			diagrama_bd.PropiedadesBaneoDAO.save(ldiagrama_BDPropiedadesBaneo);
			diagrama_bd.Usuario_Autentificado ldiagrama_BDUsuario_Autentificado = diagrama_bd.Usuario_AutentificadoDAO.createUsuario_Autentificado();
			// Initialize the properties of the persistent object here
			diagrama_bd.Usuario_AutentificadoDAO.save(ldiagrama_BDUsuario_Autentificado);
			diagrama_bd.Administrador ldiagrama_BDAdministrador = diagrama_bd.AdministradorDAO.createAdministrador();
			// Initialize the properties of the persistent object here
			diagrama_bd.AdministradorDAO.save(ldiagrama_BDAdministrador);
			diagrama_bd.Usuario_Registrado ldiagrama_BDUsuario_Registrado = diagrama_bd.Usuario_RegistradoDAO.createUsuario_Registrado();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : bloqueados, seguidos, meTienenBloqueado, seguidores, me_gusta_tweets, retweet_hechos, comentarios_publicados, mencionado_en, tweets, me_gusta_Comentarios
			diagrama_bd.Usuario_RegistradoDAO.save(ldiagrama_BDUsuario_Registrado);
			diagrama_bd.Hashtag ldiagrama_BDHashtag = diagrama_bd.HashtagDAO.createHashtag();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : pertenece
			diagrama_bd.HashtagDAO.save(ldiagrama_BDHashtag);
			diagrama_bd.Comentario ldiagrama_BDComentario = diagrama_bd.ComentarioDAO.createComentario();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : publicado_por, pertenece, recibe_me_gusta
			diagrama_bd.ComentarioDAO.save(ldiagrama_BDComentario);
			diagrama_bd.Tweet ldiagrama_BDTweet = diagrama_bd.TweetDAO.createTweet();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : recibe_me_gusta, retweet_hecho_por, menciones, tiene, tiene_hashtag, publicado_por
			diagrama_bd.TweetDAO.save(ldiagrama_BDTweet);
			diagrama_bd.Retweet ldiagrama_BDRetweet = diagrama_bd.RetweetDAO.createRetweet();
			// Initialize the properties of the persistent object here
			diagrama_bd.RetweetDAO.save(ldiagrama_BDRetweet);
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
				diagrama_bd.MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
