"use client";

import { useState } from "react";
import { useAuth, type RegistroData } from "@/lib/auth-context";
import { Lock, AlertCircle, User, Mail, FileText, Image as ImageIcon } from "lucide-react";

interface ModificarPerfilFormProps {
  onGuardar: (datos: Partial<RegistroData>) => void;
  onCancelar: () => void;
}

export function ModificarPerfilForm({
  onGuardar,
  onCancelar,
}: ModificarPerfilFormProps) {
  const { usuario } = useAuth();
  const [formData, setFormData] = useState({
    nick: usuario?.nick || "",
    descripcion: usuario?.descripcion || "",
    email: usuario?.email || "",
    fotoPerfilURL: usuario?.fotoPerfilURL || "",
    imagenFondoURL: usuario?.imagenFondoURL || "",
    contrasena: "",
  });
  const [repetirContrasena, setRepetirContrasena] = useState("");
  const [errores, setErrores] = useState({
    camposVacios: false,
    contrasenaFormato: false,
    contrasenaNoCoincide: false,
  });

  const validarContrasena = (contrasena: string): boolean => {
    if (!contrasena) return true; // Si no se cambia la contrasena, es valida
    const regex = /^(?=.*[A-Z])(?=.*[¡!¿?@#$%^_+=;`<>&]).{8,14}$/;
    return regex.test(contrasena);
  };

  const handleChange = (field: string, value: string) => {
    setFormData((prev) => ({ ...prev, [field]: value }));
    setErrores({
      camposVacios: false,
      contrasenaFormato: false,
      contrasenaNoCoincide: false,
    });
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();

    // Validar campos vacios (excepto contrasenas que son opcionales)
    if (
      !formData.nick.trim() ||
      !formData.descripcion.trim() ||
      !formData.email.trim() ||
      !formData.fotoPerfilURL.trim() ||
      !formData.imagenFondoURL.trim()
    ) {
      setErrores((prev) => ({ ...prev, camposVacios: true }));
      return;
    }

    // Validar formato de contrasena si se esta cambiando
    if (formData.contrasena && !validarContrasena(formData.contrasena)) {
      setErrores((prev) => ({ ...prev, contrasenaFormato: true }));
      return;
    }

    // Validar que las contrasenas coincidan
    if (formData.contrasena !== repetirContrasena) {
      setErrores((prev) => ({ ...prev, contrasenaNoCoincide: true }));
      return;
    }

    onGuardar(formData);
  };

  return (
    <div className="w-full max-w-4xl mx-auto p-6">
      <div className="bg-[var(--card)] border border-[var(--border)] rounded-2xl p-8 shadow-lg">
        <h1 className="text-3xl font-bold text-center mb-8 text-[var(--foreground)]">
          MODIFICAR PERFIL
        </h1>

        <form onSubmit={handleSubmit}>
          <div className="flex flex-col md:flex-row gap-8">
            {/* Columna izquierda - Campos */}
            <div className="flex-1 space-y-4">
              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <User className="h-5 w-5 text-[var(--muted-foreground)]" />
                </div>
                <input
                  type="text"
                  placeholder="Nick"
                  value={formData.nick}
                  onChange={(e) => handleChange("nick", e.target.value)}
                  className="input pl-10"
                />
              </div>

              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <FileText className="h-5 w-5 text-[var(--muted-foreground)]" />
                </div>
                <input
                  type="text"
                  placeholder="Descripcion"
                  value={formData.descripcion}
                  onChange={(e) => handleChange("descripcion", e.target.value)}
                  className="input pl-10"
                />
              </div>

              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <ImageIcon className="h-5 w-5 text-[var(--muted-foreground)]" />
                </div>
                <input
                  type="url"
                  placeholder="Foto de Perfil (URL)"
                  value={formData.fotoPerfilURL}
                  onChange={(e) => handleChange("fotoPerfilURL", e.target.value)}
                  className="input pl-10"
                />
              </div>

              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <ImageIcon className="h-5 w-5 text-[var(--muted-foreground)]" />
                </div>
                <input
                  type="url"
                  placeholder="Imagen de Fondo (URL)"
                  value={formData.imagenFondoURL}
                  onChange={(e) => handleChange("imagenFondoURL", e.target.value)}
                  className="input pl-10"
                />
              </div>

              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <Mail className="h-5 w-5 text-[var(--muted-foreground)]" />
                </div>
                <input
                  type="email"
                  placeholder="Correo Electronico"
                  value={formData.email}
                  onChange={(e) => handleChange("email", e.target.value)}
                  className="input pl-10"
                />
              </div>

              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <Lock className="h-5 w-5 text-[var(--muted-foreground)]" />
                </div>
                <input
                  type="password"
                  placeholder="Nueva Contrasena (opcional)"
                  value={formData.contrasena}
                  onChange={(e) => handleChange("contrasena", e.target.value)}
                  className="input pl-10"
                />
              </div>

              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <Lock className="h-5 w-5 text-[var(--muted-foreground)]" />
                </div>
                <input
                  type="password"
                  placeholder="Repetir Contrasena"
                  value={repetirContrasena}
                  onChange={(e) => setRepetirContrasena(e.target.value)}
                  className="input pl-10"
                />
              </div>

              {/* Errores */}
              <div className="space-y-2">
                {errores.camposVacios && (
                  <div className="flex items-center gap-2 p-3 bg-red-50 border border-red-200 rounded-lg">
                    <AlertCircle className="h-5 w-5 text-[var(--destructive)]" />
                    <span className="text-sm text-[var(--destructive)]">
                      Rellene todos los campos obligatorios
                    </span>
                  </div>
                )}
                {errores.contrasenaNoCoincide && (
                  <div className="flex items-center gap-2 p-3 bg-red-50 border border-red-200 rounded-lg">
                    <AlertCircle className="h-5 w-5 text-[var(--destructive)]" />
                    <span className="text-sm text-[var(--destructive)]">
                      Las contrasenas no coinciden
                    </span>
                  </div>
                )}
                {errores.contrasenaFormato && (
                  <div className="flex items-center gap-2 p-3 bg-red-50 border border-red-200 rounded-lg">
                    <AlertCircle className="h-5 w-5 text-[var(--destructive)]" />
                    <span className="text-sm text-[var(--destructive)]">
                      La contrasena debe tener de 8 a 14 caracteres, al menos una
                      mayuscula y un caracter especial
                    </span>
                  </div>
                )}
              </div>
            </div>

            {/* Columna derecha - Previsualizacion */}
            <div className="flex-1 flex flex-col items-center space-y-6">
              <div className="text-center">
                <div className="w-24 h-24 mx-auto rounded-full overflow-hidden bg-[var(--muted)] border-4 border-[var(--background)]">
                  <img
                    src={formData.fotoPerfilURL || "https://www.pngall.com/wp-content/uploads/5/Profile-PNG-Free-Image.png"}
                    alt="Vista previa perfil"
                    className="w-full h-full object-cover"
                    onError={(e) => {
                      (e.target as HTMLImageElement).src =
                        "https://www.pngall.com/wp-content/uploads/5/Profile-PNG-Free-Image.png";
                    }}
                  />
                </div>
                <p className="mt-2 text-sm text-[var(--muted-foreground)]">
                  Foto de Perfil
                </p>
              </div>

              <div className="text-center w-full">
                <div className="w-full h-32 rounded-lg overflow-hidden bg-[var(--muted)]">
                  <img
                    src={formData.imagenFondoURL || "https://icon-library.com/images/no-image-icon/no-image-icon-13.jpg"}
                    alt="Vista previa fondo"
                    className="w-full h-full object-cover"
                    onError={(e) => {
                      (e.target as HTMLImageElement).src =
                        "https://icon-library.com/images/no-image-icon/no-image-icon-13.jpg";
                    }}
                  />
                </div>
                <p className="mt-2 text-sm text-[var(--muted-foreground)]">
                  Imagen de fondo
                </p>
              </div>

              <div className="flex gap-4 w-full">
                <button
                  type="button"
                  onClick={onCancelar}
                  className="btn btn-secondary flex-1"
                >
                  Cancelar
                </button>
                <button type="submit" className="btn btn-primary flex-1">
                  Guardar Cambios
                </button>
              </div>
            </div>
          </div>
        </form>
      </div>
    </div>
  );
}
