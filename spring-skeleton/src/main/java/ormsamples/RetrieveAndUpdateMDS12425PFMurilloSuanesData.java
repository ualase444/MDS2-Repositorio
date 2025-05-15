/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class RetrieveAndUpdateMDS12425PFMurilloSuanesData {
	public void retrieveAndUpdateTestData() throws PersistentException {
		PersistentTransaction t = diagrama_BD.MDS12425PFMurilloSuanesPersistentManager.instance().getSession().beginTransaction();
		try {
			diagrama_BD.Documento ldiagrama_BDDocumento = diagrama_BD.DocumentoDAO.loadDocumentoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.DocumentoDAO.save(ldiagrama_BDDocumento);
			diagrama_BD.PropiedadesBaneo ldiagrama_BDPropiedadesBaneo = diagrama_BD.PropiedadesBaneoDAO.loadPropiedadesBaneoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.PropiedadesBaneoDAO.save(ldiagrama_BDPropiedadesBaneo);
			diagrama_BD.Usuario_Autentificado ldiagrama_BDUsuario_Autentificado = diagrama_BD.Usuario_AutentificadoDAO.loadUsuario_AutentificadoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.Usuario_AutentificadoDAO.save(ldiagrama_BDUsuario_Autentificado);
			diagrama_BD.Administrador ldiagrama_BDAdministrador = diagrama_BD.AdministradorDAO.loadAdministradorByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.AdministradorDAO.save(ldiagrama_BDAdministrador);
			diagrama_BD.Usuario_Registrado ldiagrama_BDUsuario_Registrado = diagrama_BD.Usuario_RegistradoDAO.loadUsuario_RegistradoByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.Usuario_RegistradoDAO.save(ldiagrama_BDUsuario_Registrado);
			diagrama_BD.Hashtag ldiagrama_BDHashtag = diagrama_BD.HashtagDAO.loadHashtagByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.HashtagDAO.save(ldiagrama_BDHashtag);
			diagrama_BD.Tweet ldiagrama_BDTweet = diagrama_BD.TweetDAO.loadTweetByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.TweetDAO.save(ldiagrama_BDTweet);
			diagrama_BD.Retweet ldiagrama_BDRetweet = diagrama_BD.RetweetDAO.loadRetweetByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.RetweetDAO.save(ldiagrama_BDRetweet);
			diagrama_BD.PropiedadesSeguidos ldiagrama_BDPropiedadesSeguidos = diagrama_BD.PropiedadesSeguidosDAO.loadPropiedadesSeguidosByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.PropiedadesSeguidosDAO.save(ldiagrama_BDPropiedadesSeguidos);
			diagrama_BD.Comentario ldiagrama_BDComentario = diagrama_BD.ComentarioDAO.loadComentarioByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.ComentarioDAO.save(ldiagrama_BDComentario);
			diagrama_BD.PropiedadesMencion ldiagrama_BDPropiedadesMencion = diagrama_BD.PropiedadesMencionDAO.loadPropiedadesMencionByQuery(null, null);
			// Update the properties of the persistent object
			diagrama_BD.PropiedadesMencionDAO.save(ldiagrama_BDPropiedadesMencion);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public void retrieveByCriteria() throws PersistentException {
		System.out.println("Retrieving Documento by DocumentoCriteria");
		diagrama_BD.DocumentoCriteria ldiagrama_BDDocumentoCriteria = new diagrama_BD.DocumentoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDDocumentoCriteria.id_documento.eq();
		System.out.println(ldiagrama_BDDocumentoCriteria.uniqueDocumento());
		
		System.out.println("Retrieving PropiedadesBaneo by PropiedadesBaneoCriteria");
		diagrama_BD.PropiedadesBaneoCriteria ldiagrama_BDPropiedadesBaneoCriteria = new diagrama_BD.PropiedadesBaneoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDPropiedadesBaneoCriteria.ID.eq();
		System.out.println(ldiagrama_BDPropiedadesBaneoCriteria.uniquePropiedadesBaneo());
		
		System.out.println("Retrieving Usuario_Autentificado by Usuario_AutentificadoCriteria");
		diagrama_BD.Usuario_AutentificadoCriteria ldiagrama_BDUsuario_AutentificadoCriteria = new diagrama_BD.Usuario_AutentificadoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDUsuario_AutentificadoCriteria.id_usuario.eq();
		System.out.println(ldiagrama_BDUsuario_AutentificadoCriteria.uniqueUsuario_Autentificado());
		
		System.out.println("Retrieving Administrador by AdministradorCriteria");
		diagrama_BD.AdministradorCriteria ldiagrama_BDAdministradorCriteria = new diagrama_BD.AdministradorCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDAdministradorCriteria.id_usuario.eq();
		System.out.println(ldiagrama_BDAdministradorCriteria.uniqueAdministrador());
		
		System.out.println("Retrieving Usuario_Registrado by Usuario_RegistradoCriteria");
		diagrama_BD.Usuario_RegistradoCriteria ldiagrama_BDUsuario_RegistradoCriteria = new diagrama_BD.Usuario_RegistradoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDUsuario_RegistradoCriteria.id_usuario.eq();
		System.out.println(ldiagrama_BDUsuario_RegistradoCriteria.uniqueUsuario_Registrado());
		
		System.out.println("Retrieving Hashtag by HashtagCriteria");
		diagrama_BD.HashtagCriteria ldiagrama_BDHashtagCriteria = new diagrama_BD.HashtagCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDHashtagCriteria.id_hashtag.eq();
		System.out.println(ldiagrama_BDHashtagCriteria.uniqueHashtag());
		
		System.out.println("Retrieving Tweet by TweetCriteria");
		diagrama_BD.TweetCriteria ldiagrama_BDTweetCriteria = new diagrama_BD.TweetCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDTweetCriteria.id_tweet.eq();
		System.out.println(ldiagrama_BDTweetCriteria.uniqueTweet());
		
		System.out.println("Retrieving Retweet by RetweetCriteria");
		diagrama_BD.RetweetCriteria ldiagrama_BDRetweetCriteria = new diagrama_BD.RetweetCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDRetweetCriteria.ID.eq();
		System.out.println(ldiagrama_BDRetweetCriteria.uniqueRetweet());
		
		System.out.println("Retrieving PropiedadesSeguidos by PropiedadesSeguidosCriteria");
		diagrama_BD.PropiedadesSeguidosCriteria ldiagrama_BDPropiedadesSeguidosCriteria = new diagrama_BD.PropiedadesSeguidosCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDPropiedadesSeguidosCriteria.ID.eq();
		System.out.println(ldiagrama_BDPropiedadesSeguidosCriteria.uniquePropiedadesSeguidos());
		
		System.out.println("Retrieving Comentario by ComentarioCriteria");
		diagrama_BD.ComentarioCriteria ldiagrama_BDComentarioCriteria = new diagrama_BD.ComentarioCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//ldiagrama_BDComentarioCriteria.id_comentario.eq();
		System.out.println(ldiagrama_BDComentarioCriteria.uniqueComentario());
		
		System.out.println("Retrieving PropiedadesMencion by PropiedadesMencionCriteria");
		diagrama_BD.PropiedadesMencionCriteria ldiagrama_BDPropiedadesMencionCriteria = new diagrama_BD.PropiedadesMencionCriteria();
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
				diagrama_BD.MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
