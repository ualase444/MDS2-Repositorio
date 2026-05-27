"use client";

import { ReactNode } from "react";
import { Header } from "./header";

interface MainLayoutProps {
  children: ReactNode;
  onIniciarSesion?: () => void;
  onRegistrarse?: () => void;
}

export function MainLayout({
  children,
  onIniciarSesion,
  onRegistrarse,
}: MainLayoutProps) {
  return (
    <div className="min-h-screen flex flex-col">
      <Header
        onIniciarSesion={onIniciarSesion}
        onRegistrarse={onRegistrarse}
      />
      <main className="flex-1">{children}</main>
    </div>
  );
}
