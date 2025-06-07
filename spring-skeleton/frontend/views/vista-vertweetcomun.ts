import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-vertweetcomun')
export class VistaVertweetcomun extends LitElement {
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
 <vaadin-horizontal-layout theme="" id="encabezadoContent" style="width: 100%; height: 15%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%;">
  <vaadin-vertical-layout style="width: 50%;">
   <vaadin-vertical-layout id="tweetContenido" style="width: 100%; height: 60%;">
    <vaadin-horizontal-layout style="width: 100%;">
     <vaadin-horizontal-layout id="fotoPerfil_LY" style="margin-left: var(--lumo-space-l); margin-right: var(--lumo-space-l); width: 20%;"></vaadin-horizontal-layout>
     <vaadin-button style="align-self: center; width: 20%; padding: var(--lumo-space-l); height: 20%;" tabindex="0" id="nickBT">
       Nick 
     </vaadin-button>
     <label style="align-self: center; margin-left: var(--lumo-space-xl); margin-right: var(--lumo-space-xl);" id="fechaPublicacionLabel">Fecha de publicación</label>
     <vaadin-button theme="icon" aria-label="Add new" style="flex-shrink: 1; align-self: center; margin-left: var(--lumo-space-xl);" tabindex="0" id="papeleraBT">
      <iron-icon src="https://icons.getbootstrap.com/assets/icons/trash-fill.svg"></iron-icon>
     </vaadin-button>
    </vaadin-horizontal-layout>
    <vaadin-horizontal-layout style="width: 100%; height: 35%;">
     <vaadin-horizontal-layout style="width: 30%;"></vaadin-horizontal-layout>
     <vaadin-vertical-layout theme="spacing-l" style="width: 100%;">
      <label style="width: 70%;" id="contenidoTweetLabel">CONTENIDO DEL TWEET</label>
      <vaadin-horizontal-layout theme="spacing-l" id="documentoContent_LY" style="width: 100%;"></vaadin-horizontal-layout>
      <vaadin-horizontal-layout id="retweetContent_LY" style="width: 100%;"></vaadin-horizontal-layout>
     </vaadin-vertical-layout>
    </vaadin-horizontal-layout>
    <vaadin-horizontal-layout style="margin-top: var(--lumo-space-m); width: 100%; height: 20%; flex-grow: 0; flex-shrink: 1;">
     <vaadin-horizontal-layout style="width: 30%;"></vaadin-horizontal-layout>
     <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-m); margin-top: var(--lumo-space-l);" tabindex="0" id="comentariosBT">
      <iron-icon src="https://icons.getbootstrap.com/assets/icons/chat.svg"></iron-icon>
     </vaadin-button>
     <label style="margin-top: var(--lumo-space-l);" id="numComentariosLabel">numCom</label>
     <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-xl); margin-top: var(--lumo-space-l);" tabindex="0" id="retweetUserRegistradoBT">
      <iron-icon src="https://icons.getbootstrap.com/assets/icons/arrow-repeat.svg"></iron-icon>
     </vaadin-button>
     <img style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-xl); margin-top: var(--lumo-space-l); width: 20%; height: 40%;" src="https://tse2.mm.bing.net/th?id=OIP.GOGrfhrchOFHyYcvx8i38gHaHa&amp;pid=Api&amp;P=0&amp;h=180" id="imagenRetweetAdminIMG">
     <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-xl); margin-top: var(--lumo-space-l);" tabindex="0" id="retweetUserNoRegistradoBT">
      <iron-icon src="https://icons.getbootstrap.com/assets/icons/arrow-repeat.svg"></iron-icon>
     </vaadin-button>
     <label style="margin-top: var(--lumo-space-l);" id="numRTLabel">numRT</label>
     <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-xl); margin-top: var(--lumo-space-l);" tabindex="0" id="meGustaUserRegistradoBT">
      <iron-icon src="https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg"></iron-icon>
     </vaadin-button>
     <img style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-xl); margin-top: var(--lumo-space-l); width: 10%; height: 35%;" src="https://tse2.mm.bing.net/th?id=OIP.VcofcgNgYt2Cb1PW5K-VhgHaHa&amp;pid=Api&amp;P=0&amp;h=180" id="meGustaImagenAdminIMG">
     <vaadin-button theme="icon" aria-label="Add new" style="margin-right: var(--lumo-space-m); margin-left: var(--lumo-space-xl); margin-top: var(--lumo-space-l);" tabindex="0" id="meGustaUserNoRegistradoBT">
      <iron-icon src="https://icons.getbootstrap.com/assets/icons/suit-heart-fill.svg"></iron-icon>
     </vaadin-button>
     <label style="margin-top: var(--lumo-space-l);" id="numMeGustaLabel">numMG</label>
    </vaadin-horizontal-layout>
   </vaadin-vertical-layout>
   <vaadin-vertical-layout style="width: 100%; height: 40%;">
    <vaadin-text-field label="" placeholder="Añadir Comentario" style="width: 90%; align-self: center; margin-top: var(--lumo-space-xl);" type="text" id="textoComentarioTF"></vaadin-text-field>
    <vaadin-text-field label="" placeholder="URL de Imagen o Vídeo" style="width: 90%; align-self: center; margin-top: var(--lumo-space-m);" type="text" id="URLImagenVideoTF"></vaadin-text-field>
    <vaadin-horizontal-layout theme="spacing" style="width: 100%; justify-content: flex-end;">
     <vaadin-button style="margin-top: var(--lumo-space-l); margin-right: var(--lumo-space-xl); align-self: flex-end; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0" id="publicarComentarioUR">
       Publicar Comentario 
     </vaadin-button>
     <vaadin-button style="margin-top: var(--lumo-space-l); margin-right: var(--lumo-space-xl); align-self: flex-end; background-color: white; color: black; border-radius: 50px; padding: 10px 20px; border: 2px solid #ccc; font-weight: bold; transition: 0.3s; font-size: 12px;" tabindex="0" id="publicarComentarioUNR">
       Publicar Comentario 
     </vaadin-button>
    </vaadin-horizontal-layout>
   </vaadin-vertical-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%; align-items: center;">
   <h3 style="align-self: center; margin-top: var(--lumo-space-xl);">Sección de comentarios</h3>
   <vaadin-vertical-layout style="width: 70%; height: 100%; align-items: center;" id="comentariosContent"></vaadin-vertical-layout>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
