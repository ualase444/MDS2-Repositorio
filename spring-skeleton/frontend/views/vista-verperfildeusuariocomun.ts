import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import './vista-listadodeusuarios_item';
import './vista-listadeseguimiento_item';
import './vista-encabezadocomun';
import './vista-listadetweetscomun_item';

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
 <vaadin-horizontal-layout theme="" id="encabezadoContent" style="width: 100%; height: 15%;">
  <vista-encabezadocomun></vista-encabezadocomun>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%; align-self: center; flex-grow: 0;">
  <vaadin-vertical-layout style="width: 50%; padding: 50px; flex-grow: 1; flex-shrink: 0;">
   <div class="perfil-container" id="CabeceraPerfilContent">
    <img class="fondo-perfil" src="https://img.freepik.com/foto-gratis/fondo-pantalla-patron-fondo-abstracto-grunge-negro-foto-gratis_1340-33848.jpg" id="ImagenDeFondo">
    <img class="foto-perfil" src="https://up.yimg.com/ib/th?id=OIP.JS5CWOggI4QwXvKO_iqLQAHaHa&amp;pid=Api&amp;rs=1&amp;c=1&amp;qlt=95&amp;w=117&amp;h=117" id="FotoDePerfil">
   </div>
   <vaadin-horizontal-layout style="width: 100%; height: 6%; margin-top: var(--lumo-space-l);">
    <label id="nick" style="align-self: center;">NICK</label>
    <vaadin-vertical-layout style="width: 50%;"></vaadin-vertical-layout>
    <vaadin-button id="SeguirUsuarioButton" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
      Seguir Usuario 
    </vaadin-button>
    <vaadin-button id="BloquearUsuarioButton" style="background-color: white; color: red; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
     Bloquear Usuario
    </vaadin-button>
    <vaadin-button id="BanearUsuarioButton" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
     Banear Usuario
    </vaadin-button>
    <vaadin-button id="BanearUsuarioButton" style="background-color: white; color: red; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
     Eliminar Usuario
    </vaadin-button>
    <vaadin-button id="BanearUsuarioButton" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
     Modificar Perfil
    </vaadin-button>
    <vaadin-button id="BanearUsuarioButton" style="background-color: white; color: red; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0">
     Eliminar Perfil
    </vaadin-button>
   </vaadin-horizontal-layout>
   <label style="width: 50%; height: 10%; margin-top: var(--lumo-space-xs);">Descripción</label>
   <label style="margin-top: var(--lumo-space-s);">Fecha de Registro</label>
   <vaadin-horizontal-layout style="width: 100%; height: 5%; margin-top: var(--lumo-space-s);">
    <label>Seguidores</label>
    <label style="margin-left: var(--lumo-space-m);">numSeguidores</label>
    <label style="margin-left: var(--lumo-space-m);">Seguidos</label>
    <label style="margin-left: var(--lumo-space-m);">numSeguidos</label>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout style="width: 100%; justify-content: center; margin-top: var(--lumo-space-m);">
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0">
      Tweets 
    </vaadin-button>
    <vaadin-button style="margin-left: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0">
      Me gusta 
    </vaadin-button>
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout style="width: 100%; height: 100%;">
    <vista-listadetweetscomun_item></vista-listadetweetscomun_item>
   </vaadin-vertical-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%;">
   <h3 style="align-self: center; margin-top: var(--lumo-space-xl);">Listado de Usuarios</h3>
   <vaadin-vertical-layout style="align-self: center; width: 100%; height: auto; align-items: center;">
    <vista-listadodeusuarios_item></vista-listadodeusuarios_item>
    <vista-listadodeusuarios_item></vista-listadodeusuarios_item>
    <vista-listadodeusuarios_item></vista-listadodeusuarios_item>
    <vista-listadodeusuarios_item></vista-listadodeusuarios_item>
    <vista-listadodeusuarios_item></vista-listadodeusuarios_item>
   </vaadin-vertical-layout>
   <h3 style="align-self: center; margin-top: var(--lumo-space-xl);">NOTIFICACIONES</h3>
   <vaadin-horizontal-layout style="width: 100%; justify-content: center; margin-left: var(--lumo-space-l);">
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0">
     Menciones
    </vaadin-button>
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0">
     Seguimiento
    </vaadin-button>
    <vaadin-button style="margin-right: var(--lumo-space-xl); width: 25%; background-color: #f0f0f0;
        border: 1px solid #aaa;
        border-radius: 6px;
        box-shadow: 1px 1px 3px rgba(0, 0, 0, 0.2);
        padding: 8px 20px;
        font-weight: bold;
        color: #333;" tabindex="0">
     Retweets
    </vaadin-button>
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout style="width: 100%; height: auto; align-items: center; margin-top: var(--lumo-space-l);">
    <vista-listadeseguimiento_item></vista-listadeseguimiento_item>
    <vista-listadeseguimiento_item></vista-listadeseguimiento_item>
    <vista-listadeseguimiento_item></vista-listadeseguimiento_item>
    <vista-listadeseguimiento_item></vista-listadeseguimiento_item>
    <vista-listadeseguimiento_item></vista-listadeseguimiento_item>
    <vista-listadeseguimiento_item></vista-listadeseguimiento_item>
   </vaadin-vertical-layout>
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
