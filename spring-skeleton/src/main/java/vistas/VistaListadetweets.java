package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;

@Tag("vista-listadetweets")
@JsModule("./views/vista-listadetweets.ts")
public class VistaListadetweets extends LitTemplate {

    public VistaListadetweets() {
        // You can initialise any data required for the connected UI components here.
    }

}