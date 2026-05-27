"use client";

import { useState } from "react";
import { useAuth } from "@/lib/auth-context";
import { Calendar, UserPlus, Ban, Trash2, Settings } from "lucide-react";
import { TweetList } from "@/components/tweets";
import type { Usuario, Tweet } from "@/lib/types";

interface PerfilUsuarioProps {
  usuario: Usuario;
  tweets: Tweet[];
  tweetsMeGusta: Tweet[];
  esMiPerfil?: boolean;
  loSigo?: boolean;
  meBloqueado?: boolean;
  loBloqueado?: boolean;
  esAdmin?: boolean;
  onSeguir?: () => void;
  onBloquear?: () => void;
  onBanear?: () => void;
  onEliminar?: () => void;
  onModificarPerfil?: () => void;
}

export function PerfilUsuario({
  usuario,
  tweets,
  tweetsMeGusta,
  esMiPerfil = false,
  loSigo = false,
  meBloqueado = false,
  loBloqueado = false,
  esAdmin = false,
  onSeguir,
  onBloquear,
  onBanear,
  onEliminar,
  onModificarPerfil,
}: PerfilUsuarioProps) {
  const [vistaActual, setVistaActual] = useState<"tweets" | "megusta">("tweets");
  const [vistaNotificaciones, setVistaNotificaciones] = useState<
    "menciones" | "seguimiento" | "retweets"
  >("menciones");

  const formatearFecha = (fecha: Date): string => {
    return fecha.toLocaleDateString("es-ES", {
      month: "long",
      year: "numeric",
    });
  };

  if (meBloqueado) {
    return (
      <div className="flex flex-col items-center justify-center min-h-[400px] p-8">
        <Ban className="h-16 w-16 text-[var(--muted-foreground)] mb-4" />
        <h2 className="text-2xl font-bold text-[var(--foreground)] mb-2">
          Este usuario te ha bloqueado
        </h2>
        <p className="text-[var(--muted-foreground)]">
          No puedes ver su perfil ni sus tweets
        </p>
      </div>
    );
  }

  return (
    <div className="flex flex-col lg:flex-row gap-6">
      {/* Columna izquierda - Perfil y tweets */}
      <div className="flex-1">
        {/* Imagen de fondo */}
        <div className="relative">
          <div className="h-48 w-full bg-[var(--muted)] overflow-hidden">
            {usuario.imagenFondoURL && (
              <img
                src={usuario.imagenFondoURL}
                alt="Fondo de perfil"
                className="w-full h-full object-cover"
              />
            )}
          </div>

          {/* Foto de perfil */}
          <div className="absolute -bottom-16 left-6">
            <img
              src={usuario.fotoPerfilURL}
              alt={usuario.nick}
              className="w-32 h-32 rounded-full border-4 border-[var(--background)] object-cover"
            />
          </div>
        </div>

        {/* Info del usuario */}
        <div className="mt-20 px-6">
          <div className="flex items-start justify-between flex-wrap gap-4">
            <div>
              <h1 className="text-2xl font-bold text-[var(--foreground)]">
                {usuario.nick}
              </h1>
              <p className="text-[var(--muted-foreground)] mt-1">
                {usuario.descripcion}
              </p>
              <div className="flex items-center gap-2 mt-2 text-[var(--muted-foreground)]">
                <Calendar className="h-4 w-4" />
                <span className="text-sm">
                  Se unio en {formatearFecha(usuario.fechaRegistro)}
                </span>
              </div>
            </div>

            {/* Botones de accion */}
            <div className="flex items-center gap-2 flex-wrap">
              {esMiPerfil ? (
                <>
                  <button onClick={onModificarPerfil} className="btn btn-secondary gap-2">
                    <Settings className="h-4 w-4" />
                    Modificar Perfil
                  </button>
                  <button onClick={onEliminar} className="btn btn-destructive gap-2">
                    <Trash2 className="h-4 w-4" />
                    Eliminar Perfil
                  </button>
                </>
              ) : (
                <>
                  {!loBloqueado && (
                    <button
                      onClick={onSeguir}
                      className={`btn gap-2 ${loSigo ? "btn-secondary" : "btn-primary"}`}
                    >
                      <UserPlus className="h-4 w-4" />
                      {loSigo ? "Dejar de seguir" : "Seguir Usuario"}
                    </button>
                  )}
                  <button onClick={onBloquear} className="btn btn-destructive gap-2">
                    <Ban className="h-4 w-4" />
                    {loBloqueado ? "Desbloquear" : "Bloquear Usuario"}
                  </button>
                  {esAdmin && (
                    <>
                      <button onClick={onBanear} className="btn btn-secondary gap-2">
                        Banear Usuario
                      </button>
                      <button onClick={onEliminar} className="btn btn-destructive gap-2">
                        Eliminar Usuario
                      </button>
                    </>
                  )}
                </>
              )}
            </div>
          </div>

          {/* Seguidores */}
          <div className="flex items-center gap-4 mt-4">
            <button className="hover:underline">
              <span className="font-bold text-[var(--foreground)]">
                {usuario.seguidores}
              </span>{" "}
              <span className="text-[var(--muted-foreground)]">Seguidores</span>
            </button>
            <button className="hover:underline">
              <span className="font-bold text-[var(--foreground)]">
                {usuario.seguidos}
              </span>{" "}
              <span className="text-[var(--muted-foreground)]">Seguidos</span>
            </button>
          </div>
        </div>

        {/* Tabs Tweets / Me gusta */}
        <div className="flex border-b border-[var(--border)] mt-6">
          <button
            onClick={() => setVistaActual("tweets")}
            className={`flex-1 py-4 text-sm font-semibold transition-colors relative ${
              vistaActual === "tweets"
                ? "text-[var(--foreground)]"
                : "text-[var(--muted-foreground)] hover:text-[var(--foreground)]"
            }`}
          >
            Tweets
            {vistaActual === "tweets" && (
              <div className="absolute bottom-0 left-1/2 -translate-x-1/2 w-16 h-1 bg-[var(--primary)] rounded-full" />
            )}
          </button>
          <button
            onClick={() => setVistaActual("megusta")}
            className={`flex-1 py-4 text-sm font-semibold transition-colors relative ${
              vistaActual === "megusta"
                ? "text-[var(--foreground)]"
                : "text-[var(--muted-foreground)] hover:text-[var(--foreground)]"
            }`}
          >
            Me gusta
            {vistaActual === "megusta" && (
              <div className="absolute bottom-0 left-1/2 -translate-x-1/2 w-16 h-1 bg-[var(--primary)] rounded-full" />
            )}
          </button>
        </div>

        {/* Lista de tweets */}
        <TweetList
          tweets={vistaActual === "tweets" ? tweets : tweetsMeGusta}
          titulo=""
        />
      </div>

      {/* Columna derecha - Notificaciones (solo para mi perfil) */}
      {esMiPerfil && (
        <div className="w-full lg:w-96 border-l border-[var(--border)]">
          <div className="sticky top-16 p-4">
            <h3 className="text-lg font-bold text-[var(--foreground)] mb-4 text-center">
              NOTIFICACIONES
            </h3>

            {/* Tabs de notificaciones */}
            <div className="flex gap-2 mb-4 flex-wrap">
              <button
                onClick={() => setVistaNotificaciones("menciones")}
                className={`btn text-sm ${
                  vistaNotificaciones === "menciones"
                    ? "btn-primary"
                    : "btn-secondary"
                }`}
              >
                Menciones
              </button>
              <button
                onClick={() => setVistaNotificaciones("seguimiento")}
                className={`btn text-sm ${
                  vistaNotificaciones === "seguimiento"
                    ? "btn-primary"
                    : "btn-secondary"
                }`}
              >
                Seguimiento
              </button>
              <button
                onClick={() => setVistaNotificaciones("retweets")}
                className={`btn text-sm ${
                  vistaNotificaciones === "retweets"
                    ? "btn-primary"
                    : "btn-secondary"
                }`}
              >
                Retweets
              </button>
            </div>

            {/* Lista de notificaciones (placeholder) */}
            <div className="space-y-3">
              <div className="p-3 bg-[var(--secondary)] rounded-lg">
                <p className="text-sm text-[var(--muted-foreground)]">
                  No tienes {vistaNotificaciones} nuevas
                </p>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
