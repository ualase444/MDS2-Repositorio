import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-accederahashtag')
export class VistaAccederahashtag extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute;">
 <vaadin-horizontal-layout theme="" id="encabezadoContent" style="width: 100%; height: 15%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 85%;">
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-vertical-layout style="align-self: center; width: 60%; margin-top: var(--lumo-space-xl); height: 90%;">
    <h2 style="align-self: center; margin-top: var(--lumo-space-m);" id="nombreHashtag_h2"># Nombre Hashtag </h2>
    <vaadin-vertical-layout id="listaTweetsContent" style="align-self: center;"></vaadin-vertical-layout>
   </vaadin-vertical-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-vertical-layout theme="spacing-xs" style="width: 60%; height: 90%; align-self: center; margin-top: var(--lumo-space-xl);">
    <h2 style="align-self: center; margin-top: var(--lumo-space-m);">Listado de Hashtags</h2>
    <vaadin-vertical-layout id="listaHashtagsContent" style="align-self: center;"></vaadin-vertical-layout>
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
