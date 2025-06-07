package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-listadodeusuarios_item")
@JsModule("./views/vista-listadodeusuarios_item.ts")
public class VistaListadodeusuarios_item extends LitTemplate {

    @Id("nickBT")
	private Button nickBT;
	@Id("fotoPerfil_LY")
	private HorizontalLayout fotoPerfil_LY;

	public VistaListadodeusuarios_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getNickBT() {
		return nickBT;
	}

	public void setNickBT(Button nickBT) {
		this.nickBT = nickBT;
	}

	public HorizontalLayout getFotoPerfil_LY() {
		return fotoPerfil_LY;
	}

	public void setFotoPerfil_LY(HorizontalLayout fotoPerfil_LY) {
		this.fotoPerfil_LY = fotoPerfil_LY;
	}

}