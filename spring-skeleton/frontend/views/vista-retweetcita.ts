import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-retweetcita')
export class VistaRetweetcita extends LitElement {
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
 <vaadin-horizontal-layout theme="" style="width: 100%; height: 15%;"></vaadin-horizontal-layout>
 <vaadin-vertical-layout style="width: 100%; height: 100%;">
  <vaadin-horizontal-layout style="width: 100%; height: 13%;">
   <vaadin-vertical-layout style="width: 35%;"></vaadin-vertical-layout>
   <h2 style="margin-top: var(--lumo-space-m);">Repostear un tweet</h2>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="width: 100%; height: auto; justify-content: center;">
   <img style="width: 5%; margin-bottom: var(--lumo-space-xl); margin-right: var(--lumo-space-l); flex-shrink: 1; align-self: center;" src="https://tse2.mm.bing.net/th?id=OIP.EhKlVZLzgrF0kHjzodRdIAHaHa&amp;pid=Api&amp;P=0&amp;h=180">
   <vaadin-vertical-layout style="width: 20%; height: 100%;">
    <vaadin-text-area placeholder="¿Que te cuentas?" style="margin-top: var(--lumo-space-m); width: 100%; height: 70%; align-self: center; margin-right: var(--lumo-space-s);"></vaadin-text-area>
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
