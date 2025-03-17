import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import './vista-listadetweetscomun_item';

@customElement('vista-listadetweetscomun')
export class VistaListadetweetscomun extends LitElement {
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
 <vaadin-horizontal-layout style="width: 100%; height: 100%;">
  <vaadin-vertical-layout style="width: 100%; height: 100%;">
   <vista-listadetweetscomun_item style="width: 100%; height: 20%;"></vista-listadetweetscomun_item>
   <vista-listadetweetscomun_item style="height: 20%; width: 100%;"></vista-listadetweetscomun_item>
   <vista-listadetweetscomun_item style="width: 100%; height: 30%;"></vista-listadetweetscomun_item>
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
