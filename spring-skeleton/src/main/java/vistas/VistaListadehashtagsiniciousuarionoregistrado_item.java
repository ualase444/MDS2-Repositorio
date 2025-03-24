package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listadehashtagsiniciousuarionoregistrado_item")
@JsModule("./views/vista-listadehashtagsiniciousuarionoregistrado_item.ts")
public class VistaListadehashtagsiniciousuarionoregistrado_item extends LitTemplate {

    @Id("hashtagItem")
	private Element hashtagItem;

	public VistaListadehashtagsiniciousuarionoregistrado_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getHashtagItem() {
		return hashtagItem;
	}

	public void setHashtagItem(Element hashtagItem) {
		this.hashtagItem = hashtagItem;
	}

}