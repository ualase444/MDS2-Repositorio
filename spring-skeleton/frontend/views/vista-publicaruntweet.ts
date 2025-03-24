import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-publicaruntweet')
export class VistaPublicaruntweet extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position:absolute;">
 <vaadin-horizontal-layout theme="" id="encabezadoContent" style="height: 15%; width: 100%;"></vaadin-horizontal-layout>
 <vaadin-vertical-layout style="width: 100%; height: 100%; align-self: stretch;">
  <vaadin-horizontal-layout style="width: 100%; flex-direction: row; flex-wrap: wrap; height: 13%;">
   <vaadin-vertical-layout style="width: 35%;"></vaadin-vertical-layout>
   <h2 style="margin-top: var(--lumo-space-m);">Publicar un tweet</h2>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%; height: 25%; justify-content: center;">
   <img style="width: 5%; margin-bottom: var(--lumo-space-xl); margin-right: var(--lumo-space-l); flex-shrink: 1; align-self: center;" src="https://tse2.mm.bing.net/th?id=OIP.EhKlVZLzgrF0kHjzodRdIAHaHa&amp;pid=Api&amp;P=0&amp;h=180" id="imagenUser">
   <vaadin-text-area placeholder="¿Que te cuentas?" style="margin-top: var(--lumo-space-xs); width: 20%; height: 70%; align-self: center; margin-right: var(--lumo-space-s);" id="textoTweetTextArea"></vaadin-text-area>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%;">
   <vaadin-horizontal-layout style="width: 43%;"></vaadin-horizontal-layout>
   <vaadin-text-field placeholder="URL de Imagen o Vídeo" style="width: 20%;" type="text" id="URLImagenVideoTF"></vaadin-text-field>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%; margin-top: var(--lumo-space-xl);">
   <vaadin-horizontal-layout style="width: 57%;"></vaadin-horizontal-layout>
   <vaadin-button style="align-self: flex-end; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px; " tabindex="0" id="publicarBT">
     Publicar 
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
