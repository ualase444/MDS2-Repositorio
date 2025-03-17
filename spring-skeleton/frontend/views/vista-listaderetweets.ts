import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import './vista-listaderetweets_item';

@customElement('vista-listaderetweets')
export class VistaListaderetweets extends LitElement {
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
<vaadin-vertical-layout style="position:absolute; width: 100%; height: 100%;">
 <vaadin-vertical-layout theme="spacing-l" id="contenido" style="width: 100%; align-items: stretch;">
  <vista-listaderetweets_item style="height: 20%;"></vista-listaderetweets_item>
  <vista-listaderetweets_item></vista-listaderetweets_item>
 </vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
