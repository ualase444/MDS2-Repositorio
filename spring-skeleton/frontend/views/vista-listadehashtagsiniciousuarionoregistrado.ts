import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import './vista-listadehashtags_item';

@customElement('vista-listadehashtagsiniciousuarionoregistrado')
export class VistaListadehashtagsiniciousuarionoregistrado extends LitElement {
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
<vaadin-vertical-layout style="position: absoulte; width: 100%; height: 100%;">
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
