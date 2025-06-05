/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class RetrieveAndUpdateMDS12425PFMurilloSuanesData {
	public void retrieveAndUpdateTestData() throws PersistentException {
		PersistentTransaction t = diagrama_bd.MDS12425PFMurilloSuanesPersistentManager.instance().getSession().beginTransaction();
		try {
			diagrama_bd.Documento ldiagrama_BDDocumento = diagrama_bd.DocumentoDAO.loadDocumentoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.DocumentoDAO.save(ldiagrama_BDDocumento);
			diagrama_bd.PropiedadesBaneo ldiagrama_BDPropiedadesBaneo = diagrama_bd.PropiedadesBaneoDAO.loadPropiedadesBaneoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.PropiedadesBaneoDAO.save(ldiagrama_BDPropiedadesBaneo);
			diagrama_bd.Usuario_Autentificado ldiagrama_BDUsuario_Autentificado = diagrama_bd.Usuario_AutentificadoDAO.loadUsuario_AutentificadoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.Usuario_AutentificadoDAO.save(ldiagrama_BDUsuario_Autentificado);
			diagrama_bd.Administrador ldiagrama_BDAdministrador = diagrama_bd.AdministradorDAO.loadAdministradorByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.AdministradorDAO.save(ldiagrama_BDAdministrador);
			diagrama_bd.Usuario_Registrado ldiagrama_BDUsuario_Registrado = diagrama_bd.Usuario_RegistradoDAO.loadUsuario_RegistradoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.Usuario_RegistradoDAO.save(ldiagrama_BDUsuario_Registrado);
			diagrama_bd.Hashtag ldiagrama_BDHashtag = diagrama_bd.HashtagDAO.loadHashtagByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.HashtagDAO.save(ldiagrama_BDHashtag);
			diagrama_bd.Tweet ldiagrama_BDTweet = diagrama_bd.TweetDAO.loadTweetByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.TweetDAO.save(ldiagrama_BDTweet);
			diagrama_bd.Retweet ldiagrama_BDRetweet = diagrama_bd.RetweetDAO.loadRetweetByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.RetweetDAO.save(ldiagrama_BDRetweet);
			diagrama_bd.PropiedadesSeguidos ldiagrama_BDPropiedadesSeguidos = diagrama_bd.PropiedadesSeguidosDAO.loadPropiedadesSeguidosByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.PropiedadesSeguidosDAO.save(ldiagrama_BDPropiedadesSeguidos);
			diagrama_bd.Comentario ldiagrama_BDComentario = diagrama_bd.ComentarioDAO.loadComentarioByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.ComentarioDAO.save(ldiagrama_BDComentario);
			diagrama_bd.PropiedadesMencion ldiagrama_BDPropiedadesMencion = diagrama_bd.PropiedadesMencionDAO.loadPropiedadesMencionByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_bd.PropiedadesMencionDAO.save(ldiagrama_BDPropiedadesMencion);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public void retrieveByCriteria() throws PersistentException {
		System.out.println("Retrieving Documento by DocumentoCriteria");
		diagrama_bd.DocumentoCriteria ldiagrama_BDDocumentoCriteria = new diagrama_bd.DocumentoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDDocumentoCriteria.id_documento.eq();
		System.out.println(ldiagrama_BDDocumentoCriteria.uniqueDocumento());
		
		System.out.println("Retrieving PropiedadesBaneo by PropiedadesBaneoCriteria");
		diagrama_bd.PropiedadesBaneoCriteria ldiagrama_BDPropiedadesBaneoCriteria = new diagrama_bd.PropiedadesBaneoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDPropiedadesBaneoCriteria.ID.eq();
		System.out.println(ldiagrama_BDPropiedadesBaneoCriteria.uniquePropiedadesBaneo());
		
		System.out.println("Retrieving Usuario_Autentificado by Usuario_AutentificadoCriteria");
		diagrama_bd.Usuario_AutentificadoCriteria ldiagrama_BDUsuario_AutentificadoCriteria = new diagrama_bd.Usuario_AutentificadoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDUsuario_AutentificadoCriteria.id_usuario.eq();
		System.out.println(ldiagrama_BDUsuario_AutentificadoCriteria.uniqueUsuario_Autentificado());
		
		System.out.println("Retrieving Administrador by AdministradorCriteria");
		diagrama_bd.AdministradorCriteria ldiagrama_BDAdministradorCriteria = new diagrama_bd.AdministradorCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDAdministradorCriteria.id_usuario.eq();
		System.out.println(ldiagrama_BDAdministradorCriteria.uniqueAdministrador());
		
		System.out.println("Retrieving Usuario_Registrado by Usuario_RegistradoCriteria");
		diagrama_bd.Usuario_RegistradoCriteria ldiagrama_BDUsuario_RegistradoCriteria = new diagrama_bd.Usuario_RegistradoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDUsuario_RegistradoCriteria.id_usuario.eq();
		System.out.println(ldiagrama_BDUsuario_RegistradoCriteria.uniqueUsuario_Registrado());
		
		System.out.println("Retrieving Hashtag by HashtagCriteria");
		diagrama_bd.HashtagCriteria ldiagrama_BDHashtagCriteria = new diagrama_bd.HashtagCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDHashtagCriteria.id_hashtag.eq();
		System.out.println(ldiagrama_BDHashtagCriteria.uniqueHashtag());
		
		System.out.println("Retrieving Tweet by TweetCriteria");
		diagrama_bd.TweetCriteria ldiagrama_BDTweetCriteria = new diagrama_bd.TweetCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDTweetCriteria.id_tweet.eq();
		System.out.println(ldiagrama_BDTweetCriteria.uniqueTweet());
		
		System.out.println("Retrieving Retweet by RetweetCriteria");
		diagrama_bd.RetweetCriteria ldiagrama_BDRetweetCriteria = new diagrama_bd.RetweetCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDRetweetCriteria.ID.eq();
		System.out.println(ldiagrama_BDRetweetCriteria.uniqueRetweet());
		
		System.out.println("Retrieving PropiedadesSeguidos by PropiedadesSeguidosCriteria");
		diagrama_bd.PropiedadesSeguidosCriteria ldiagrama_BDPropiedadesSeguidosCriteria = new diagrama_bd.PropiedadesSeguidosCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDPropiedadesSeguidosCriteria.ID.eq();
		System.out.println(ldiagrama_BDPropiedadesSeguidosCriteria.uniquePropiedadesSeguidos());
		
		System.out.println("Retrieving Comentario by ComentarioCriteria");
		diagrama_bd.ComentarioCriteria ldiagrama_BDComentarioCriteria = new diagrama_bd.ComentarioCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDComentarioCriteria.id_comentario.eq();
		System.out.println(ldiagrama_BDComentarioCriteria.uniqueComentario());
		
		System.out.println("Retrieving PropiedadesMencion by PropiedadesMencionCriteria");
		diagrama_bd.PropiedadesMencionCriteria ldiagrama_BDPropiedadesMencionCriteria = new diagrama_bd.PropiedadesMencionCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDPropiedadesMencionCriteria.ID.eq();
		System.out.println(ldiagrama_BDPropiedadesMencionCriteria.uniquePropiedadesMencion());
		
	}
	
	
	public static void main(String[] args) {
		try {
			RetrieveAndUpdateMDS12425PFMurilloSuanesData retrieveAndUpdateMDS12425PFMurilloSuanesData = new RetrieveAndUpdateMDS12425PFMurilloSuanesData();
			try {
				retrieveAndUpdateMDS12425PFMurilloSuanesData.retrieveAndUpdateTestData();
				//retrieveAndUpdateMDS12425PFMurilloSuanesData.retrieveByCriteria();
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
