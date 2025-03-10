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
<vaadin-vertical-layout theme="" style="width: 100%; height: 100%;">
 <vaadin-horizontal-layout theme="" style="height: 15%; width: 100%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%;">
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-horizontal-layout style="width: 100%; justify-content: center; align-items: center;">
     MURAL PRINCIPAL 
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout style="height: 100%; margin: var(--lumo-space-s); width: 98%;" id="MuralTweets"></vaadin-vertical-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-horizontal-layout style="width: 100%;">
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
   <vaadin-vertical-layout id="listadoHG_US" style="width: 98%; height: 76%; margin: var(--lumo-space-xs);"></vaadin-vertical-layout>
   <vaadin-vertical-layout style="margin: var(--lumo-space-xs); align-items: flex-end; width: 90%; height: 10%;">
    <vaadin-vertical-layout style="align-items: center;">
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
