"use client";

import Link from "next/link";
import { Hash, Users } from "lucide-react";
import type { Hashtag, Usuario } from "@/lib/types";

interface SidebarProps {
  hashtags: Hashtag[];
  usuarios: Usuario[];
  vistaActual: "hashtags" | "usuarios";
  onCambiarVista: (vista: "hashtags" | "usuarios") => void;
}

export function Sidebar({
  hashtags,
  usuarios,
  vistaActual,
  onCambiarVista,
}: SidebarProps) {
  return (
    <aside className="w-full">
      {/* Tabs */}
      <div className="flex border-b border-[var(--border)]">
        <button
          onClick={() => onCambiarVista("hashtags")}
          className={`flex-1 py-3 px-4 text-sm font-medium transition-colors relative ${
            vistaActual === "hashtags"
              ? "text-[var(--foreground)]"
              : "text-[var(--muted-foreground)] hover:text-[var(--foreground)]"
          }`}
        >
          Listado de Hashtags
          {vistaActual === "hashtags" && (
            <div className="absolute bottom-0 left-0 right-0 h-1 bg-[var(--primary)] rounded-full" />
          )}
        </button>
        <button
          onClick={() => onCambiarVista("usuarios")}
          className={`flex-1 py-3 px-4 text-sm font-medium transition-colors relative ${
            vistaActual === "usuarios"
              ? "text-[var(--foreground)]"
              : "text-[var(--muted-foreground)] hover:text-[var(--foreground)]"
          }`}
        >
          Listado de usuarios
          {vistaActual === "usuarios" && (
            <div className="absolute bottom-0 left-0 right-0 h-1 bg-[var(--primary)] rounded-full" />
          )}
        </button>
      </div>

      {/* Contenido */}
      <div className="p-4">
        {vistaActual === "hashtags" ? (
          <div className="space-y-2">
            {hashtags.map((hashtag) => (
              <Link
                key={hashtag.id}
                href={`/hashtag/${hashtag.nombre}`}
                className="flex items-center gap-3 p-3 rounded-lg hover:bg-[var(--accent)] transition-colors"
              >
                <div className="w-10 h-10 rounded-full bg-[var(--primary)]/10 flex items-center justify-center">
                  <Hash className="h-5 w-5 text-[var(--primary)]" />
                </div>
                <div className="flex-1 min-w-0">
                  <p className="font-semibold text-[var(--foreground)] truncate">
                    #{hashtag.nombre}
                  </p>
                  <p className="text-sm text-[var(--muted-foreground)]">
                    {hashtag.numTweets.toLocaleString()} tweets
                  </p>
                </div>
              </Link>
            ))}
          </div>
        ) : (
          <div className="space-y-2">
            {usuarios.map((usuario) => (
              <Link
                key={usuario.id}
                href={`/perfil/${usuario.id}`}
                className="flex items-center gap-3 p-3 rounded-lg hover:bg-[var(--accent)] transition-colors"
              >
                <img
                  src={usuario.fotoPerfilURL}
                  alt={usuario.nick}
                  className="avatar"
                />
                <div className="flex-1 min-w-0">
                  <p className="font-semibold text-[var(--foreground)] truncate">
                    {usuario.nick}
                  </p>
                  <p className="text-sm text-[var(--muted-foreground)] truncate">
                    {usuario.descripcion}
                  </p>
                </div>
                <button className="btn btn-secondary text-sm py-1 px-3">
                  Seguir
                </button>
              </Link>
            ))}
          </div>
        )}
      </div>
    </aside>
  );
}
