package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;

@Tag("vista-listadodeusuarios_item")
@JsModule("./views/vista-listadodeusuarios_item.ts")
public class VistaListadodeusuarios_item extends LitTemplate {

    @Id("fotoDePerfil_IMG")
	private Image fotoDePerfil_IMG;
	@Id("nickBT")
	private Button nickBT;

	public VistaListadodeusuarios_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Image getFotoDePerfil_IMG() {
		return fotoDePerfil_IMG;
	}

	public void setFotoDePerfil_IMG(Image fotoDePerfil_IMG) {
		this.fotoDePerfil_IMG = fotoDePerfil_IMG;
	}

	public Button getNickBT() {
		return nickBT;
	}

	public void setNickBT(Button nickBT) {
		this.nickBT = nickBT;
	}

}