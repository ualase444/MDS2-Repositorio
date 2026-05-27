"use client";

import Link from "next/link";
import { useAuth } from "@/lib/auth-context";
import { Home, LogOut, UserCircle } from "lucide-react";

interface HeaderProps {
  onIniciarSesion?: () => void;
  onRegistrarse?: () => void;
}

export function Header({ onIniciarSesion, onRegistrarse }: HeaderProps) {
  const { usuario, tipoUsuario, logout } = useAuth();

  return (
    <header className="sticky top-0 z-50 w-full border-b border-[var(--border)] bg-[var(--background)]/95 backdrop-blur supports-[backdrop-filter]:bg-[var(--background)]/60">
      <div className="container mx-auto flex h-16 items-center justify-between px-4">
        {/* Navegacion izquierda */}
        <div className="flex items-center gap-4">
          {tipoUsuario === "NO_REGISTRADO" ? (
            <Link
              href="/"
              className="flex items-center gap-2 p-2 rounded-full hover:bg-[var(--accent)] transition-colors"
              aria-label="Inicio"
            >
              <Home className="h-6 w-6 text-[var(--foreground)]" />
            </Link>
          ) : (
            <>
              <Link
                href="/feed"
                className="flex items-center gap-2 p-2 rounded-full hover:bg-[var(--accent)] transition-colors"
                aria-label="Inicio"
              >
                <Home className="h-6 w-6 text-[var(--foreground)]" />
              </Link>
              {tipoUsuario === "ADMIN" && (
                <Link
                  href="/admin"
                  className="text-sm font-medium text-[var(--muted-foreground)] hover:text-[var(--foreground)] transition-colors"
                >
                  Panel Admin
                </Link>
              )}
            </>
          )}
        </div>

        {/* Logo central */}
        <div className="absolute left-1/2 transform -translate-x-1/2">
          <Link href={tipoUsuario === "NO_REGISTRADO" ? "/" : "/feed"}>
            <h1 className="text-xl font-bold text-[var(--primary)]">
              TwitClone
            </h1>
          </Link>
        </div>

        {/* Navegacion derecha */}
        <div className="flex items-center gap-3">
          {tipoUsuario === "NO_REGISTRADO" ? (
            <>
              <button
                onClick={onIniciarSesion}
                className="btn btn-secondary"
              >
                Iniciar Sesion
              </button>
              <button
                onClick={onRegistrarse}
                className="btn btn-primary"
              >
                Registrarse
              </button>
            </>
          ) : (
            <>
              <Link
                href="/perfil"
                className="flex items-center gap-2 p-1 rounded-full hover:bg-[var(--accent)] transition-colors"
              >
                {usuario?.fotoPerfilURL ? (
                  <img
                    src={usuario.fotoPerfilURL}
                    alt={usuario.nick}
                    className="avatar"
                  />
                ) : (
                  <UserCircle className="h-10 w-10 text-[var(--muted-foreground)]" />
                )}
              </Link>
              <button
                onClick={logout}
                className="btn btn-secondary gap-2"
              >
                <LogOut className="h-4 w-4" />
                Cerrar Sesion
              </button>
            </>
          )}
        </div>
      </div>
    </header>
  );
}
