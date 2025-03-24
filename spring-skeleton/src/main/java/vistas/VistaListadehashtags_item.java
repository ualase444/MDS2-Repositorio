package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listadehashtags_item")
@JsModule("./views/vista-listadehashtags_item.ts")
public class VistaListadehashtags_item extends LitTemplate {

	@Id("hashtagBT")
	private Button hashtagBT;

	public VistaListadehashtags_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getHashtagBT() {
		return hashtagBT;
	}

	public void setHashtagBT(Button hashtagBT) {
		this.hashtagBT = hashtagBT;
	}

}