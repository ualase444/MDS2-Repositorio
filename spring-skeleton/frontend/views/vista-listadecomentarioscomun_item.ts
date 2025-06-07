import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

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
<vaadin-vertical-layout style="width: 100%; height: 100%;">
 <vaadin-horizontal-layout id="EncabezadoTweet" style="width: 100%; margin-top: var(--lumo-space-s); flex-grow: 0; flex-shrink: 1; margin: var(--lumo-space-m);">
  <vaadin-horizontal-layout id="fotoPerfil_LY"></vaadin-horizontal-layout>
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
  <vaadin-vertical-layout theme="spacing-l" style="width: 50%;">
   <label style="width: 100%;" id="contenidoComentarioLB">CONTENIDO COMENTARIO</label>
   <vaadin-horizontal-layout id="documentoContent_LY" style="width: 100%;"></vaadin-horizontal-layout>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="margin-left: var(--lumo-space-m); width: 100%;">
  <vaadin-horizontal-layout style="width: 50%;"></vaadin-horizontal-layout>
  <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-m);" tabindex="0" id="meGusta_UNR_BT">
   <iron-icon src="https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg"></iron-icon>
  </vaadin-button>
  <img style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-m); width: 3%; height: 3%; margin-top: var(--lumo-space-xs);" src="https://tse2.mm.bing.net/th?id=OIP.VcofcgNgYt2Cb1PW5K-VhgHaHa&amp;pid=Api&amp;P=0&amp;h=180" id="meGustaImagenAdminIMG">
  <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-m);" tabindex="0" id="meGusta_UR_BT"></vaadin-button>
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
