package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listaderetweets_item")
@JsModule("./views/vista-listaderetweets_item.ts")
public class VistaListaderetweets_item extends LitTemplate {

    @Id("notificacionRetweet")
	private Label notificacionRetweet;

	public VistaListaderetweets_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Label getNotificacionRetweet() {
		return notificacionRetweet;
	}

	public void setNotificacionRetweet(Label notificacionRetweet) {
		this.notificacionRetweet = notificacionRetweet;
	}

}