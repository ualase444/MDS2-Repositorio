import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/password-field/src/vaadin-password-field.js';

@customElement('vista-cambiodecontrasena')
export class VistaCambiodecontrasena extends LitElement {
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
 <vaadin-horizontal-layout theme="" style="width: 100%; height: 20%;"></vaadin-horizontal-layout>
 <h2 style="align-self: center; margin-top: var(--lumo-space-xl);">CAMBIO DE CONTRASEÑA</h2>
 <vaadin-vertical-layout style="width: 100%; height: 100%;">
  <vaadin-password-field placeholder="Nueva Contraseña" id="nuevaContrasenaPF" style="align-self: center; width: 20%;" type="password">
   <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/lock-fill.svg"></iron-icon>
  </vaadin-password-field>
  <vaadin-password-field placeholder="Repetir Contraseña" id="repetirContrasenaPF" style="align-self: center; width: 20%; margin-top: var(--lumo-space-l);" type="password">
   <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/lock-fill.svg"></iron-icon>
  </vaadin-password-field>
  <vaadin-horizontal-layout style="width: 100%; height: 10%; margin-top: var(--lumo-space-xl);">
   <vaadin-vertical-layout style="width: 40%; height: 100%;"></vaadin-vertical-layout>
   <vaadin-button style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center; margin-left: var(--lumo-space-m);" tabindex="0" id="cancelarBT">
     Cancelar 
   </vaadin-button>
   <vaadin-button tabindex="0" style="background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center; margin-left: var(--lumo-space-xl);" id="aceptarBT">
     Aceptar 
   </vaadin-button>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%;" id="errorFormatoContrasena_LY">
   <vaadin-vertical-layout style="width: 30%;"></vaadin-vertical-layout>
   <img style="width: 60px; align-self: center; height: 60px;" src="https://th.bing.com/th/id/OIP.8I3GKvderA1Nxdbkix_nrAHaHa?w=176&amp;h=180&amp;c=7&amp;r=0&amp;o=5&amp;cb=iwc1&amp;dpr=1.3&amp;pid=1.7">
   <label style="align-self: center; color: red; width: 35%;">La contraseña no cumple con algunas de las siguientes restricciones: - Debe contener de 8 a 14 caracteres. - Debe contener al menos una letra mayúscula. - Debe contener al menos un carácter especial</label>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%;" id="errorLasContrasenasNoCoinciden_LY">
   <vaadin-vertical-layout style="width: 35%;"></vaadin-vertical-layout>
   <img style="width: 60px; align-self: center; height: 60px;" src="https://th.bing.com/th/id/OIP.8I3GKvderA1Nxdbkix_nrAHaHa?w=176&amp;h=180&amp;c=7&amp;r=0&amp;o=5&amp;cb=iwc1&amp;dpr=1.3&amp;pid=1.7">
   <label style="align-self: center; color: red;">Las contraseñas no coinciden</label>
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
