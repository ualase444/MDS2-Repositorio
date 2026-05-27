// Tipos para la aplicacion - Migrados de las entidades Java

export interface Usuario {
  id: number;
  nick: string;
  descripcion: string;
  email: string;
  fotoPerfilURL: string;
  imagenFondoURL: string;
  fechaRegistro: Date;
  seguidores: number;
  seguidos: number;
}

export interface Tweet {
  id: number;
  contenido: string;
  fechaPublicacion: Date;
  documentoURL?: string;
  tipoDocumento?: "IMAGEN" | "VIDEO";
  autor: Usuario;
  numComentarios: number;
  numRetweets: number;
  numMeGusta: number;
  hashtags: string[];
  menciones: string[];
  esRetweet?: boolean;
  tweetOriginal?: Tweet;
}

export interface Comentario {
  id: number;
  contenido: string;
  fechaPublicacion: Date;
  documentoURL?: string;
  tipoDocumento?: "IMAGEN" | "VIDEO";
  autor: Usuario;
  numMeGusta: number;
}

export interface Hashtag {
  id: number;
  nombre: string;
  numTweets: number;
}

export interface Notificacion {
  id: number;
  tipo: "MENCION" | "SEGUIMIENTO" | "RETWEET" | "ME_GUSTA";
  mensaje: string;
  fecha: Date;
  leido: boolean;
  usuario: Usuario;
}

export type TipoUsuario = "NO_REGISTRADO" | "REGISTRADO" | "ADMIN";

export interface AuthState {
  usuario: Usuario | null;
  tipoUsuario: TipoUsuario;
  isLoading: boolean;
}
