import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import './vista-listadecomentarioscomun_item';

@customElement('vista-listadecomentarioscomun')
export class VistaListadecomentarioscomun extends LitElement {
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
 <vaadin-horizontal-layout style="width: 100%; height: 100%;">
  <vaadin-vertical-layout style="width: 100%; height: 100%;">
   <vista-listadecomentarioscomun_item style="width: 100%; height: 30%;"></vista-listadecomentarioscomun_item>
   <vista-listadecomentarioscomun_item style="width: 100%; height: 30%;"></vista-listadecomentarioscomun_item>
   <vista-listadecomentarioscomun_item style="width: 100%; height: 30%;"></vista-listadecomentarioscomun_item>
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
