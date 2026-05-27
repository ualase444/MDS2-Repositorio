"use client";

import { Header } from "@/components/header";
import { HashtagList } from "@/components/hashtag-list";
import { UserList } from "@/components/user-list";
import { Hashtag, Usuario } from "@/lib/types";

interface HomePageProps {
  hashtags: Hashtag[];
  usuarios: Usuario[];
}

/**
 * Componente HomePage - Migrado de Usuario_No_Registrado.java
 * 
 * Este es el componente principal que replica la pantalla de inicio
 * del proyecto Vaadin para usuarios no registrados.
 * 
 * Estructura original (VistaUsuarionoregistrado.ts):
 * - Encabezado (15% altura)
 * - Espacio superior (10% altura)
 * - Titulos de las listas (centrados)
 * - Dos columnas: Listado de Hashtags (25%) | Listado de Usuarios (25%)
 *   con espacios laterales (20% cada uno) y central (10%)
 */
export function HomePage({ hashtags, usuarios }: HomePageProps) {
  
  const handleIniciarSesion = () => {
    // Migrado de: Encabezado_Usuario_No_Registrado.IniciarSesion()
    // Originalmente creaba new Iniciar_Sesion(this) y navegaba a esa pantalla
    alert("Funcionalidad: Iniciar Sesion - Por implementar");
  };

  const handleRegistrarse = () => {
    // Migrado de: Encabezado_Usuario_No_Registrado.Registrarse()
    // Originalmente creaba new Registrarse(this) y navegaba a esa pantalla
    alert("Funcionalidad: Registrarse - Por implementar");
  };

  const handleInicio = () => {
    // Migrado de: getInicioUNoR_BT().addClickListener()
    // Originalmente navegaba a new Usuario_No_Registrado()
    window.location.reload();
  };

  const handleHashtagClick = (hashtag: Hashtag) => {
    // Migrado de: Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item.AccederaHashtagUsuarioNoRegistrado()
    // Originalmente navegaba a new Acceder_a_Hashtag_Usuario_No_Registrado(this, this.h)
    alert(`Acceder al hashtag: #${hashtag.hashtag}`);
  };

  const handleUserClick = (usuario: Usuario) => {
    // Migrado de: Listado_de_Usuarios_item.VerperfildeUsuario()
    // Originalmente creaba new Ver_perfil_de_Usuario(this, this.u)
    alert(`Ver perfil de: ${usuario.nickname}`);
  };

  return (
    <div className="main-layout">
      <Header
        onIniciarSesion={handleIniciarSesion}
        onRegistrarse={handleRegistrarse}
        onInicio={handleInicio}
      />

      <main className="main-content">
        <div className="lists-container">
          {/* Lista de Hashtags - Columna izquierda */}
          <section className="list-section card" aria-labelledby="hashtags-title">
            <div className="card-header list-header">
              <h2 id="hashtags-title">Listado de Hashtags</h2>
            </div>
            <div className="card-content">
              <HashtagList
                hashtags={hashtags}
                onHashtagClick={handleHashtagClick}
              />
            </div>
          </section>

          {/* Lista de Usuarios - Columna derecha */}
          <section className="list-section card" aria-labelledby="usuarios-title">
            <div className="card-header list-header">
              <h2 id="usuarios-title">Listado de Usuarios</h2>
            </div>
            <div className="card-content">
              <UserList
                usuarios={usuarios}
                onUserClick={handleUserClick}
              />
            </div>
          </section>
        </div>
      </main>
    </div>
  );
}
