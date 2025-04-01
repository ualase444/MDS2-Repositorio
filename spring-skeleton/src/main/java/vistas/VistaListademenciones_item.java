package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.template.Id;

@Tag("vista-listademenciones_item")
@JsModule("./views/vista-listademenciones_item.ts")
public class VistaListademenciones_item extends LitTemplate {

    @Id("mencionLB")
	private Label mencionLB;

	public VistaListademenciones_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Label getMencionLB() {
		return mencionLB;
	}

	public void setMencionLB(Label mencionLB) {
		this.mencionLB = mencionLB;
	}
}