package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.PasswordField;

@Tag("vista-modificarperfil")
@JsModule("./views/vista-modificarperfil.ts")
public class VistaModificarperfil extends LitTemplate {

    @Id("nick_TF")
	private TextField nick_TF;
	@Id("descripcion_TF")
	private TextField descripcion_TF;
	@Id("fotoDePerfilURL_TF")
	private TextField fotoDePerfilURL_TF;
	@Id("imagenDeFondoURL_TF")
	private TextField imagenDeFondoURL_TF;
	@Id("email_TF")
	private TextField email_TF;
	@Id("fotoDePerfil_IMG")
	private Image fotoDePerfil_IMG;
	@Id("imagenDeFondo_IMG")
	private Image imagenDeFondo_IMG;
	@Id("guardarCambios_BT")
	private Button guardarCambios_BT;
	@Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("repetirContrasenaPF")
	private PasswordField repetirContrasenaPF;
	@Id("contrasenaPF")
	private PasswordField contrasenaPF;
	@Id("errorRelleneTodosLosCampos_LY")
	private HorizontalLayout errorRelleneTodosLosCampos_LY;
	@Id("errorLasContrasenasNoCoinciden_LY")
	private HorizontalLayout errorLasContrasenasNoCoinciden_LY;
	@Id("errorFormatoContrasena_LY")
	private HorizontalLayout errorFormatoContrasena_LY;

	public VistaModificarperfil() {
        // You can initialise any data required for the connected UI components here.
    }

	public TextField getNick_TF() {
		return nick_TF;
	}

	public void setNick_TF(TextField nick_TF) {
		this.nick_TF = nick_TF;
	}

	public TextField getDescripcion_TF() {
		return descripcion_TF;
	}

	public void setDescripcion_TF(TextField descripcion_TF) {
		this.descripcion_TF = descripcion_TF;
	}

	public TextField getFotoDePerfilURL_TF() {
		return fotoDePerfilURL_TF;
	}

	public void setFotoDePerfilURL_TF(TextField fotoDePerfilURL_TF) {
		this.fotoDePerfilURL_TF = fotoDePerfilURL_TF;
	}

	public TextField getImagenDeFondoURL_TF() {
		return imagenDeFondoURL_TF;
	}

	public void setImagenDeFondoURL_TF(TextField imagenDeFondoURL_TF) {
		this.imagenDeFondoURL_TF = imagenDeFondoURL_TF;
	}

	public TextField getEmail_TF() {
		return email_TF;
	}

	public void setEmail_TF(TextField email_TF) {
		this.email_TF = email_TF;
	}

	public PasswordField getRepetirContrasenaPF() {
		return repetirContrasenaPF;
	}

	public void setRepetirContrasenaPF(PasswordField repetirContrasenaPF) {
		this.repetirContrasenaPF = repetirContrasenaPF;
	}

	public PasswordField getContrasenaPF() {
		return contrasenaPF;
	}

	public void setContrasenaPF(PasswordField contrasenaPF) {
		this.contrasenaPF = contrasenaPF;
	}

	public Image getFotoDePerfil_IMG() {
		return fotoDePerfil_IMG;
	}

	public void setFotoDePerfil_IMG(Image fotoDePerfil_IMG) {
		this.fotoDePerfil_IMG = fotoDePerfil_IMG;
	}

	public Image getImagenDeFondo_IMG() {
		return imagenDeFondo_IMG;
	}

	public void setImagenDeFondo_IMG(Image imagenDeFondo_IMG) {
		this.imagenDeFondo_IMG = imagenDeFondo_IMG;
	}

	public Button getGuardarCambios_BT() {
		return guardarCambios_BT;
	}

	public void setGuardarCambios_BT(Button guardarCambios_BT) {
		this.guardarCambios_BT = guardarCambios_BT;
	}

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public HorizontalLayout getErrorRelleneTodosLosCampos_LY() {
		return errorRelleneTodosLosCampos_LY;
	}

	public void setErrorRelleneTodosLosCampos_LY(HorizontalLayout errorRelleneTodosLosCampos_LY) {
		this.errorRelleneTodosLosCampos_LY = errorRelleneTodosLosCampos_LY;
	}

	public HorizontalLayout getErrorLasContrasenasNoCoinciden_LY() {
		return errorLasContrasenasNoCoinciden_LY;
	}

	public void setErrorLasContrasenasNoCoinciden_LY(HorizontalLayout errorLasContrasenasNoCoinciden_LY) {
		this.errorLasContrasenasNoCoinciden_LY = errorLasContrasenasNoCoinciden_LY;
	}

	public HorizontalLayout getErrorFormatoContrasena_LY() {
		return errorFormatoContrasena_LY;
	}

	public void setErrorFormatoContrasena_LY(HorizontalLayout errorFormatoContrasena_LY) {
		this.errorFormatoContrasena_LY = errorFormatoContrasena_LY;
	}
	
}