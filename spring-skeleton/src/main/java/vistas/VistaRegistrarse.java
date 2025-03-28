package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.button.Button;

@Tag("vista-registrarse")
@JsModule("./views/vista-registrarse.ts")
public class VistaRegistrarse extends LitTemplate {

    @Id("nickTF")
	private TextField nickTF;
	@Id("descripcionTF")
	private TextField descripcionTF;
	@Id("URLFotoDePerfilTF")
	private TextField uRLFotoDePerfilTF;
	@Id("URLImagenDeFondoTF")
	private TextField uRLImagenDeFondoTF;
	@Id("emailTF")
	private TextField emailTF;
	@Id("contrasenaTF")
	private TextField contrasenaTF;
	@Id("repetirContrasenaTF")
	private TextField repetirContrasenaTF;
	@Id("fotoDePerfilIMG")
	private Image fotoDePerfilIMG;
	@Id("imagenDeFondoIMG")
	private Image imagenDeFondoIMG;
	@Id("cancelarBT")
	private Button cancelarBT;
	@Id("registrarseBT")
	private Button registrarseBT;

	public VistaRegistrarse() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getNickTF() {
		return nickTF;
	}

	public void setNickTF(TextField nickTF) {
		this.nickTF = nickTF;
	}

	public TextField getDescripcionTF() {
		return descripcionTF;
	}

	public void setDescripcionTF(TextField descripcionTF) {
		this.descripcionTF = descripcionTF;
	}

	public TextField getuRLFotoDePerfilTF() {
		return uRLFotoDePerfilTF;
	}

	public void setuRLFotoDePerfilTF(TextField uRLFotoDePerfilTF) {
		this.uRLFotoDePerfilTF = uRLFotoDePerfilTF;
	}

	public TextField getuRLImagenDeFondoTF() {
		return uRLImagenDeFondoTF;
	}

	public void setuRLImagenDeFondoTF(TextField uRLImagenDeFondoTF) {
		this.uRLImagenDeFondoTF = uRLImagenDeFondoTF;
	}

	public TextField getEmailTF() {
		return emailTF;
	}

	public void setEmailTF(TextField emailTF) {
		this.emailTF = emailTF;
	}

	public TextField getContrasenaTF() {
		return contrasenaTF;
	}

	public void setContrasenaTF(TextField contrasenaTF) {
		this.contrasenaTF = contrasenaTF;
	}

	public TextField getRepetirContrasenaTF() {
		return repetirContrasenaTF;
	}

	public void setRepetirContrasenaTF(TextField repetirContrasenaTF) {
		this.repetirContrasenaTF = repetirContrasenaTF;
	}

	public Image getFotoDePerfilIMG() {
		return fotoDePerfilIMG;
	}

	public void setFotoDePerfilIMG(Image fotoDePerfilIMG) {
		this.fotoDePerfilIMG = fotoDePerfilIMG;
	}

	public Image getImagenDeFondoIMG() {
		return imagenDeFondoIMG;
	}

	public void setImagenDeFondoIMG(Image imagenDeFondoIMG) {
		this.imagenDeFondoIMG = imagenDeFondoIMG;
	}

	public Button getCancelarBT() {
		return cancelarBT;
	}

	public void setCancelarBT(Button cancelarBT) {
		this.cancelarBT = cancelarBT;
	}

	public Button getRegistrarseBT() {
		return registrarseBT;
	}

	public void setRegistrarseBT(Button registrarseBT) {
		this.registrarseBT = registrarseBT;
	}
	
}