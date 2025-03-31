import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';

@customElement('vista-encabezadocomun')
export class VistaEncabezadocomun extends LitElement {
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
 <vaadin-horizontal-layout theme="" style="height: 15%; width: 100%; align-self: flex-end;">
  <vaadin-button theme="icon" aria-label="Add new" style="padding: var(--lumo-space-l); align-self: center; margin: var(--lumo-space-xl);" tabindex="0">
   <iron-icon src="https://icons.getbootstrap.com/assets/icons/house-door-fill.svg"></iron-icon>
  </vaadin-button>
  <vaadin-vertical-layout style="width: 10%; flex-grow: 1; flex-shrink: 0;">
   <vaadin-button style="align-self: flex-end; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; margin-top: var(--lumo-space-xl); margin-right: var(--lumo-space-xl);" tabindex="0">
     Iniciar Sesión 
   </vaadin-button>
  </vaadin-vertical-layout>
  <vaadin-button theme="img" aria-label="Add new" style="margin-top: var(--lumo-space-l); height: 45%;" tabindex="0">
   <iron-icon style="width: 100%;" src="https://www.pngall.com/wp-content/uploads/5/Profile-PNG-Free-Image.png"></iron-icon>
  </vaadin-button>
  <vaadin-vertical-layout style="flex-grow: 1; flex-shrink: 0;">
   <vaadin-button style="align-self: flex-start; margin-top: var(--lumo-space-xl); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; margin-left: var(--lumo-space-xl);" tabindex="0">
     Registrarse 
   </vaadin-button>
  </vaadin-vertical-layout>
  <vaadin-button style="align-self: center; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; margin-right: var(--lumo-space-xl);" tabindex="0">
    Cerrar Sesión 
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
