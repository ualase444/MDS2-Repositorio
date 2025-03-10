package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;

@Tag("vista-usuarionoregistrado")
@JsModule("./views/vista-usuarionoregistrado.ts")
public class VistaUsuarionoregistrado extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("listadoHashtagsContent")
	private Element listadoHashtagsContent;
	@Id("listadoUsuariosContent")
	private Element listadoUsuariosContent;

	public VistaUsuarionoregistrado() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public Element getListadoHashtagsContent() {
		return listadoHashtagsContent;
	}

	public void setListadoHashtagsContent(Element listadoHashtagsContent) {
		this.listadoHashtagsContent = listadoHashtagsContent;
	}

	public Element getListadoUsuariosContent() {
		return listadoUsuariosContent;
	}

	public void setListadoUsuariosContent(Element listadoUsuariosContent) {
		this.listadoUsuariosContent = listadoUsuariosContent;
	}

}