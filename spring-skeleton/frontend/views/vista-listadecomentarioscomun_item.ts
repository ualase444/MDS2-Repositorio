import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-listadecomentarioscomun_item')
export class VistaListadecomentarioscomun_item extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
    	img {
    		width: 40px;
    		height: 40px;
    		border-radius: 50%;
    		}
      `;
  }

  render() {
    return html`
<vaadin-vertical-layout style="position:absolute; width: 100%; height: 100%;">
 <vaadin-horizontal-layout id="EncabezadoTweet" style="width: 100%; margin-top: var(--lumo-space-s); flex-grow: 0; flex-shrink: 1; margin: var(--lumo-space-m);">
  <img src="./img/fotoperfil.jpg" id="imagenUser">
  <vaadin-button style="margin-right: var(--lumo-space-xl); margin-left: var(--lumo-space-m);" tabindex="0" id="nickBT">
    Nick 
  </vaadin-button>
  <label style="margin-right: var(--lumo-space-xl); margin-left: var(--lumo-space-s); align-self: center;" id="fechaPublicacion">Fecha de Publicación</label>
  <vaadin-horizontal-layout style="width: 25%;"></vaadin-horizontal-layout>
  <vaadin-button theme="icon" aria-label="Add new" tabindex="0" id="papeleraBT">
   <iron-icon src="https://icons.getbootstrap.com/assets/icons/trash.svg"></iron-icon>
  </vaadin-button>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="margin: var(--lumo-space-m); width: 100%;">
  <vaadin-horizontal-layout style="width: 10%;"></vaadin-horizontal-layout>
  <label style="width: 60%;" id="ContenidoTweet">Contenido tweet</label>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="margin-left: var(--lumo-space-m); width: 100%;">
  <vaadin-horizontal-layout style="width: 50%;"></vaadin-horizontal-layout>
  <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-m);" tabindex="0" id="meGustaBT">
   <iron-icon src="https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg"></iron-icon>
  </vaadin-button>
  <label style="align-self: center;" id="numMG">numMG</label>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
