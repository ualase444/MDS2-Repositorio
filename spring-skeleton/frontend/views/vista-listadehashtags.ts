import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-listadehashtags')
export class VistaListadehashtags extends LitElement {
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
<vaadin-vertical-layout style="position: absolute; width: 100%; height: 100%; align-items: stretch;">
 <vista-listadehashtags_item style="height: 8%;"></vista-listadehashtags_item>
 <vista-listadehashtags_item style="height: 8%;"></vista-listadehashtags_item>
 <vista-listadehashtags_item style="height: 8%;"></vista-listadehashtags_item>
 <vista-listadehashtags_item style="height: 8%;"></vista-listadehashtags_item>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
