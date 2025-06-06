import { LitElement, html, css, customElement } from 'lit-element';

@customElement('vista-listadehashtagsiniciousuarionoregistrado_item')
export class VistaListadehashtagsiniciousuarionoregistrado_item extends LitElement {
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
<vaadin-vertical-layout theme="" style="width: 100%; height: 100%;">
 <vaadin-vertical-layout style="width: 100%;">
  <vaadin-button style="color: black;" tabindex="0" id="hashtagBT">
   <iron-icon slot="prefix" src="https://icons.getbootstrap.com/assets/icons/hash.svg"></iron-icon>NombreHashtag 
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
