import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/password-field/src/vaadin-password-field.js';
import '@vaadin/text-field/src/vaadin-text-field.js';

@customElement('vista-modificarperfil')
export class VistaModificarperfil extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute; align-items: center;">
 <vaadin-horizontal-layout id="encabezadoContent" style="width: 100%; height: 15%;"></vaadin-horizontal-layout>
 <vaadin-vertical-layout style="height: 80%; width: 60%;">
  <h1 style="align-self: center;">MODIFICAR PERFIL</h1>
  <vaadin-horizontal-layout theme="" style="width: 100%;">
   <vaadin-vertical-layout style="width: 50%; align-items: flex-end; height: 50%;">
    <vaadin-text-field label="" placeholder="Nick" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" id="nick_TF" type="text"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Descripcion" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text" id="descripcion_TF"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Foto De Perfil (URL)" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text" id="fotoDePerfilURL_TF"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Imagen de Fondo (URL)" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text" id="imagenDeFondoURL_TF"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Correo Electrónico" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text" id="email_TF"></vaadin-text-field>
    <vaadin-password-field placeholder="Contraseña" id="contrasenaPF" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="password">
     <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/lock-fill.svg"></iron-icon>
    </vaadin-password-field>
    <vaadin-password-field placeholder="Repetir Contraseña" id="repetirContrasenaPF" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="password">
     <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/lock-fill.svg"></iron-icon>
    </vaadin-password-field>
    <vaadin-vertical-layout theme="spacing" id="LayoutErrores" style="width: 100%;">
     <vaadin-horizontal-layout id="errorRelleneTodosLosCampos_LY" style="width: 100%;">
      <vaadin-vertical-layout style="width: 15%;"></vaadin-vertical-layout>
      <img style="width: 10%; align-self: center;" src="https://th.bing.com/th/id/OIP.8I3GKvderA1Nxdbkix_nrAHaHa?w=176&amp;h=180&amp;c=7&amp;r=0&amp;o=5&amp;cb=iwc1&amp;dpr=1.3&amp;pid=1.7">
      <label style="align-self: center; color: red;">Rellene todos los campos</label>
     </vaadin-horizontal-layout>
     <vaadin-horizontal-layout style="width: 100%;" id="errorLasContrasenasNoCoinciden_LY">
      <vaadin-vertical-layout style="width: 15%;"></vaadin-vertical-layout>
      <img style="width: 10%; align-self: center;" src="https://th.bing.com/th/id/OIP.8I3GKvderA1Nxdbkix_nrAHaHa?w=176&amp;h=180&amp;c=7&amp;r=0&amp;o=5&amp;cb=iwc1&amp;dpr=1.3&amp;pid=1.7">
      <label style="align-self: center; color: red;">Las contraseñas no coinciden</label>
     </vaadin-horizontal-layout>
     <vaadin-horizontal-layout style="width: 100%;" id="errorFormatoContrasena_LY">
      <vaadin-vertical-layout style="width: 15%;"></vaadin-vertical-layout>
      <img style="width: 10%; align-self: center;" src="https://th.bing.com/th/id/OIP.8I3GKvderA1Nxdbkix_nrAHaHa?w=176&amp;h=180&amp;c=7&amp;r=0&amp;o=5&amp;cb=iwc1&amp;dpr=1.3&amp;pid=1.7">
      <label style="align-self: center; color: red;">La contraseña debe tener de 8 a 14 caracteres, debe contener al menos una letra mayúscula y debe contener al menos un caracter especial</label>
     </vaadin-horizontal-layout>
    </vaadin-vertical-layout>
   </vaadin-vertical-layout>
   <vaadin-vertical-layout style="width: 50%; height: 50%; align-items: center; flex-shrink: 1; flex-wrap: wrap;">
    <vaadin-vertical-layout theme="spacing-s" style="align-items: center; flex-shrink: 0;">
     <img style="height: 8%;" src="https://www.pngall.com/wp-content/uploads/5/Profile-PNG-Free-Image.png" id="fotoDePerfil_IMG">
     <label>Foto de Perfil</label>
     <vaadin-horizontal-layout style="height: 5%;"></vaadin-horizontal-layout>
     <img style="height: 12%; width: 100%;" src="https://icon-library.com/images/no-image-icon/no-image-icon-13.jpg" id="imagenDeFondo_IMG">
     <label>Imagen de fondo</label>
     <vaadin-button style="align-self: flex-start; margin-top: var(--lumo-space-l); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0" id="guardarCambios_BT">
       Guardar Cambios 
     </vaadin-button>
    </vaadin-vertical-layout>
   </vaadin-vertical-layout>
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
