package interfaz;

import java.util.Arrays;
import java.util.Comparator;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Lista_de_tweets {
	public Acceder_a_Hashtag _accederaHashtag;
	public Ver_perfil_de_Usuario_NR_RE_Admin_comun _verperfildeUsuarioNRREAdmincomun;
	public Lista_de_tweets_Usuario_No_Registrado _listadetweetsUsuarioNoRegistrado;
	public Lista_de_tweets_Usuario_Registrado _listadetweetsUsuarioRegistrado;
	public Lista_de_tweets_Administrador _listadetweetsAdministrador;
	
	public Lista_de_tweets(Acceder_a_Hashtag accederaHashtag) {
		this._accederaHashtag = accederaHashtag;
	}
	
	public Lista_de_tweets(Ver_perfil_de_Usuario_NR_RE_Admin_comun verperfildeUsuarioNRREAdmincomun) {
		this._verperfildeUsuarioNRREAdmincomun = verperfildeUsuarioNRREAdmincomun;
	}
	
	public Lista_de_tweets_comun redirigir_Lista_Tweets(basededatos.Usuario_Registrado u, int aux, basededatos.Hashtag h) {
		if(Usuario.tipoUsuario == TipoUsuario.REGISTRADO) {
			return ListadetweetsUsuarioRegistrado(u, aux, h);
		} else if(Usuario.tipoUsuario == TipoUsuario.ADMIN) {
			return ListadetweetsAdministrador(u, aux);
		} else
			return ListadetweetsUsuarioNoRegistrado(u, aux, h);
	}
	
	public Lista_de_tweets_comun ListadetweetsUsuarioNoRegistrado(basededatos.Usuario_Registrado u, int aux, basededatos.Hashtag h) {
		this._listadetweetsUsuarioNoRegistrado = new Lista_de_tweets_Usuario_No_Registrado(this);
		if (aux == 0) {
			basededatos.Tweet[] tweetsAux = u.tweets.toArray();
			basededatos.Retweet[] rt = u.retweets.toArray();
			basededatos.Tweet[] arrayAux = new basededatos.Tweet[rt.length];
			for (int i = 0; i < rt.length; i++) {
				arrayAux[i] = rt[i].getTweet();
			}
			
			basededatos.Tweet[] tweets = new basededatos.Tweet[tweetsAux.length + arrayAux.length];
			System.arraycopy(tweetsAux, 0, tweets, 0, tweetsAux.length);
			System.arraycopy(arrayAux, 0, tweets, tweetsAux.length, arrayAux.length);
			Arrays.sort(tweets, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			
			for (int i = 0; i < tweets.length; i++) {
				if (i < tweets.length) {
					Lista_de_tweets_Usuario_No_Registrado_item item = new Lista_de_tweets_Usuario_No_Registrado_item(this._listadetweetsUsuarioNoRegistrado, tweets[i]);
					this._listadetweetsUsuarioNoRegistrado.getContenido().as(VerticalLayout.class).add(item);
				}
			}
		} else if (aux == 1){
			basededatos.Tweet[] mgTweets = u.me_gusta_tweets.toArray();
			Arrays.sort(mgTweets, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			for (int i = 0; i < mgTweets.length; i++) {
				Lista_de_tweets_Usuario_No_Registrado_item item = new Lista_de_tweets_Usuario_No_Registrado_item(this._listadetweetsUsuarioNoRegistrado, mgTweets[i]);
				this._listadetweetsUsuarioNoRegistrado.getContenido().as(VerticalLayout.class).add(item);
			}
		} else if (aux == 3) {
			basededatos.Tweet[] hgTweet = h.pertenece.toArray();
			Arrays.sort(hgTweet, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			for (int i = 0; i < hgTweet.length; i++) {
				Lista_de_tweets_Usuario_No_Registrado_item item = new Lista_de_tweets_Usuario_No_Registrado_item(this._listadetweetsUsuarioNoRegistrado, hgTweet[i]);
				this._listadetweetsUsuarioNoRegistrado.getContenido().as(VerticalLayout.class).add(item);
			}
		}
		return this._listadetweetsUsuarioNoRegistrado;
	}

	public Lista_de_tweets_comun ListadetweetsUsuarioRegistrado(basededatos.Usuario_Registrado u, int aux, basededatos.Hashtag h) {
		this._listadetweetsUsuarioRegistrado = new Lista_de_tweets_Usuario_Registrado(this);
		if (aux == 0) {
			basededatos.Tweet[] tweetsAux = u.tweets.toArray();
			basededatos.Retweet[] rt = u.retweets.toArray();
			basededatos.Tweet[] arrayAux = new basededatos.Tweet[rt.length];
			for (int i = 0; i < rt.length; i++) {
				arrayAux[i] = rt[i].getTweet();
			}
			
			basededatos.Tweet[] tweets = new basededatos.Tweet[tweetsAux.length + arrayAux.length];
			System.arraycopy(tweetsAux, 0, tweets, 0, tweetsAux.length);
			System.arraycopy(arrayAux, 0, tweets, tweetsAux.length, arrayAux.length);
			Arrays.sort(tweets, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			
			for (int i = 0; i < tweets.length; i++) {
				if (i < tweets.length) {
					Lista_de_tweets_Usuario_Registrado_item item = new Lista_de_tweets_Usuario_Registrado_item(this._listadetweetsUsuarioRegistrado, tweets[i]);
					this._listadetweetsUsuarioRegistrado.getContenido().as(VerticalLayout.class).add(item);
				}
			}
		} else if (aux == 1){
			basededatos.Tweet[] mgTweets = u.me_gusta_tweets.toArray();
			Arrays.sort(mgTweets, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			for (int i = 0; i < mgTweets.length; i++) {
				Lista_de_tweets_Usuario_Registrado_item item = new Lista_de_tweets_Usuario_Registrado_item(this._listadetweetsUsuarioRegistrado, mgTweets[i]);
				this._listadetweetsUsuarioRegistrado.getContenido().as(VerticalLayout.class).add(item);
			}
		} else if (aux == 3) {
			basededatos.Tweet[] hgTweet = h.pertenece.toArray();
			Arrays.sort(hgTweet, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			for (int i = 0; i < hgTweet.length; i++) {
				Lista_de_tweets_Usuario_Registrado_item item = new Lista_de_tweets_Usuario_Registrado_item(this._listadetweetsUsuarioRegistrado, hgTweet[i]);
				this._listadetweetsUsuarioRegistrado.getContenido().as(VerticalLayout.class).add(item);
			}
		}
		return this._listadetweetsUsuarioRegistrado;
	}

	public Lista_de_tweets_comun ListadetweetsAdministrador(basededatos.Usuario_Registrado u, int aux) {
		this._listadetweetsAdministrador = new Lista_de_tweets_Administrador(this);
		if (aux == 0) {
			basededatos.Tweet[] tweetsAux = u.tweets.toArray();
			basededatos.Retweet[] rt = u.retweets.toArray();
			basededatos.Tweet[] arrayAux = new basededatos.Tweet[rt.length];
			for (int i = 0; i < rt.length; i++) {
				arrayAux[i] = rt[i].getTweet();
			}
			
			basededatos.Tweet[] tweets = new basededatos.Tweet[tweetsAux.length + arrayAux.length];
			System.arraycopy(tweetsAux, 0, tweets, 0, tweetsAux.length);
			System.arraycopy(arrayAux, 0, tweets, tweetsAux.length, arrayAux.length);
			Arrays.sort(tweets, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			
			for (int i = 0; i < tweets.length; i++) {
				if (i < tweets.length) {
					Lista_de_tweets_Administrador_item item = new Lista_de_tweets_Administrador_item(this._listadetweetsAdministrador, tweets[i]);
					this._listadetweetsAdministrador.getContenido().as(VerticalLayout.class).add(item);
				}
			}
		} else if (aux == 1){
			basededatos.Tweet[] mgTweets = u.me_gusta_tweets.toArray();
			Arrays.sort(mgTweets, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
			for (int i = 0; i < mgTweets.length; i++) {
				Lista_de_tweets_Administrador_item item = new Lista_de_tweets_Administrador_item(this._listadetweetsAdministrador, mgTweets[i]);
				this._listadetweetsAdministrador.getContenido().as(VerticalLayout.class).add(item);
			}
		}
		return this._listadetweetsAdministrador;
	}
	
}