import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-administrador')
export class VistaAdministrador extends LitElement {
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
<vaadin-vertical-layout style="position: absolute; width: 100%; height: 100%;">
 <vaadin-horizontal-layout id="encabezadoContent" style="width: 100%; height: 15%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout id="muralTweetsLabel" style="width: 100%; flex-grow: 0; align-items: center; justify-content: center;">
  MURAL DE TWEETS 
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 100%;">
  <vaadin-vertical-layout id="ListaTweets1Content" style="width: 50%; align-items: center;"></vaadin-vertical-layout>
  <vaadin-vertical-layout id="ListaTweets2Content" style="width: 50%; align-items: center;"></vaadin-vertical-layout>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
