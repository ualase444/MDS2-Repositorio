import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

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
<style>
        /* Aplicamos estilos a todos los hijos directos de #contenido.
           Esta regla añade un border-bottom (línea) a cada hijo, excepto al último */
        #contenido > *:not(:last-child) {
    	  padding-bottom: 10px;
          margin-bottom: 0px; /* Espacio externo dinámico */
          border-bottom: 2px solid #ccc;
        }
      </style>
<vaadin-vertical-layout style="position: absolute; width: 100%; align-items: stretch; flex-grow: 0; flex-shrink: 1; align-self: stretch; height: 100%;" id="contenido"></vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
