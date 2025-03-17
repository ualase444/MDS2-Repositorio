import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';

@customElement('vista-listadehashtags_item')
export class VistaListadehashtags_item extends LitElement {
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
 <vaadin-vertical-layout style="width: 100%;">
  <vaadin-button style="color: black; margin: var(--lumo-space-m);" tabindex="0">
   <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/hash.svg"></iron-icon>NombreHashtag
  </vaadin-button>
 </vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
