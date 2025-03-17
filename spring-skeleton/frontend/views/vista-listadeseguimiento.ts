import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import './vista-listadeseguimiento_item';

@customElement('vista-listadeseguimiento')
export class VistaListadeseguimiento extends LitElement {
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
 <vista-listadeseguimiento_item style="height: 20%;"></vista-listadeseguimiento_item>
 <vista-listadeseguimiento_item></vista-listadeseguimiento_item>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
