import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-listaderetweets_item')
export class VistaListaderetweets_item extends LitElement {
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
 <vaadin-vertical-layout id="notificacionRetweet" style="margin-left: var(--lumo-space-l); margin-top: var(--lumo-space-l);">
  <label>@xxxxxx te ha retweeteado </label>
  <label>@xxxxxx te ha retweeteado </label>
  <label>@xxxxxx te ha retweeteado </label>
  <label>@xxxxxx te ha retweeteado </label>
 </vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
