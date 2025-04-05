import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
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
 <vaadin-vertical-layout theme="spacing" style="margin-top: var(--lumo-space-xl); width: 60%; height: 80%;">
  <h1 style="align-self: center; margin-bottom: var(--lumo-space-xl);">MODIFICAR PERFIL</h1>
  <vaadin-horizontal-layout theme="" style="width: 100%;">
   <vaadin-vertical-layout style="width: 50%; align-items: flex-end; height: 50%;">
    <vaadin-text-field label="" placeholder="Nick" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Descripcion" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Foto De Perfil (URL)" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Imagen de Fondo (URL)" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Correo Electrónico" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Contraseña" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="Repetir Contraseña" style="align-self: center; width: 60%; margin-bottom: var(--lumo-space-m);" type="text"></vaadin-text-field>
    <vaadin-button style="align-self: flex-end; margin-right: var(--lumo-space-xl); margin-top: var(--lumo-space-l); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0" id="cancelarBT">
      Cancelar 
    </vaadin-button>
   </vaadin-vertical-layout>
   <vaadin-vertical-layout style="width: 50%; align-items: center; height: 50%;">
    <vaadin-vertical-layout theme="spacing-s" style="align-items: center; flex-shrink: 0;">
     <img style="height: 8%;" src="https://www.pngall.com/wp-content/uploads/5/Profile-PNG-Free-Image.png">
     <label>Foto de Perfil</label>
     <vaadin-horizontal-layout style="height: 5%;"></vaadin-horizontal-layout>
     <img style="height: 12%; width: 100%;" src="https://icon-library.com/images/no-image-icon/no-image-icon-13.jpg" id="imagenDeFondoIMG">
     <label>Imagen de fondo</label>
     <vaadin-button style="align-self: flex-start; margin-top: var(--lumo-space-l); background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0" id="registrarseBT">
       Registrarse 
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
