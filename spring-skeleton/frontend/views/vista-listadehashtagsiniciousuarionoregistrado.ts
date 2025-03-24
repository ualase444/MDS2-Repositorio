import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';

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
<style>
        /* Aplicamos estilos a todos los hijos directos de #contenido.
           Esta regla añade un border-bottom (línea) a cada hijo, excepto al último */
        #contenido > *:not(:last-child) {
    	  padding-bottom: 5px;
          margin-bottom: -10px; /* Espacio externo dinámico */
          border-bottom: 2px solid #ccc;
        }
      </style>
<vaadin-vertical-layout style="position: absoulte; width: 100%; height: 100%; align-items: stretch;" id="contenido"></vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
