import { LitElement, html, css, customElement } from 'lit-element';

@customElement('vista-listadeseguimiento_item')
export class VistaListadeseguimiento_item extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
      `;
  }

  render() {
    return html``;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
