"use client";

import { useState } from "react";
import { useAuth } from "@/lib/auth-context";
import { ImageIcon, X } from "lucide-react";

interface PublicarTweetFormProps {
  onPublicar?: (contenido: string, documentoURL?: string) => void;
}

export function PublicarTweetForm({ onPublicar }: PublicarTweetFormProps) {
  const { usuario } = useAuth();
  const [contenido, setContenido] = useState("");
  const [documentoURL, setDocumentoURL] = useState("");
  const [mostrarURL, setMostrarURL] = useState(false);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (!contenido.trim() && !documentoURL.trim()) return;

    onPublicar?.(contenido, documentoURL || undefined);
    setContenido("");
    setDocumentoURL("");
    setMostrarURL(false);
  };

  const caracteresRestantes = 280 - contenido.length;

  return (
    <div className="border-b border-[var(--border)] p-4">
      <form onSubmit={handleSubmit}>
        <div className="flex gap-3">
          {/* Avatar */}
          <img
            src={usuario?.fotoPerfilURL || "https://api.dicebear.com/7.x/avataaars/svg?seed=default"}
            alt={usuario?.nick || "Usuario"}
            className="avatar flex-shrink-0"
          />

          {/* Contenido */}
          <div className="flex-1">
            <textarea
              placeholder="¿Que te cuentas?"
              value={contenido}
              onChange={(e) => setContenido(e.target.value)}
              className="w-full min-h-[100px] p-2 bg-transparent text-[var(--foreground)] placeholder:text-[var(--muted-foreground)] resize-none focus:outline-none text-lg"
              maxLength={280}
            />

            {/* URL de imagen/video */}
            {mostrarURL && (
              <div className="flex items-center gap-2 mb-3">
                <input
                  type="url"
                  placeholder="URL de Imagen o Video"
                  value={documentoURL}
                  onChange={(e) => setDocumentoURL(e.target.value)}
                  className="input flex-1"
                />
                <button
                  type="button"
                  onClick={() => {
                    setMostrarURL(false);
                    setDocumentoURL("");
                  }}
                  className="p-2 rounded-full hover:bg-[var(--accent)]"
                >
                  <X className="h-5 w-5 text-[var(--muted-foreground)]" />
                </button>
              </div>
            )}

            {/* Vista previa de la imagen */}
            {documentoURL && (
              <div className="mb-3 rounded-xl overflow-hidden border border-[var(--border)]">
                <img
                  src={documentoURL}
                  alt="Vista previa"
                  className="w-full max-h-64 object-cover"
                  onError={(e) => {
                    (e.target as HTMLImageElement).style.display = "none";
                  }}
                />
              </div>
            )}

            {/* Acciones */}
            <div className="flex items-center justify-between pt-3 border-t border-[var(--border)]">
              <div className="flex items-center gap-2">
                <button
                  type="button"
                  onClick={() => setMostrarURL(!mostrarURL)}
                  className="p-2 rounded-full hover:bg-[var(--primary)]/10 text-[var(--primary)]"
                  aria-label="Agregar imagen"
                >
                  <ImageIcon className="h-5 w-5" />
                </button>
              </div>

              <div className="flex items-center gap-3">
                <span
                  className={`text-sm ${
                    caracteresRestantes < 0
                      ? "text-[var(--destructive)]"
                      : caracteresRestantes < 20
                      ? "text-yellow-500"
                      : "text-[var(--muted-foreground)]"
                  }`}
                >
                  {caracteresRestantes}
                </span>
                <button
                  type="submit"
                  disabled={
                    (!contenido.trim() && !documentoURL.trim()) ||
                    caracteresRestantes < 0
                  }
                  className="btn btn-primary disabled:opacity-50 disabled:cursor-not-allowed"
                >
                  Publicar
                </button>
              </div>
            </div>
          </div>
        </div>
      </form>
    </div>
  );
}
