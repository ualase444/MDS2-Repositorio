"use client";

import { createContext, useContext, useState, ReactNode } from "react";
import type { Usuario, TipoUsuario, AuthState } from "./types";

interface AuthContextType extends AuthState {
  login: (nick: string, contrasena: string) => Promise<boolean>;
  logout: () => void;
  registrar: (datos: RegistroData) => Promise<boolean>;
}

export interface RegistroData {
  nick: string;
  descripcion: string;
  email: string;
  fotoPerfilURL: string;
  imagenFondoURL: string;
  contrasena: string;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

// Datos de prueba - simulan la base de datos
const usuariosDePrueba: (Usuario & { contrasena: string })[] = [
  {
    id: 1,
    nick: "usuario_demo",
    descripcion: "Cuenta de demostracion",
    email: "demo@ejemplo.com",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=demo",
    imagenFondoURL: "https://images.unsplash.com/photo-1557683316-973673baf926?w=800",
    fechaRegistro: new Date("2024-01-15"),
    seguidores: 150,
    seguidos: 75,
    contrasena: "Demo123!",
  },
  {
    id: 2,
    nick: "admin",
    descripcion: "Administrador del sistema",
    email: "admin@ejemplo.com",
    fotoPerfilURL: "https://api.dicebear.com/7.x/avataaars/svg?seed=admin",
    imagenFondoURL: "https://images.unsplash.com/photo-1579546929518-9e396f3cc809?w=800",
    fechaRegistro: new Date("2023-06-01"),
    seguidores: 500,
    seguidos: 25,
    contrasena: "Admin123!",
  },
];

export function AuthProvider({ children }: { children: ReactNode }) {
  const [authState, setAuthState] = useState<AuthState>({
    usuario: null,
    tipoUsuario: "NO_REGISTRADO",
    isLoading: false,
  });

  const login = async (nick: string, contrasena: string): Promise<boolean> => {
    setAuthState((prev) => ({ ...prev, isLoading: true }));

    // Simular delay de red
    await new Promise((resolve) => setTimeout(resolve, 500));

    const usuario = usuariosDePrueba.find(
      (u) => u.nick === nick && u.contrasena === contrasena
    );

    if (usuario) {
      const tipoUsuario: TipoUsuario = usuario.nick === "admin" ? "ADMIN" : "REGISTRADO";
      const { contrasena: _, ...usuarioSinContrasena } = usuario;
      setAuthState({
        usuario: usuarioSinContrasena,
        tipoUsuario,
        isLoading: false,
      });
      return true;
    }

    setAuthState((prev) => ({ ...prev, isLoading: false }));
    return false;
  };

  const logout = () => {
    setAuthState({
      usuario: null,
      tipoUsuario: "NO_REGISTRADO",
      isLoading: false,
    });
  };

  const registrar = async (datos: RegistroData): Promise<boolean> => {
    setAuthState((prev) => ({ ...prev, isLoading: true }));

    // Simular delay de red
    await new Promise((resolve) => setTimeout(resolve, 500));

    // Verificar si el email o nick ya existen
    const existe = usuariosDePrueba.find(
      (u) => u.email === datos.email || u.nick === datos.nick
    );

    if (existe) {
      setAuthState((prev) => ({ ...prev, isLoading: false }));
      return false;
    }

    // Crear nuevo usuario
    const nuevoUsuario: Usuario = {
      id: usuariosDePrueba.length + 1,
      nick: datos.nick,
      descripcion: datos.descripcion,
      email: datos.email,
      fotoPerfilURL: datos.fotoPerfilURL || "https://api.dicebear.com/7.x/avataaars/svg?seed=" + datos.nick,
      imagenFondoURL: datos.imagenFondoURL || "https://images.unsplash.com/photo-1557683316-973673baf926?w=800",
      fechaRegistro: new Date(),
      seguidores: 0,
      seguidos: 0,
    };

    usuariosDePrueba.push({ ...nuevoUsuario, contrasena: datos.contrasena });

    setAuthState({
      usuario: nuevoUsuario,
      tipoUsuario: "REGISTRADO",
      isLoading: false,
    });

    return true;
  };

  return (
    <AuthContext.Provider value={{ ...authState, login, logout, registrar }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error("useAuth debe usarse dentro de un AuthProvider");
  }
  return context;
}
