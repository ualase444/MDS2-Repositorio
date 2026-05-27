"use client";

import { useState } from "react";
import { useAuth } from "@/lib/auth-context";
import { User, Lock, AlertCircle } from "lucide-react";

interface LoginFormProps {
  onRegistrarse: () => void;
  onRecuperarContrasena: () => void;
  onCancelar: () => void;
  onExito: () => void;
}

export function LoginForm({
  onRegistrarse,
  onRecuperarContrasena,
  onCancelar,
  onExito,
}: LoginFormProps) {
  const { login, isLoading } = useAuth();
  const [nick, setNick] = useState("");
  const [contrasena, setContrasena] = useState("");
  const [recordarContrasena, setRecordarContrasena] = useState(false);
  const [error, setError] = useState(false);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError(false);

    const exito = await login(nick, contrasena);
    if (exito) {
      onExito();
    } else {
      setError(true);
    }
  };

  return (
    <div className="w-full max-w-md mx-auto">
      <div className="bg-[var(--card)] border border-[var(--border)] rounded-2xl p-8 shadow-lg">
        <h2 className="text-2xl font-bold text-center mb-8 text-[var(--foreground)]">
          INICIO DE SESION
        </h2>

        <form onSubmit={handleSubmit} className="space-y-5">
          {/* Campo Usuario */}
          <div className="relative">
            <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <User className="h-5 w-5 text-[var(--muted-foreground)]" />
            </div>
            <input
              type="text"
              placeholder="Nombre de Usuario"
              value={nick}
              onChange={(e) => setNick(e.target.value)}
              className="input pl-10"
              required
            />
          </div>

          {/* Campo Contrasena */}
          <div className="relative">
            <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <Lock className="h-5 w-5 text-[var(--muted-foreground)]" />
            </div>
            <input
              type="password"
              placeholder="Contrasena"
              value={contrasena}
              onChange={(e) => setContrasena(e.target.value)}
              className="input pl-10"
              required
            />
          </div>

          {/* Mensaje de error */}
          {error && (
            <div className="flex items-center gap-2 p-3 bg-red-50 border border-red-200 rounded-lg">
              <AlertCircle className="h-5 w-5 text-[var(--destructive)]" />
              <span className="text-sm text-[var(--destructive)]">
                Al menos una de las credenciales es incorrecta
              </span>
            </div>
          )}

          {/* Recordar contrasena */}
          <div className="flex items-center gap-2">
            <input
              type="checkbox"
              id="recordar"
              checked={recordarContrasena}
              onChange={(e) => setRecordarContrasena(e.target.checked)}
              className="w-4 h-4 rounded border-[var(--border)] text-[var(--primary)] focus:ring-[var(--primary)]"
            />
            <label
              htmlFor="recordar"
              className="text-sm text-[var(--muted-foreground)]"
            >
              Recordar Contrasena
            </label>
          </div>

          {/* Olvidaste contrasena */}
          <div className="text-center">
            <button
              type="button"
              onClick={onRecuperarContrasena}
              className="text-sm text-[var(--muted-foreground)] hover:text-[var(--primary)] transition-colors"
            >
              ¿Has olvidado la contrasena?
            </button>
          </div>

          {/* Boton Acceder */}
          <button
            type="submit"
            disabled={isLoading}
            className="btn btn-primary w-full py-3"
          >
            {isLoading ? "Accediendo..." : "Acceder"}
          </button>

          {/* Separador */}
          <div className="relative">
            <div className="absolute inset-0 flex items-center">
              <div className="w-full border-t border-[var(--border)]"></div>
            </div>
            <div className="relative flex justify-center text-sm">
              <span className="px-2 bg-[var(--card)] text-[var(--muted-foreground)]">
                OR
              </span>
            </div>
          </div>

          {/* Boton Google */}
          <button
            type="button"
            className="btn btn-secondary w-full py-3 gap-2"
            disabled
          >
            <img
              src="https://www.google.com/favicon.ico"
              alt="Google"
              className="w-5 h-5"
            />
            Iniciar Sesion con Google
          </button>

          {/* Registrarse */}
          <div className="flex items-center justify-center gap-2 pt-4">
            <span className="text-[var(--muted-foreground)]">
              ¿No tienes cuenta?
            </span>
            <button
              type="button"
              onClick={onRegistrarse}
              className="btn btn-secondary"
            >
              Registrate
            </button>
          </div>

          {/* Cancelar */}
          <button
            type="button"
            onClick={onCancelar}
            className="btn btn-secondary w-full"
          >
            Cancelar
          </button>
        </form>
      </div>
    </div>
  );
}
