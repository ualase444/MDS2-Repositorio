/**
 * Licensee: Ángel(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class DeleteMDS12425PFMurilloSuanesData {
	public void deleteTestData() throws PersistentException {
		PersistentTransaction t = diagrama_BD.MDS12425PFMurilloSuanesPersistentManager.instance().getSession().beginTransaction();
		try {
			diagrama_BD.Documento ldiagrama_BDDocumento = diagrama_BD.DocumentoDAO.loadDocumentoByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.DocumentoDAO.delete(ldiagrama_BDDocumento);
			diagrama_BD.PropiedadesBaneo ldiagrama_BDPropiedadesBaneo = diagrama_BD.PropiedadesBaneoDAO.loadPropiedadesBaneoByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.PropiedadesBaneoDAO.delete(ldiagrama_BDPropiedadesBaneo);
			diagrama_BD.Usuario_Autentificado ldiagrama_BDUsuario_Autentificado = diagrama_BD.Usuario_AutentificadoDAO.loadUsuario_AutentificadoByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.Usuario_AutentificadoDAO.delete(ldiagrama_BDUsuario_Autentificado);
			diagrama_BD.Administrador ldiagrama_BDAdministrador = diagrama_BD.AdministradorDAO.loadAdministradorByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.AdministradorDAO.delete(ldiagrama_BDAdministrador);
			diagrama_BD.Usuario_Registrado ldiagrama_BDUsuario_Registrado = diagrama_BD.Usuario_RegistradoDAO.loadUsuario_RegistradoByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.Usuario_RegistradoDAO.delete(ldiagrama_BDUsuario_Registrado);
			diagrama_BD.Hashtag ldiagrama_BDHashtag = diagrama_BD.HashtagDAO.loadHashtagByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.HashtagDAO.delete(ldiagrama_BDHashtag);
			diagrama_BD.Tweet ldiagrama_BDTweet = diagrama_BD.TweetDAO.loadTweetByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.TweetDAO.delete(ldiagrama_BDTweet);
			diagrama_BD.Retweet ldiagrama_BDRetweet = diagrama_BD.RetweetDAO.loadRetweetByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.RetweetDAO.delete(ldiagrama_BDRetweet);
			diagrama_BD.PropiedadesSeguidos ldiagrama_BDPropiedadesSeguidos = diagrama_BD.PropiedadesSeguidosDAO.loadPropiedadesSeguidosByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.PropiedadesSeguidosDAO.delete(ldiagrama_BDPropiedadesSeguidos);
			diagrama_BD.Comentario ldiagrama_BDComentario = diagrama_BD.ComentarioDAO.loadComentarioByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.ComentarioDAO.delete(ldiagrama_BDComentario);
			diagrama_BD.PropiedadesMencion ldiagrama_BDPropiedadesMencion = diagrama_BD.PropiedadesMencionDAO.loadPropiedadesMencionByQuery(null, null);
			// Delete the persistent object
			diagrama_BD.PropiedadesMencionDAO.delete(ldiagrama_BDPropiedadesMencion);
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
				diagrama_BD.MDS12425PFMurilloSuanesPersistentManager.instance().disposePersistentManager();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
