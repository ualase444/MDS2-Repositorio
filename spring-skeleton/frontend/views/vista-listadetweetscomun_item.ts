import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-listadetweetscomun_item')
export class VistaListadetweetscomun_item extends LitElement {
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
  <img src="frontend\views\img\fotoperfil.jpg">
  <vaadin-button style="margin-right: var(--lumo-space-xl); margin-left: var(--lumo-space-m);" tabindex="0">
    Nick 
  </vaadin-button>
  <label style="margin-right: var(--lumo-space-xl); margin-left: var(--lumo-space-s); align-self: center;">Fecha de Publicación</label>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="margin: var(--lumo-space-m); width: 100%;">
  <vaadin-horizontal-layout style="width: 10%;"></vaadin-horizontal-layout>
  <label style="width: 60%;" id="ContenidoTweet">Contenido tweet</label>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="margin-left: var(--lumo-space-m); width: 100%;">
  <vaadin-horizontal-layout style="width: 10%;"></vaadin-horizontal-layout>
  <vaadin-button style="margin-right: var(--lumo-space-m);" tabindex="0" id="comentariosBT">
    Comentarios 
  </vaadin-button>
  <label style="margin-right: var(--lumo-space-m); align-self: center;" id="numCom">numCom</label>
  <vaadin-button style="margin-left: var(--lumo-space-m); margin-right: var(--lumo-space-m);" tabindex="0" id="rtBT">
    RT 
  </vaadin-button>
  <label style="margin-right: var(--lumo-space-m); align-self: center;" id="numRT">numRT</label>
  <vaadin-button style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-m);" tabindex="0" id="mgBT">
    MG 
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
