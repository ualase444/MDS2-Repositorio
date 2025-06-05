/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class ListMDS12425PFMurilloSuanesData {
	private static final int ROW_COUNT = 100;
	
	public void listTestData() throws PersistentException {
		System.out.println("Listing Documento...");
		diagrama_bd.Documento[] diagrama_BDDocumentos = diagrama_bd.DocumentoDAO.listDocumentoByQuery(null, null);
		int length = Math.min(diagrama_BDDocumentos.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDDocumentos[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing PropiedadesBaneo...");
		diagrama_bd.PropiedadesBaneo[] diagrama_BDPropiedadesBaneos = diagrama_bd.PropiedadesBaneoDAO.listPropiedadesBaneoByQuery(null, null);
		length = Math.min(diagrama_BDPropiedadesBaneos.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDPropiedadesBaneos[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Usuario_Autentificado...");
		diagrama_bd.Usuario_Autentificado[] diagrama_BDUsuario_Autentificados = diagrama_bd.Usuario_AutentificadoDAO.listUsuario_AutentificadoByQuery(null, null);
		length = Math.min(diagrama_BDUsuario_Autentificados.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDUsuario_Autentificados[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Administrador...");
		diagrama_bd.Administrador[] diagrama_BDAdministradors = diagrama_bd.AdministradorDAO.listAdministradorByQuery(null, null);
		length = Math.min(diagrama_BDAdministradors.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDAdministradors[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Usuario_Registrado...");
		diagrama_bd.Usuario_Registrado[] diagrama_BDUsuario_Registrados = diagrama_bd.Usuario_RegistradoDAO.listUsuario_RegistradoByQuery(null, null);
		length = Math.min(diagrama_BDUsuario_Registrados.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDUsuario_Registrados[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Hashtag...");
		diagrama_bd.Hashtag[] diagrama_BDHashtags = diagrama_bd.HashtagDAO.listHashtagByQuery(null, null);
		length = Math.min(diagrama_BDHashtags.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDHashtags[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Tweet...");
		diagrama_bd.Tweet[] diagrama_BDTweets = diagrama_bd.TweetDAO.listTweetByQuery(null, null);
		length = Math.min(diagrama_BDTweets.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDTweets[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Retweet...");
		diagrama_bd.Retweet[] diagrama_BDRetweets = diagrama_bd.RetweetDAO.listRetweetByQuery(null, null);
		length = Math.min(diagrama_BDRetweets.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDRetweets[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing PropiedadesSeguidos...");
		diagrama_bd.PropiedadesSeguidos[] diagrama_BDPropiedadesSeguidoses = diagrama_bd.PropiedadesSeguidosDAO.listPropiedadesSeguidosByQuery(null, null);
		length = Math.min(diagrama_BDPropiedadesSeguidoses.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDPropiedadesSeguidoses[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Comentario...");
		diagrama_bd.Comentario[] diagrama_BDComentarios = diagrama_bd.ComentarioDAO.listComentarioByQuery(null, null);
		length = Math.min(diagrama_BDComentarios.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDComentarios[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing PropiedadesMencion...");
		diagrama_bd.PropiedadesMencion[] diagrama_BDPropiedadesMencions = diagrama_bd.PropiedadesMencionDAO.listPropiedadesMencionByQuery(null, null);
		length = Math.min(diagrama_BDPropiedadesMencions.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(diagrama_BDPropiedadesMencions[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
	}
	
	public void listByCriteria() throws PersistentException {
		System.out.println("Listing Documento by Criteria...");
		diagrama_bd.DocumentoCriteria ldiagrama_BDDocumentoCriteria = new diagrama_bd.DocumentoCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDDocumentoCriteria.id_documento.eq();
		ldiagrama_BDDocumentoCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Documento[] diagrama_BDDocumentos = ldiagrama_BDDocumentoCriteria.listDocumento();
		int length =diagrama_BDDocumentos== null ? 0 : Math.min(diagrama_BDDocumentos.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDDocumentos[i]);
		}
		System.out.println(length + " Documento record(s) retrieved."); 
		
		System.out.println("Listing PropiedadesBaneo by Criteria...");
		diagrama_bd.PropiedadesBaneoCriteria ldiagrama_BDPropiedadesBaneoCriteria = new diagrama_bd.PropiedadesBaneoCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDPropiedadesBaneoCriteria.ID.eq();
		ldiagrama_BDPropiedadesBaneoCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.PropiedadesBaneo[] diagrama_BDPropiedadesBaneos = ldiagrama_BDPropiedadesBaneoCriteria.listPropiedadesBaneo();
		length =diagrama_BDPropiedadesBaneos== null ? 0 : Math.min(diagrama_BDPropiedadesBaneos.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDPropiedadesBaneos[i]);
		}
		System.out.println(length + " PropiedadesBaneo record(s) retrieved."); 
		
		System.out.println("Listing Usuario_Autentificado by Criteria...");
		diagrama_bd.Usuario_AutentificadoCriteria ldiagrama_BDUsuario_AutentificadoCriteria = new diagrama_bd.Usuario_AutentificadoCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDUsuario_AutentificadoCriteria.id_usuario.eq();
		ldiagrama_BDUsuario_AutentificadoCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Usuario_Autentificado[] diagrama_BDUsuario_Autentificados = ldiagrama_BDUsuario_AutentificadoCriteria.listUsuario_Autentificado();
		length =diagrama_BDUsuario_Autentificados== null ? 0 : Math.min(diagrama_BDUsuario_Autentificados.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDUsuario_Autentificados[i]);
		}
		System.out.println(length + " Usuario_Autentificado record(s) retrieved."); 
		
		System.out.println("Listing Administrador by Criteria...");
		diagrama_bd.AdministradorCriteria ldiagrama_BDAdministradorCriteria = new diagrama_bd.AdministradorCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDAdministradorCriteria.id_usuario.eq();
		ldiagrama_BDAdministradorCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Administrador[] diagrama_BDAdministradors = ldiagrama_BDAdministradorCriteria.listAdministrador();
		length =diagrama_BDAdministradors== null ? 0 : Math.min(diagrama_BDAdministradors.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDAdministradors[i]);
		}
		System.out.println(length + " Administrador record(s) retrieved."); 
		
		System.out.println("Listing Usuario_Registrado by Criteria...");
		diagrama_bd.Usuario_RegistradoCriteria ldiagrama_BDUsuario_RegistradoCriteria = new diagrama_bd.Usuario_RegistradoCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDUsuario_RegistradoCriteria.id_usuario.eq();
		ldiagrama_BDUsuario_RegistradoCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Usuario_Registrado[] diagrama_BDUsuario_Registrados = ldiagrama_BDUsuario_RegistradoCriteria.listUsuario_Registrado();
		length =diagrama_BDUsuario_Registrados== null ? 0 : Math.min(diagrama_BDUsuario_Registrados.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDUsuario_Registrados[i]);
		}
		System.out.println(length + " Usuario_Registrado record(s) retrieved."); 
		
		System.out.println("Listing Hashtag by Criteria...");
		diagrama_bd.HashtagCriteria ldiagrama_BDHashtagCriteria = new diagrama_bd.HashtagCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDHashtagCriteria.id_hashtag.eq();
		ldiagrama_BDHashtagCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Hashtag[] diagrama_BDHashtags = ldiagrama_BDHashtagCriteria.listHashtag();
		length =diagrama_BDHashtags== null ? 0 : Math.min(diagrama_BDHashtags.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDHashtags[i]);
		}
		System.out.println(length + " Hashtag record(s) retrieved."); 
		
		System.out.println("Listing Tweet by Criteria...");
		diagrama_bd.TweetCriteria ldiagrama_BDTweetCriteria = new diagrama_bd.TweetCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDTweetCriteria.id_tweet.eq();
		ldiagrama_BDTweetCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Tweet[] diagrama_BDTweets = ldiagrama_BDTweetCriteria.listTweet();
		length =diagrama_BDTweets== null ? 0 : Math.min(diagrama_BDTweets.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDTweets[i]);
		}
		System.out.println(length + " Tweet record(s) retrieved."); 
		
		System.out.println("Listing Retweet by Criteria...");
		diagrama_bd.RetweetCriteria ldiagrama_BDRetweetCriteria = new diagrama_bd.RetweetCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDRetweetCriteria.ID.eq();
		ldiagrama_BDRetweetCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Retweet[] diagrama_BDRetweets = ldiagrama_BDRetweetCriteria.listRetweet();
		length =diagrama_BDRetweets== null ? 0 : Math.min(diagrama_BDRetweets.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDRetweets[i]);
		}
		System.out.println(length + " Retweet record(s) retrieved."); 
		
		System.out.println("Listing PropiedadesSeguidos by Criteria...");
		diagrama_bd.PropiedadesSeguidosCriteria ldiagrama_BDPropiedadesSeguidosCriteria = new diagrama_bd.PropiedadesSeguidosCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDPropiedadesSeguidosCriteria.ID.eq();
		ldiagrama_BDPropiedadesSeguidosCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.PropiedadesSeguidos[] diagrama_BDPropiedadesSeguidoses = ldiagrama_BDPropiedadesSeguidosCriteria.listPropiedadesSeguidos();
		length =diagrama_BDPropiedadesSeguidoses== null ? 0 : Math.min(diagrama_BDPropiedadesSeguidoses.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDPropiedadesSeguidoses[i]);
		}
		System.out.println(length + " PropiedadesSeguidos record(s) retrieved."); 
		
		System.out.println("Listing Comentario by Criteria...");
		diagrama_bd.ComentarioCriteria ldiagrama_BDComentarioCriteria = new diagrama_bd.ComentarioCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDComentarioCriteria.id_comentario.eq();
		ldiagrama_BDComentarioCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.Comentario[] diagrama_BDComentarios = ldiagrama_BDComentarioCriteria.listComentario();
		length =diagrama_BDComentarios== null ? 0 : Math.min(diagrama_BDComentarios.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDComentarios[i]);
		}
		System.out.println(length + " Comentario record(s) retrieved."); 
		
		System.out.println("Listing PropiedadesMencion by Criteria...");
		diagrama_bd.PropiedadesMencionCriteria ldiagrama_BDPropiedadesMencionCriteria = new diagrama_bd.PropiedadesMencionCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//ldiagrama_BDPropiedadesMencionCriteria.ID.eq();
		ldiagrama_BDPropiedadesMencionCriteria.setMaxResults(ROW_COUNT);
		diagrama_bd.PropiedadesMencion[] diagrama_BDPropiedadesMencions = ldiagrama_BDPropiedadesMencionCriteria.listPropiedadesMencion();
		length =diagrama_BDPropiedadesMencions== null ? 0 : Math.min(diagrama_BDPropiedadesMencions.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(diagrama_BDPropiedadesMencions[i]);
		}
		System.out.println(length + " PropiedadesMencion record(s) retrieved."); 
		
	}
	
	public static void main(String[] args) {
		try {
			ListMDS12425PFMurilloSuanesData listMDS12425PFMurilloSuanesData = new ListMDS12425PFMurilloSuanesData();
			try {
				listMDS12425PFMurilloSuanesData.listTestData();
				//listMDS12425PFMurilloSuanesData.listByCriteria();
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
