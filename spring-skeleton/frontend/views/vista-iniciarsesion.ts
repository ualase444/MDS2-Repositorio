import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/checkbox/src/vaadin-checkbox.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/password-field/src/vaadin-password-field.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@polymer/iron-icon/iron-icon.js';

@customElement('vista-iniciarsesion')
export class VistaIniciarsesion extends LitElement {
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
<vaadin-vertical-layout style="position: absolute; width: 100%; height: 100%; " id="contenido">
 <vaadin-vertical-layout style="width: 100%; height: 5%;"></vaadin-vertical-layout>
 <h2 style="align-self: center; margin-top: var(--lumo-space-xl);">INICIO DE SESIÓN</h2>
 <vaadin-vertical-layout style="align-self: center; width: 100%; height: 100%;">
  <vaadin-text-field placeholder="  Nombre de Usuario" id="nombreUsuarioTF" style="width: 30%; align-self: center;" type="text">
   <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/person-fill.svg"></iron-icon>
  </vaadin-text-field>
  <vaadin-password-field placeholder="Contraseña" id="contrasenaPF" style="width: 30%; align-self: center; margin-top: var(--lumo-space-m);" type="password">
   <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/lock-fill.svg"></iron-icon>
  </vaadin-password-field>
  <vaadin-horizontal-layout id="mensajeError_LY" style="width: 100%;">
   <vaadin-horizontal-layout style="width: 35%;"></vaadin-horizontal-layout>
   <img style="width: 4%;" src="https://th.bing.com/th/id/OIP.8I3GKvderA1Nxdbkix_nrAHaHa?w=176&amp;h=180&amp;c=7&amp;r=0&amp;o=5&amp;cb=iwc1&amp;dpr=1.3&amp;pid=1.7">
   <label style="align-self: center; color:red;">Al menos una de las creedenciales es incorrecta</label>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%;">
   <vaadin-vertical-layout style="width: 35%;"></vaadin-vertical-layout>
   <vaadin-checkbox id="recordarContrasenaCheckBox" style="margin-top: var(--lumo-space-s); align-self: center; padding: var(--lumo-space-xs); " type="checkbox" value="on">
     Recordar Constraseña 
   </vaadin-checkbox>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%;">
   <vaadin-vertical-layout style="width: 48%;"></vaadin-vertical-layout>
   <vaadin-button style="width: 17%; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; flex-grow: 0; flex-shrink: 1; align-self: flex-start;" tabindex="0" id="contrasenaOlvidadaBT">
     ¿Has olvidado la contraseña? 
   </vaadin-button>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="height: 8%; width: 100%; align-self: center; margin-top: var(--lumo-space-l);">
   <vaadin-vertical-layout style="width: 45%;"></vaadin-vertical-layout>
   <vaadin-button style="width: 10%; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center;" tabindex="0" id="accederBT">
     Acceder 
   </vaadin-button>
  </vaadin-horizontal-layout>
  <label style="align-self: center; padding: var(--lumo-space-s);">OR </label>
  <vaadin-button style="align-self: center; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center;" tabindex="0" id="inicioSesionGoogleBT">
   <iron-icon slot="suffix" style="margin-left: var(--lumo-space-s);" src="https://tse4.mm.bing.net/th?id=OIP.hMcAfrasQ3T3c5TR5JVKlgHaHa&amp;pid=Api&amp;P=0&amp;h=180"></iron-icon>Iniciar Sesión con Google 
  </vaadin-button>
  <vaadin-horizontal-layout style="width: 100%; justify-content: center; height: 15%;">
   <label style="align-self: center; margin-right: var(--lumo-space-xl);">¿No tienes cuenta?</label>
   <vaadin-button style="align-self: center; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center;" tabindex="0" id="registrateBT">
     Regístrate 
   </vaadin-button>
  </vaadin-horizontal-layout>
  <vaadin-button style="align-self: center; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center;" tabindex="0" id="cancelarBT">
    Cancelar 
  </vaadin-button>
 </vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
