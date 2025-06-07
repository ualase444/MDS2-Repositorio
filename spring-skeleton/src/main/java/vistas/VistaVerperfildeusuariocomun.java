package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.IronIcon;

@Tag("vista-verperfildeusuariocomun")
@JsModule("./views/vista-verperfildeusuariocomun.ts")
public class VistaVerperfildeusuariocomun extends LitTemplate {

    @Id("encabezadoContent")
	private HorizontalLayout encabezadoContent;
	@Id("nick_LB")
	private Label nick_LB;
	@Id("descripcion_LB")
	private Label descripcion_LB;
	@Id("fechaRegistro_LB")
	private Label fechaRegistro_LB;
	@Id("numSeguidores_LB")
	private Label numSeguidores_LB;
	@Id("numSeguidos_LB")
	private Label numSeguidos_LB;
	@Id("seguirUsuario_BT")
	private Button seguirUsuario_BT;
	@Id("eliminarPerfil_BT")
	private Button eliminarPerfil_BT;
	@Id("modificarPerfil_BT")
	private Button modificarPerfil_BT;
	@Id("eliminarUsuario_BT")
	private Button eliminarUsuario_BT;
	@Id("banearUsuario_BT")
	private Button banearUsuario_BT;
	@Id("bloquearUsuario_NR_BT")
	private Button bloquearUsuario_NR_BT;
	@Id("seguirUsuario_NR_BT")
	private Button seguirUsuario_NR_BT;
	@Id("bloquearUsuario_BT")
	private Button bloquearUsuario_BT;
	@Id("tweets_BT")
	private Button tweets_BT;
	@Id("tweetsMeGusta_BT")
	private Button tweetsMeGusta_BT;
	@Id("listadoUsuariosContent")
	private Element listadoUsuariosContent;
	@Id("menciones_BT")
	private Button menciones_BT;
	@Id("seguimiento_BT")
	private Button seguimiento_BT;
	@Id("retweets_BT")
	private Button retweets_BT;
	@Id("notificacionesContent")
	private Element notificacionesContent;
	@Id("listadoTweetsContent")
	private Element listadoTweetsContent;
	@Id("seguidoresTexto_LB")
	private Label seguidoresTexto_LB;
	@Id("seguidosTexto_LB")
	private Label seguidosTexto_LB;
	@Id("contenidoListados_LAYOUT")
	private Element contenidoListados_LAYOUT;
	@Id("notificacionesTexto_H3")
	private H3 notificacionesTexto_H3;
	@Id("publicarTweet_LY")
	private HorizontalLayout publicarTweet_LY;
	@Id("publicarTweet_BT")
	private Button publicarTweet_BT;
	@Id("listadoUsuariosTexto_H3")
	private H3 listadoUsuariosTexto_H3;
	@Id("imagenDeFondo_LY")
	private HorizontalLayout imagenDeFondo_LY;
	@Id("fotoDePerfil_LY")
	private HorizontalLayout fotoDePerfil_LY;
	@Id("mensajeBloqueado_LY")
	private Element mensajeBloqueado_LY;
	
	public VistaVerperfildeusuariocomun() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getEncabezadoContent() {
		return encabezadoContent;
	}

	public void setEncabezadoContent(HorizontalLayout encabezadoContent) {
		this.encabezadoContent = encabezadoContent;
	}

	public HorizontalLayout getImagenDeFondo_LY() {
		return imagenDeFondo_LY;
	}

	public void setImagenDeFondo_LY(HorizontalLayout imagenDeFondo_LY) {
		this.imagenDeFondo_LY = imagenDeFondo_LY;
	}

	public HorizontalLayout getFotoDePerfil_LY() {
		return fotoDePerfil_LY;
	}

	public void setFotoDePerfil_LY(HorizontalLayout fotoDePerfil_LY) {
		this.fotoDePerfil_LY = fotoDePerfil_LY;
	}

	public Label getNick_LB() {
		return nick_LB;
	}

	public void setNick_LB(Label nick_LB) {
		this.nick_LB = nick_LB;
	}

	public Label getDescripcion_LB() {
		return descripcion_LB;
	}

	public void setDescripcion_LB(Label descripcion_LB) {
		this.descripcion_LB = descripcion_LB;
	}

	public Label getFechaRegistro_LB() {
		return fechaRegistro_LB;
	}

	public void setFechaRegistro_LB(Label fechaRegistro_LB) {
		this.fechaRegistro_LB = fechaRegistro_LB;
	}

	public Label getNumSeguidores_LB() {
		return numSeguidores_LB;
	}

	public void setNumSeguidores_LB(Label numSeguidores_LB) {
		this.numSeguidores_LB = numSeguidores_LB;
	}

	public Label getNumSeguidos_LB() {
		return numSeguidos_LB;
	}

	public void setNumSeguidos_LB(Label numSeguidos_LB) {
		this.numSeguidos_LB = numSeguidos_LB;
	}

	public Button getSeguirUsuario_BT() {
		return seguirUsuario_BT;
	}

	public void setSeguirUsuario_BT(Button seguirUsuario_BT) {
		this.seguirUsuario_BT = seguirUsuario_BT;
	}

	public Button getEliminarPerfil_BT() {
		return eliminarPerfil_BT;
	}

	public void setEliminarPerfil_BT(Button eliminarPerfil_BT) {
		this.eliminarPerfil_BT = eliminarPerfil_BT;
	}

	public Button getModificarPerfil_BT() {
		return modificarPerfil_BT;
	}

	public void setModificarPerfil_BT(Button modificarPerfil_BT) {
		this.modificarPerfil_BT = modificarPerfil_BT;
	}

	public Button getEliminarUsuario_BT() {
		return eliminarUsuario_BT;
	}

	public void setEliminarUsuario_BT(Button eliminarUsuario_BT) {
		this.eliminarUsuario_BT = eliminarUsuario_BT;
	}

	public Button getBanearUsuario_BT() {
		return banearUsuario_BT;
	}

	public void setBanearUsuario_BT(Button banearUsuario_BT) {
		this.banearUsuario_BT = banearUsuario_BT;
	}

	public Button getBloquearUsuario_NR_BT() {
		return bloquearUsuario_NR_BT;
	}

	public void setBloquearUsuario_NR_BT(Button bloquearUsuario_NR_BT) {
		this.bloquearUsuario_NR_BT = bloquearUsuario_NR_BT;
	}

	public Button getSeguirUsuario_NR_BT() {
		return seguirUsuario_NR_BT;
	}

	public void setSeguirUsuario_NR_BT(Button seguirUsuario_NR_BT) {
		this.seguirUsuario_NR_BT = seguirUsuario_NR_BT;
	}

	public Button getBloquearUsuario_BT() {
		return bloquearUsuario_BT;
	}

	public void setBloquearUsuario_BT(Button bloquearUsuario_BT) {
		this.bloquearUsuario_BT = bloquearUsuario_BT;
	}

	public Button getTweets_BT() {
		return tweets_BT;
	}

	public void setTweets_BT(Button tweets_BT) {
		this.tweets_BT = tweets_BT;
	}

	public Button getTweetsMeGusta_BT() {
		return tweetsMeGusta_BT;
	}

	public void setTweetsMeGusta_BT(Button tweetsMeGusta_BT) {
		this.tweetsMeGusta_BT = tweetsMeGusta_BT;
	}

	public Element getListadoUsuariosContent() {
		return listadoUsuariosContent;
	}

	public void setListadoUsuariosContent(Element listadoUsuariosContent) {
		this.listadoUsuariosContent = listadoUsuariosContent;
	}

	public Button getMenciones_BT() {
		return menciones_BT;
	}

	public void setMenciones_BT(Button menciones_BT) {
		this.menciones_BT = menciones_BT;
	}

	public Button getSeguimiento_BT() {
		return seguimiento_BT;
	}

	public void setSeguimiento_BT(Button seguimiento_BT) {
		this.seguimiento_BT = seguimiento_BT;
	}

	public Button getRetweets_BT() {
		return retweets_BT;
	}

	public void setRetweets_BT(Button retweets_BT) {
		this.retweets_BT = retweets_BT;
	}

	public Element getNotificacionesContent() {
		return notificacionesContent;
	}

	public void setNotificacionesContent(Element notificacionesContent) {
		this.notificacionesContent = notificacionesContent;
	}

	public Element getListadoTweetsContent() {
		return listadoTweetsContent;
	}

	public void setListadoTweetsContent(Element listadoTweetsContent) {
		this.listadoTweetsContent = listadoTweetsContent;
	}

	public Label getSeguidoresTexto_LB() {
		return seguidoresTexto_LB;
	}

	public void setSeguidoresTexto_LB(Label seguidoresTexto_LB) {
		this.seguidoresTexto_LB = seguidoresTexto_LB;
	}

	public Label getSeguidosTexto_LB() {
		return seguidosTexto_LB;
	}

	public void setSeguidosTexto_LB(Label seguidosTexto_LB) {
		this.seguidosTexto_LB = seguidosTexto_LB;
	}

	public Element getContenidoListados_LAYOUT() {
		return contenidoListados_LAYOUT;
	}

	public void setContenidoListados_LAYOUT(Element contenidoListados_LAYOUT) {
		this.contenidoListados_LAYOUT = contenidoListados_LAYOUT;
	}

	public H3 getNotificacionesTexto_H3() {
		return notificacionesTexto_H3;
	}

	public void setNotificacionesTexto_H3(H3 notificacionesTexto_H3) {
		this.notificacionesTexto_H3 = notificacionesTexto_H3;
	}

	public HorizontalLayout getPublicarTweet_LY() {
		return publicarTweet_LY;
	}

	public void setPublicarTweet_LY(HorizontalLayout publicarTweet_LY) {
		this.publicarTweet_LY = publicarTweet_LY;
	}

	public Button getPublicarTweet_BT() {
		return publicarTweet_BT;
	}

	public void setPublicarTweet_BT(Button publicarTweet_BT) {
		this.publicarTweet_BT = publicarTweet_BT;
	}

	public H3 getListadoUsuariosTexto_H3() {
		return listadoUsuariosTexto_H3;
	}

	public void setListadoUsuariosTexto_H3(H3 listadoUsuariosTexto_H3) {
		this.listadoUsuariosTexto_H3 = listadoUsuariosTexto_H3;
	}

	public Element getMensajeBloqueado_LY() {
		return mensajeBloqueado_LY;
	}

	public void setMensajeBloqueado_LY(Element mensajeBloqueado_LY) {
		this.mensajeBloqueado_LY = mensajeBloqueado_LY;
	}

}