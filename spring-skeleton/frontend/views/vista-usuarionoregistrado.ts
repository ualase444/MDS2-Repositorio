import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-usuarionoregistrado')
export class VistaUsuarionoregistrado extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%;">
 <vaadin-horizontal-layout style="width: 100%; height: 15%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 10%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%;">
  <vaadin-horizontal-layout style="width: 28%;"></vaadin-horizontal-layout>
  <vaadin-horizontal-layout>
   Listado de Hashtags
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 20%;"></vaadin-horizontal-layout>
  <vaadin-horizontal-layout>
   Listado de usuarios
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 15%;"></vaadin-horizontal-layout>
 </vaadin-horizontal-layout>
 <vaadin-vertical-layout style="width: 100%; height: 3%;"></vaadin-vertical-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%;"></vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
