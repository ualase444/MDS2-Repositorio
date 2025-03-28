import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-recuperarcontrasena')
export class VistaRecuperarcontrasena extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute;">
 <vaadin-horizontal-layout theme="" style="width: 100%; height: 15%; align-self: stretch;"></vaadin-horizontal-layout>
 <h2 style="align-self: center;">Cambio de contraseña</h2>
 <h4 style="align-self: center;">Ingrese el correo con el que se ha registrado</h4>
 <vaadin-text-field label="" placeholder="Correo Electrónico" style="align-self: center; width: 25%;" type="text" id="emailTF"></vaadin-text-field>
 <vaadin-horizontal-layout style="align-self: center; flex-grow: 0; height: 10%; align-items: flex-end;">
  <vaadin-button style="margin-right: var(--lumo-space-xl); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0" id="salirBT">
    Salir 
  </vaadin-button>
  <vaadin-button style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0" id="enviarLinkBT">
    Enviar link 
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
