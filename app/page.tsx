import { HomePage } from "@/components/home-page";
import { mockHashtags, mockUsuarios } from "@/lib/mock-data";

/**
 * Pagina Principal - Migrada de MainView.java
 * 
 * En el proyecto Vaadin original, MainView era el punto de entrada
 * que determinaba el tipo de usuario y cargaba la vista correspondiente:
 * - Usuario_No_Registrado para usuarios sin sesion
 * - Usuario_Registrado para usuarios con sesion
 * - Administrador para administradores
 * 
 * Esta migracion implementa la vista de Usuario_No_Registrado,
 * que muestra el encabezado con opciones de login/registro
 * y dos listas: hashtags y usuarios.
 */
export default function Page() {
  // En el proyecto original, estos datos se cargaban desde la BD con:
  // - Usuario.iUsuarioNoRegistrado.cargarHashtags()
  // - Usuario.iUsuarioNoRegistrado.cargarUsuarios()
  const hashtags = mockHashtags;
  const usuarios = mockUsuarios;

  return <HomePage hashtags={hashtags} usuarios={usuarios} />;
}
