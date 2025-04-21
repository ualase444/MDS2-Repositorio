import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-retweetcomun')
export class VistaRetweetcomun extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position:absolute;">
 <vaadin-horizontal-layout theme="spacing" style="width: 25%; justify-content: center;">
  <label style="align-self: center; margin-left: var(--lumo-space-m);">¿Como desea hacer retweet?</label>
  <vaadin-button theme="icon" aria-label="Add new" id="cancelarBT" style="margin-left: var(--lumo-space-m); align-self: center;" tabindex="0">
   <iron-icon src="https://icons.getbootstrap.com/assets/icons/x-lg.svg"></iron-icon>
  </vaadin-button>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="width: 25%; margin-top: var(--lumo-space-m); justify-content: center;">
  <vaadin-button id="simpleBT" style="margin-right: var(--lumo-space-l); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; width: 30%;" tabindex="0">
   Simple
  </vaadin-button>
  <vaadin-button id="citaBT" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; width: 30%;" tabindex="0">
   Cita
  </vaadin-button>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
