import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import './vista-listadodeusuarios_item';

@customElement('vista-listadodeusuarios')
export class VistaListadodeusuarios extends LitElement {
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
 <vista-listadodeusuarios_item style="height: 10%;"></vista-listadodeusuarios_item>
 <vista-listadodeusuarios_item style="height: 10%;"></vista-listadodeusuarios_item>
 <vista-listadodeusuarios_item style="height: 10%;"></vista-listadodeusuarios_item>
 <vista-listadodeusuarios_item style="height: 10%;"></vista-listadodeusuarios_item>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
