"use client";

import { Home } from "lucide-react";

interface HeaderProps {
  onIniciarSesion: () => void;
  onRegistrarse: () => void;
  onInicio: () => void;
}

/**
 * Componente Header - Migrado de Encabezado_Usuario_No_Registrado.java
 * 
 * Este componente replica la funcionalidad del encabezado Vaadin original
 * que contenia botones para: Inicio, Iniciar Sesion y Registrarse
 */
export function Header({ onIniciarSesion, onRegistrarse, onInicio }: HeaderProps) {
  return (
    <header className="header" role="banner">
      <div className="header-left">
        <button
          className="home-button"
          onClick={onInicio}
          aria-label="Ir al inicio"
          title="Inicio"
        >
          <Home />
        </button>
      </div>

      <div className="header-right">
        <button
          className="btn btn-outline"
          onClick={onIniciarSesion}
        >
          Iniciar Sesion
        </button>
        <button
          className="btn btn-outline"
          onClick={onRegistrarse}
        >
          Registrarse
        </button>
      </div>
    </header>
  );
}
