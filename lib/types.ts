// Tipos basados en las entidades Java del proyecto Vaadin original

export interface Hashtag {
  id_hashtag: number;
  hashtag: string;
}

export interface Usuario {
  id_usuario: number;
  nickname: string;
  contrasena?: string;
  descripcion?: string;
  imagenFondoURL?: string;
  fotoPerfilURL?: string;
  correoElectronico?: string;
  fechaDeRegistro?: Date;
}

export type TipoUsuario = "NO_REGISTRADO" | "REGISTRADO" | "ADMIN";

export interface EstadoUsuario {
  user: Usuario | null;
  tipoUsuario: TipoUsuario;
}
