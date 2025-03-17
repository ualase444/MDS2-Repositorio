import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-listademenciones_item')
export class VistaListademenciones_item extends LitElement {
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
<vaadin-vertical-layout theme="" style="position: absolute; width: 100%; height: 100%;">
 <vaadin-vertical-layout id="notificacionMencion" style="margin-top: var(--lumo-space-l); margin-left: var(--lumo-space-l);">
  <label>@xxxxxx te he mencionado en un tweet</label>
  <label>@xxxxxx te he mencionado en un tweet</label>
  <label>@xxxxxx te he mencionado en un tweet</label>
  <label>@xxxxxx te he mencionado en un tweet</label>
 </vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
