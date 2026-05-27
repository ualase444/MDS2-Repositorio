import { Hashtag, Usuario } from "./types";

// Datos mock que simulan los datos que vendrian de la base de datos
// Basados en las estructuras del proyecto Vaadin original

export const mockHashtags: Hashtag[] = [
  { id_hashtag: 1, hashtag: "Deportes" },
  { id_hashtag: 2, hashtag: "Musica" },
  { id_hashtag: 3, hashtag: "Noticias" },
  { id_hashtag: 4, hashtag: "Politica" },
  { id_hashtag: 5, hashtag: "Tecnologia" },
  { id_hashtag: 6, hashtag: "Cine" },
  { id_hashtag: 7, hashtag: "Videojuegos" },
  { id_hashtag: 8, hashtag: "Ciencia" },
].sort((a, b) => a.hashtag.localeCompare(b.hashtag));

export const mockUsuarios: Usuario[] = [
  {
    id_usuario: 1,
    nickname: "maria_garcia",
    descripcion: "Amante de la tecnologia y el desarrollo web",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=maria",
    correoElectronico: "maria@email.com",
    fechaDeRegistro: new Date("2024-01-15"),
  },
  {
    id_usuario: 2,
    nickname: "carlos_dev",
    descripcion: "Full Stack Developer | Java & React",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=carlos",
    correoElectronico: "carlos@email.com",
    fechaDeRegistro: new Date("2024-02-20"),
  },
  {
    id_usuario: 3,
    nickname: "ana_music",
    descripcion: "Musica es vida",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=ana",
    correoElectronico: "ana@email.com",
    fechaDeRegistro: new Date("2024-03-10"),
  },
  {
    id_usuario: 4,
    nickname: "pedro_news",
    descripcion: "Periodista digital | Noticias al instante",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=pedro",
    correoElectronico: "pedro@email.com",
    fechaDeRegistro: new Date("2024-01-05"),
  },
  {
    id_usuario: 5,
    nickname: "lucia_art",
    descripcion: "Artista digital y disenadora grafica",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=lucia",
    correoElectronico: "lucia@email.com",
    fechaDeRegistro: new Date("2024-04-01"),
  },
  {
    id_usuario: 6,
    nickname: "javier_sports",
    descripcion: "Deportista y entrenador personal",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=javier",
    correoElectronico: "javier@email.com",
    fechaDeRegistro: new Date("2024-02-28"),
  },
];
