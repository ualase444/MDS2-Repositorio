import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-modificadoperfilconexito')
export class VistaModificadoperfilconexito extends LitElement {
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
 <vaadin-horizontal-layout theme="" style="width: 100%; height: 10%;"></vaadin-horizontal-layout>
 <h2 style="align-self: center;">Modificación de Perfil</h2>
 <img style="width: 8%; align-self: center; margin-bottom: var(--lumo-space-s);" src="https://th.bing.com/th/id/OIP.PGVu_gNP6CtMZYq8ApGL_gHaHa?pid=ImgDet&amp;w=192&amp;h=192&amp;c=7&amp;dpr=1,6">
 <h4 style="align-self: center;">¡Tu perfil ha sido actualizado con éxito!</h4>
 <label style="align-self: center; width: 25%;">Tu perfil ha sido actualizado correctamente. Ahora podrás observar los cambios dentro de tu perfil </label>
 <vaadin-button style="align-self: center; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; align-self: center; margin-top: var(--lumo-space-xl);" tabindex="0">
  Aceptar
 </vaadin-button>
</vaadin-vertical-layout>
`Tu perfil ha sido actualizado con éxito!</h4>
</vaadin-vertical-layout>
`'Tu perfil ha sido actualizado con éxito!</h4>
</vaadin-vertical-layout>
`'Tu perfil ha sido actualizado con éxito!</h4>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
