import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';

@customElement('vista-usuarioregistrado')
export class VistaUsuarioregistrado extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
      `;
  }

  render() {
    return html`
<vaadin-vertical-layout theme="" style="position: absolute; width: 100%; height: 100%;">
 <vaadin-horizontal-layout theme="" style="height: 15%; width: 100%; flex-grow: 0; flex-shrink: 1;" id="encabezadoContent"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%; flex-grow: 0; flex-shrink: 1;">
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-horizontal-layout style="width: 100%; justify-content: center; align-items: center; flex-shrink: 1; flex-grow: 0;" id="MuralPrincipalLabel">
     MURAL PRINCIPAL 
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout style="height: 100%; width: 100%; align-items: center; flex-grow: 0; flex-shrink: 1;" id="MuralTweetsContent"></vaadin-vertical-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-horizontal-layout style="width: 100%; flex-grow: 0; flex-shrink: 1;">
    <vaadin-horizontal-layout style="width: 50%; justify-content: center;">
     <vaadin-button id="listadoDeHashtagsBT" tabindex="0">
       Listado de Hashtags 
     </vaadin-button>
    </vaadin-horizontal-layout>
    <vaadin-horizontal-layout style="width: 50%; justify-content: center;">
     <vaadin-button id="listadoDeUsuariosBT" tabindex="0">
       Listado de usuarios 
     </vaadin-button>
    </vaadin-horizontal-layout>
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout id="listadoHG_US_Content" style="width: 98%; height: 76%; margin: var(--lumo-space-xs); align-items: center;"></vaadin-vertical-layout>
   <vaadin-vertical-layout style="margin: var(--lumo-space-xs); align-items: flex-end; width: 90%; height: 10%;">
    <vaadin-vertical-layout style="align-items: center;" id="publicarTweetLabel">
      Publicar tweet 
     <vaadin-button theme="icon" aria-label="Add new" id="publicarTweetBT" tabindex="0">
      <iron-icon icon="lumo:plus"></iron-icon>
     </vaadin-button>
    </vaadin-vertical-layout>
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
