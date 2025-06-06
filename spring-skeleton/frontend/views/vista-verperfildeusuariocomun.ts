import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-verperfildeusuariocomun')
export class VistaVerperfildeusuariocomun extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
    .perfil-container {
        position: relative;
        width: 100%;
      }

      .fondo-perfil {
        width: 100%;
        height: 200px;
        object-fit: cover;
      }

      .foto-perfil {
        position: absolute;
        bottom: -40px;
        left: 30px;
        width: 80px;
        height: 80px;
        border-radius: 50%;
        border: 3px solid white;
        object-fit: cover;
      }

      .espacio-foto {
        height: 60px; /* espacio reservado para que la imagen no se traslape con el contenido */
      }
    `;
  }

  render() {
    return html`
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute;">
 <vaadin-horizontal-layout theme="" id="encabezadoContent" style="width: 100%; height: 15%; margin-bottom: var(--lumo-space-xl);"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%; align-self: center; flex-grow: 0;">
  <vaadin-vertical-layout style="width: 50%; padding: 50px; flex-grow: 1; flex-shrink: 0; height: 85%;">
   <img class="fondo-perfil" src="https://img.freepik.com/foto-gratis/fondo-pantalla-patron-fondo-abstracto-grunge-negro-foto-gratis_1340-33848.jpg
" id="imagenDeFondo_IMG" style="width: 100%; height: 20%;">
   <div class="perfil-container" id="CabeceraPerfilContent">
    <img class="foto-perfil" src="https://up.yimg.com/ib/th?id=OIP.JS5CWOggI4QwXvKO_iqLQAHaHa&amp;pid=Api&amp;rs=1&amp;c=1&amp;qlt=95&amp;w=117&amp;h=117" id="fotoDePerfil_IMG" style="width: 80px; height: 80px;">
   </div>
   <vaadin-horizontal-layout style="width: 100%; height: 6%; margin-top: var(--lumo-space-xs);">
    <label id="nick_LB" style="align-self: center;">NICK</label>
    <vaadin-vertical-layout style="width: 50%;"></vaadin-vertical-layout>
    <vaadin-button id="seguirUsuario_BT" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Seguir Usuario 
    </vaadin-button>
    <vaadin-button id="bloquearUsuario_BT" style="background-color: white; color: red; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Bloquear Usuario 
    </vaadin-button>
    <vaadin-button id="seguirUsuario_NR_BT" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Seguir Usuario 
    </vaadin-button>
    <vaadin-button id="bloquearUsuario_NR_BT" style="background-color: white; color: red; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Bloquear Usuario 
    </vaadin-button>
    <vaadin-button id="banearUsuario_BT" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Banear Usuario 
    </vaadin-button>
    <vaadin-button id="eliminarUsuario_BT" style="background-color: white; color: red; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Eliminar Usuario 
    </vaadin-button>
    <vaadin-button id="modificarPerfil_BT" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Modificar Perfil 
    </vaadin-button>
    <vaadin-button id="eliminarPerfil_BT" style="background-color: white; color: red; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Eliminar Perfil 
    </vaadin-button>
   </vaadin-horizontal-layout>
   <label style="width: 50%; height: 10%; margin-top: var(--lumo-space-xs);" id="descripcion_LB">Descripción</label>
   <label style="margin-top: var(--lumo-space-s);" id="fechaRegistro_LB">Fecha de Registro</label>
   <vaadin-horizontal-layout style="width: 100%; height: 5%; margin-top: var(--lumo-space-s);">
    <label id="seguidoresTexto_LB">Seguidores</label>
    <label style="margin-left: var(--lumo-space-m);" id="numSeguidores_LB">numSeguidores</label>
    <label style="margin-left: var(--lumo-space-m);" id="seguidosTexto_LB">Seguidos</label>
    <label style="margin-left: var(--lumo-space-m);" id="numSeguidos_LB">numSeguidos</label>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout style="width: 100%; justify-content: center; margin-top: var(--lumo-space-m);">
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0" id="tweets_BT">
      Tweets 
    </vaadin-button>
    <vaadin-button style="margin-left: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0" id="tweetsMeGusta_BT">
      Me gusta 
    </vaadin-button>
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout style="width: 100%; height: 100%;" id="listadoTweetsContent"></vaadin-vertical-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%; height: 85%;" id="contenidoListados_LAYOUT">
   <h3 style="align-self: center; margin-top: var(--lumo-space-xl);" id="listadoUsuariosTexto_H3">Listado de Usuarios</h3>
   <vaadin-vertical-layout style="align-self: center; width: 100%; height: auto; align-items: center;" id="listadoUsuariosContent"></vaadin-vertical-layout>
   <h3 style="align-self: center; margin-top: var(--lumo-space-xl);" id="notificacionesTexto_H3">NOTIFICACIONES</h3>
   <vaadin-horizontal-layout style="width: 100%; justify-content: center; margin-left: var(--lumo-space-l);">
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0" id="menciones_BT">
      Menciones 
    </vaadin-button>
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0" id="seguimiento_BT">
      Seguimiento 
    </vaadin-button>
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0" id="retweets_BT">
      Retweets 
    </vaadin-button>
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout style="width: 100%; height: auto; align-items: center; margin-top: var(--lumo-space-l);" id="notificacionesContent"></vaadin-vertical-layout>
   <vaadin-horizontal-layout id="publicarTweet_LY" style="width: 100%; margin-top: var(--lumo-space-m); justify-content: flex-end; padding-right: var(--lumo-space-xl); height: 100%;">
    <vaadin-vertical-layout style="align-items: center; align-self: flex-end;" id="publicarTweetLabel">
      Publicar tweet 
     <vaadin-button theme="icon" aria-label="Add new" id="publicarTweet_BT" tabindex="0">
      <iron-icon icon="lumo:plus"></iron-icon>
     </vaadin-button>
    </vaadin-vertical-layout>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
