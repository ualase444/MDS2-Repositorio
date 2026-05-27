"use client";

import Link from "next/link";
import { MessageCircle, Repeat2, Heart } from "lucide-react";
import type { Tweet } from "@/lib/types";

interface TweetItemProps {
  tweet: Tweet;
  onVerTweet?: (tweet: Tweet) => void;
  onVerPerfil?: (userId: number) => void;
}

export function TweetItem({ tweet, onVerTweet, onVerPerfil }: TweetItemProps) {
  const formatearFecha = (fecha: Date): string => {
    const ahora = new Date();
    const diff = ahora.getTime() - fecha.getTime();
    const minutos = Math.floor(diff / 60000);
    const horas = Math.floor(diff / 3600000);
    const dias = Math.floor(diff / 86400000);

    if (minutos < 1) return "Ahora";
    if (minutos < 60) return `${minutos}m`;
    if (horas < 24) return `${horas}h`;
    if (dias < 7) return `${dias}d`;
    return fecha.toLocaleDateString("es-ES", {
      day: "numeric",
      month: "short",
    });
  };

  const renderContenido = (contenido: string) => {
    const partes = contenido.split(/(\s+)/);
    return partes.map((parte, index) => {
      if (parte.startsWith("#")) {
        return (
          <Link
            key={index}
            href={`/hashtag/${parte.slice(1)}`}
            className="text-[var(--primary)] hover:underline"
          >
            {parte}
          </Link>
        );
      }
      if (parte.startsWith("@")) {
        return (
          <span
            key={index}
            className="text-[var(--primary)] hover:underline cursor-pointer"
          >
            {parte}
          </span>
        );
      }
      return parte;
    });
  };

  return (
    <article className="tweet-card cursor-pointer" onClick={() => onVerTweet?.(tweet)}>
      <div className="flex gap-3">
        {/* Avatar */}
        <button
          onClick={(e) => {
            e.stopPropagation();
            onVerPerfil?.(tweet.autor.id);
          }}
          className="flex-shrink-0"
        >
          <img
            src={tweet.autor.fotoPerfilURL}
            alt={tweet.autor.nick}
            className="avatar"
          />
        </button>

        {/* Contenido */}
        <div className="flex-1 min-w-0">
          {/* Header del tweet */}
          <div className="flex items-center gap-2 flex-wrap">
            <button
              onClick={(e) => {
                e.stopPropagation();
                onVerPerfil?.(tweet.autor.id);
              }}
              className="font-semibold text-[var(--foreground)] hover:underline"
            >
              {tweet.autor.nick}
            </button>
            <span className="text-[var(--muted-foreground)]">·</span>
            <span className="text-[var(--muted-foreground)] text-sm">
              {formatearFecha(tweet.fechaPublicacion)}
            </span>
          </div>

          {/* Texto del tweet */}
          <p className="mt-1 text-[var(--foreground)] whitespace-pre-wrap break-words">
            {renderContenido(tweet.contenido)}
          </p>

          {/* Documento adjunto */}
          {tweet.documentoURL && (
            <div className="mt-3 rounded-xl overflow-hidden border border-[var(--border)]">
              {tweet.tipoDocumento === "VIDEO" ? (
                <iframe
                  src={tweet.documentoURL}
                  className="w-full aspect-video"
                  allowFullScreen
                />
              ) : (
                <img
                  src={tweet.documentoURL}
                  alt="Imagen del tweet"
                  className="w-full max-h-96 object-cover"
                />
              )}
            </div>
          )}

          {/* Tweet citado (retweet con cita) */}
          {tweet.esRetweet && tweet.tweetOriginal && (
            <div className="mt-3 p-3 rounded-xl border border-[var(--border)] bg-[var(--secondary)]">
              <div className="flex items-center gap-2 mb-2">
                <img
                  src={tweet.tweetOriginal.autor.fotoPerfilURL}
                  alt={tweet.tweetOriginal.autor.nick}
                  className="avatar-sm"
                />
                <span className="font-semibold text-sm">
                  {tweet.tweetOriginal.autor.nick}
                </span>
              </div>
              <p className="text-sm text-[var(--foreground)]">
                {renderContenido(tweet.tweetOriginal.contenido)}
              </p>
            </div>
          )}

          {/* Acciones */}
          <div className="flex items-center gap-6 mt-3">
            <button
              onClick={(e) => e.stopPropagation()}
              className="flex items-center gap-2 text-[var(--muted-foreground)] hover:text-[var(--primary)] transition-colors group"
            >
              <div className="p-2 rounded-full group-hover:bg-[var(--primary)]/10">
                <MessageCircle className="h-5 w-5" />
              </div>
              <span className="text-sm">{tweet.numComentarios}</span>
            </button>

            <button
              onClick={(e) => e.stopPropagation()}
              className="flex items-center gap-2 text-[var(--muted-foreground)] hover:text-green-500 transition-colors group"
            >
              <div className="p-2 rounded-full group-hover:bg-green-500/10">
                <Repeat2 className="h-5 w-5" />
              </div>
              <span className="text-sm">{tweet.numRetweets}</span>
            </button>

            <button
              onClick={(e) => e.stopPropagation()}
              className="flex items-center gap-2 text-[var(--muted-foreground)] hover:text-red-500 transition-colors group"
            >
              <div className="p-2 rounded-full group-hover:bg-red-500/10">
                <Heart className="h-5 w-5" />
              </div>
              <span className="text-sm">{tweet.numMeGusta}</span>
            </button>
          </div>
        </div>
      </div>
    </article>
  );
}
