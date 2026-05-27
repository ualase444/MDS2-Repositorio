"use client";

import { Users } from "lucide-react";
import { Usuario } from "@/lib/types";

interface UserListProps {
  usuarios: Usuario[];
  onUserClick: (usuario: Usuario) => void;
}

interface UserItemProps {
  usuario: Usuario;
  onClick: () => void;
}

/**
 * Componente UserItem - Migrado de Listado_de_Usuarios_item.java
 * 
 * Replica el item de usuario del proyecto Vaadin que mostraba:
 * - Foto de perfil (40x40px, circular)
 * - Boton con el nickname del usuario
 */
function UserItem({ usuario, onClick }: UserItemProps) {
  const avatarUrl = usuario.fotoPerfilURL || 
    `https://api.dicebear.com/7.x/avataaars/svg?seed=${usuario.nickname}`;

  return (
    <div className="list-item user-item">
      <button
        className="user-button"
        onClick={onClick}
        aria-label={`Ver perfil de ${usuario.nickname}`}
      >
        <img
          src={avatarUrl}
          alt={`Avatar de ${usuario.nickname}`}
          className="user-avatar"
          loading="lazy"
        />
        <div className="user-info">
          <span className="user-nickname">{usuario.nickname}</span>
          {usuario.descripcion && (
            <span className="user-description">{usuario.descripcion}</span>
          )}
        </div>
      </button>
    </div>
  );
}

/**
 * Componente UserList - Migrado de Listado_de_Usuarios.java
 * 
 * Lista de usuarios registrados. El componente Java original
 * usaba VistaListadodeusuarios como template base y cargaba
 * usuarios con Usuario.iUsuarioNoRegistrado.cargarUsuarios()
 */
export function UserList({ usuarios, onUserClick }: UserListProps) {
  if (usuarios.length === 0) {
    return (
      <div className="empty-state">
        <Users aria-hidden="true" />
        <p>No hay usuarios disponibles</p>
      </div>
    );
  }

  return (
    <div className="list-content" role="list" aria-label="Lista de usuarios">
      {usuarios.map((usuario) => (
        <UserItem
          key={usuario.id_usuario}
          usuario={usuario}
          onClick={() => onUserClick(usuario)}
        />
      ))}
    </div>
  );
}
