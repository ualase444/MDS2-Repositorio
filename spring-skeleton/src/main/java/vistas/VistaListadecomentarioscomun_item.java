package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;

@Tag("vista-listadecomentarioscomun_item")
@JsModule("./views/vista-listadecomentarioscomun_item.ts")
public class VistaListadecomentarioscomun_item extends LitTemplate {

    @Id("imagenUser")
	private Image imagenUser;
	@Id("fechaPublicacion")
	private Label fechaPublicacion;
	@Id("nickBT")
	private Button nickBT;
	@Id("papeleraBT")
	private Button papeleraBT;
	@Id("contenidoComentarioLB")
	private Label contenidoComentarioLB;
	@Id("meGusta_UNR_BT")
	private Button meGusta_UNR_BT;
	@Id("meGustaImagenAdminIMG")
	private Image meGustaImagenAdminIMG;
	@Id("meGusta_UR_BT")
	private Button meGusta_UR_BT;
	@Id("numMG")
	private Label numMG;

	public VistaListadecomentarioscomun_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Image getImagenUser() {
		return imagenUser;
	}

	public void setImagenUser(Image imagenUser) {
		this.imagenUser = imagenUser;
	}

	public Label getFechaPublicacion() {
		return fechaPublicacion;
	}

	public void setFechaPublicacion(Label fechaPublicacion) {
		this.fechaPublicacion = fechaPublicacion;
	}

	public Button getNickBT() {
		return nickBT;
	}

	public void setNickBT(Button nickBT) {
		this.nickBT = nickBT;
	}

	public Button getPapeleraBT() {
		return papeleraBT;
	}

	public void setPapeleraBT(Button papeleraBT) {
		this.papeleraBT = papeleraBT;
	}
	
	public Label getContenidoComentarioLB() {
		return contenidoComentarioLB;
	}

	public void setContenidoComentarioLB(Label contenidoComentarioLB) {
		this.contenidoComentarioLB = contenidoComentarioLB;
	}

	public Button getMeGusta_UNR_BT() {
		return meGusta_UNR_BT;
	}

	public void setMeGusta_UNR_BT(Button meGusta_UNR_BT) {
		this.meGusta_UNR_BT = meGusta_UNR_BT;
	}

	public Image getMeGustaImagenAdminIMG() {
		return meGustaImagenAdminIMG;
	}

	public void setMeGustaImagenAdminIMG(Image meGustaImagenAdminIMG) {
		this.meGustaImagenAdminIMG = meGustaImagenAdminIMG;
	}

	public Button getMeGusta_UR_BT() {
		return meGusta_UR_BT;
	}

	public void setMeGusta_UR_BT(Button meGusta_UR_BT) {
		this.meGusta_UR_BT = meGusta_UR_BT;
	}

	public Label getNumMG() {
		return numMG;
	}

	public void setNumMG(Label numMG) {
		this.numMG = numMG;
	}

}