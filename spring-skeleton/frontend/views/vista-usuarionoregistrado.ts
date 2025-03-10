import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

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
<vaadin-vertical-layout style="position: absolute; width: 100%; height: 100%;">
 <vaadin-horizontal-layout style="width: 100%; height: 15%;" id="encabezadoContent"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 10%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%;">
  <vaadin-horizontal-layout style="width: 20%;"></vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 25%; justify-content: center;">
    Listado de Hashtags 
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 10%;"></vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 25%; justify-content: center;">
    Listado de usuarios 
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 20%;"></vaadin-horizontal-layout>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%;">
  <vaadin-vertical-layout style="width: 20%;"></vaadin-vertical-layout>
  <vaadin-vertical-layout id="listadoHashtagsContent" style="margin-top: var(--lumo-space-s); width: 25%; align-items: center;"></vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 10%;"></vaadin-vertical-layout>
  <vaadin-vertical-layout id="listadoUsuariosContent" style="margin-top: var(--lumo-space-s); width: 25%; align-items: center;"></vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 20%;"></vaadin-vertical-layout>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
