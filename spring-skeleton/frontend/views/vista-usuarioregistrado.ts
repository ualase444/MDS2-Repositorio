import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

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
   <vaadin-vertical-layout style="height: 100%; margin: var(--lumo-space-s); width: 98%;"></vaadin-vertical-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-horizontal-layout style="width: 100%;">
    <vaadin-horizontal-layout style="width: 50%;"></vaadin-horizontal-layout>
    <vaadin-horizontal-layout style="width: 50%;"></vaadin-horizontal-layout>
   </vaadin-horizontal-layout>
   <vaadin-vertical-layout></vaadin-vertical-layout>
   <vaadin-horizontal-layout theme="spacing-s"></vaadin-horizontal-layout>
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
