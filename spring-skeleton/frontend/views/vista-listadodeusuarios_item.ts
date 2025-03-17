import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-listadodeusuarios_item')
export class VistaListadodeusuarios_item extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
    	img {
    		width: 40px;
    		height: 40px;
    		border-radius: 50%;
    		}
      `;
  }

  render() {
    return html`
<vaadin-vertical-layout theme="" style="position:absolute; width: 100%; height: 100%;">
 <vaadin-horizontal-layout style="margin-top: var(--lumo-space-l); margin-left: var(--lumo-space-l);">
  <img id="fotoDePerfil" src="./img/fotoperfil.jpg">
  <vaadin-button id="NickBT" style="margin-left: var(--lumo-space-m);" tabindex="0">
    Nick 
  </vaadin-button>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
