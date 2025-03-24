import { LitElement, html, css, customElement } from 'lit-element';
import './vista-listadehashtags_item';

@customElement('vista-listadehashtagsiniciousuarionoregistrado_item')
export class VistaListadehashtagsiniciousuarionoregistrado_item extends LitElement {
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
<vista-listadehashtags_item id="hashtagItem"></vista-listadehashtags_item>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
