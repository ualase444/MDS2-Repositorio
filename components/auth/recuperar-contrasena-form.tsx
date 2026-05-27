"use client";

import { useState } from "react";
import { Mail, AlertCircle, CheckCircle } from "lucide-react";

interface RecuperarContrasenaFormProps {
  onVolver: () => void;
}

export function RecuperarContrasenaForm({
  onVolver,
}: RecuperarContrasenaFormProps) {
  const [email, setEmail] = useState("");
  const [enviado, setEnviado] = useState(false);
  const [error, setError] = useState(false);
  const [isLoading, setIsLoading] = useState(false);

  const validarEmail = (email: string): boolean => {
    const regex = /^[a-z0-9._-]+@[a-z0-9-.]+\.[a-zA-Z]{2,}$/;
    return regex.test(email);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError(false);

    if (!validarEmail(email)) {
      setError(true);
      return;
    }

    setIsLoading(true);

    // Simular envio de correo
    await new Promise((resolve) => setTimeout(resolve, 1000));

    setIsLoading(false);
    setEnviado(true);
  };

  if (enviado) {
    return (
      <div className="w-full max-w-md mx-auto">
        <div className="bg-[var(--card)] border border-[var(--border)] rounded-2xl p-8 shadow-lg text-center">
          <div className="w-16 h-16 mx-auto mb-4 rounded-full bg-green-100 flex items-center justify-center">
            <CheckCircle className="h-8 w-8 text-green-600" />
          </div>
          <h2 className="text-2xl font-bold mb-4 text-[var(--foreground)]">
            Correo Enviado
          </h2>
          <p className="text-[var(--muted-foreground)] mb-6">
            Hemos enviado un enlace de recuperacion a{" "}
            <span className="font-semibold text-[var(--foreground)]">
              {email}
            </span>
          </p>
          <p className="text-sm text-[var(--muted-foreground)] mb-6">
            Revisa tu bandeja de entrada y sigue las instrucciones para
            restablecer tu contrasena.
          </p>
          <button onClick={onVolver} className="btn btn-primary w-full py-3">
            Volver al inicio de sesion
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="w-full max-w-md mx-auto">
      <div className="bg-[var(--card)] border border-[var(--border)] rounded-2xl p-8 shadow-lg">
        <h2 className="text-2xl font-bold text-center mb-4 text-[var(--foreground)]">
          Recuperar Contrasena
        </h2>
        <p className="text-center text-[var(--muted-foreground)] mb-6">
          Ingresa tu correo electronico y te enviaremos un enlace para
          restablecer tu contrasena.
        </p>

        <form onSubmit={handleSubmit} className="space-y-5">
          <div className="relative">
            <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <Mail className="h-5 w-5 text-[var(--muted-foreground)]" />
            </div>
            <input
              type="email"
              placeholder="Correo Electronico"
              value={email}
              onChange={(e) => {
                setEmail(e.target.value);
                setError(false);
              }}
              className="input pl-10"
              required
            />
          </div>

          {error && (
            <div className="flex items-center gap-2 p-3 bg-red-50 border border-red-200 rounded-lg">
              <AlertCircle className="h-5 w-5 text-[var(--destructive)]" />
              <span className="text-sm text-[var(--destructive)]">
                Por favor, ingresa un correo valido
              </span>
            </div>
          )}

          <button
            type="submit"
            disabled={isLoading}
            className="btn btn-primary w-full py-3"
          >
            {isLoading ? "Enviando..." : "Enviar enlace de recuperacion"}
          </button>

          <button
            type="button"
            onClick={onVolver}
            className="btn btn-secondary w-full"
          >
            Cancelar
          </button>
        </form>
      </div>
    </div>
  );
}
