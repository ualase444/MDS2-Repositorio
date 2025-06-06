package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;

@Tag("vista-listadehashtagsiniciousuarionoregistrado_item")
@JsModule("./views/vista-listadehashtagsiniciousuarionoregistrado_item.ts")
public class VistaListadehashtagsiniciousuarionoregistrado_item extends LitTemplate {

    @Id("hashtagBT")
	private Button hashtagBT;

	public VistaListadehashtagsiniciousuarionoregistrado_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getHashtagBT() {
		return hashtagBT;
	}

	public void setHashtagBT(Button hashtagBT) {
		this.hashtagBT = hashtagBT;
	}

}