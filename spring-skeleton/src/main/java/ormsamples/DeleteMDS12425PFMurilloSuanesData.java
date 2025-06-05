/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class DeleteMDS12425PFMurilloSuanesData {
	public void deleteTestData() throws PersistentException {
		PersistentTransaction t = diagrama_bd.MDS12425PFMurilloSuanesPersistentManager.instance().getSession().beginTransaction();
		try {
			diagrama_bd.Documento ldiagrama_BDDocumento = diagrama_bd.DocumentoDAO.loadDocumentoByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.DocumentoDAO.delete(ldiagrama_BDDocumento);
			diagrama_bd.PropiedadesBaneo ldiagrama_BDPropiedadesBaneo = diagrama_bd.PropiedadesBaneoDAO.loadPropiedadesBaneoByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.PropiedadesBaneoDAO.delete(ldiagrama_BDPropiedadesBaneo);
			diagrama_bd.Usuario_Autentificado ldiagrama_BDUsuario_Autentificado = diagrama_bd.Usuario_AutentificadoDAO.loadUsuario_AutentificadoByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.Usuario_AutentificadoDAO.delete(ldiagrama_BDUsuario_Autentificado);
			diagrama_bd.Administrador ldiagrama_BDAdministrador = diagrama_bd.AdministradorDAO.loadAdministradorByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.AdministradorDAO.delete(ldiagrama_BDAdministrador);
			diagrama_bd.Usuario_Registrado ldiagrama_BDUsuario_Registrado = diagrama_bd.Usuario_RegistradoDAO.loadUsuario_RegistradoByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.Usuario_RegistradoDAO.delete(ldiagrama_BDUsuario_Registrado);
			diagrama_bd.Hashtag ldiagrama_BDHashtag = diagrama_bd.HashtagDAO.loadHashtagByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.HashtagDAO.delete(ldiagrama_BDHashtag);
			diagrama_bd.Tweet ldiagrama_BDTweet = diagrama_bd.TweetDAO.loadTweetByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.TweetDAO.delete(ldiagrama_BDTweet);
			diagrama_bd.Retweet ldiagrama_BDRetweet = diagrama_bd.RetweetDAO.loadRetweetByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.RetweetDAO.delete(ldiagrama_BDRetweet);
			diagrama_bd.PropiedadesSeguidos ldiagrama_BDPropiedadesSeguidos = diagrama_bd.PropiedadesSeguidosDAO.loadPropiedadesSeguidosByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.PropiedadesSeguidosDAO.delete(ldiagrama_BDPropiedadesSeguidos);
			diagrama_bd.Comentario ldiagrama_BDComentario = diagrama_bd.ComentarioDAO.loadComentarioByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.ComentarioDAO.delete(ldiagrama_BDComentario);
			diagrama_bd.PropiedadesMencion ldiagrama_BDPropiedadesMencion = diagrama_bd.PropiedadesMencionDAO.loadPropiedadesMencionByQuery(null, null);
			// Delete the persistent object
			diagrama_bd.PropiedadesMencionDAO.delete(ldiagrama_BDPropiedadesMencion);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public static void main(String[] args) {
		try {
			DeleteMDS12425PFMurilloSuanesData deleteMDS12425PFMurilloSuanesData = new DeleteMDS12425PFMurilloSuanesData();
			try {
				deleteMDS12425PFMurilloSuanesData.deleteTestData();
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
