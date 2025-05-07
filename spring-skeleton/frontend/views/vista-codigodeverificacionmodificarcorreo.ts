import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-codigodeverificacionmodificarcorreo')
export class VistaCodigodeverificacionmodificarcorreo extends LitElement {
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
 <vaadin-vertical-layout style="width: 100%; height: 15%;"></vaadin-vertical-layout>
 <h2 style="align-self: center; margin-top: var(--lumo-space-xl);">Código de Verificación</h2>
 <label style="width: 20%; align-self: center;">Introduzca el código de verificación que le hemos enviado al nuevo correo que ha utilizado al modificar su perfil</label>
 <vaadin-text-field label="" placeholder="Código de Verificación" style="width: 20%; margin-top: var(--lumo-space-l); align-self: center;" type="text" id="codigoVerificacionTextField"></vaadin-text-field>
 <vaadin-vertical-layout style="width: 100%; height: 100%;">
  <vaadin-horizontal-layout id="mensajeError_LY" style="width: 100%;">
   <vaadin-horizontal-layout style="width: 38%;"></vaadin-horizontal-layout>
   <img style="width: 4%;" src="https://th.bing.com/th/id/OIP.8I3GKvderA1Nxdbkix_nrAHaHa?w=176&amp;h=180&amp;c=7&amp;r=0&amp;o=5&amp;cb=iwc1&amp;dpr=1.3&amp;pid=1.7">
   <label style="align-self: center; color:red;">El código de verificación es incorrecto</label>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout theme="" style="width: 100%;">
   <vaadin-vertical-layout style="width: 40%;"></vaadin-vertical-layout>
   <label style="margin-top: var(--lumo-space-m);">¿No has recibido el código?</label>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%;">
   <vaadin-vertical-layout style="width: 40%;"></vaadin-vertical-layout>
   <vaadin-button style="margin-top: var(--lumo-space-s); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center;" tabindex="0" id="reenviarCodigoBT">
     Reenviar Código 
   </vaadin-button>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%; height: 15%;">
   <vaadin-vertical-layout style="width: 40%;"></vaadin-vertical-layout>
   <vaadin-button style="margin-top: var(--lumo-space-m); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center; margin-left: var(--lumo-space-l);" tabindex="0" id="cancelarBT">
     Cancelar 
   </vaadin-button>
   <vaadin-button style="margin-top: var(--lumo-space-m); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center; margin-left: var(--lumo-space-l);" tabindex="0" id="siguienteBT">
     Siguiente 
   </vaadin-button>
  </vaadin-horizontal-layout>
 </vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
