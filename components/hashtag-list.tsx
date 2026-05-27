"use client";

import { Hash } from "lucide-react";
import { Hashtag } from "@/lib/types";

interface HashtagListProps {
  hashtags: Hashtag[];
  onHashtagClick: (hashtag: Hashtag) => void;
}

interface HashtagItemProps {
  hashtag: Hashtag;
  onClick: () => void;
}

/**
 * Componente HashtagItem - Migrado de Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item.java
 * 
 * Replica el item de hashtag del proyecto Vaadin que mostraba
 * un boton con el icono # y el nombre del hashtag
 */
function HashtagItem({ hashtag, onClick }: HashtagItemProps) {
  return (
    <div className="list-item hashtag-item">
      <button
        className="hashtag-button"
        onClick={onClick}
        aria-label={`Ver hashtag ${hashtag.hashtag}`}
      >
        <Hash className="hashtag-icon" aria-hidden="true" />
        <span>#{hashtag.hashtag}</span>
      </button>
    </div>
  );
}

/**
 * Componente HashtagList - Migrado de Lista_de_Hashtags_Inicio_Usuario_No_Registrado.java
 * 
 * Lista de hashtags ordenados alfabeticamente como en el original Vaadin.
 * El componente Java original usaba VistaListadehashtagsiniciousuarionoregistrado
 * como template base.
 */
export function HashtagList({ hashtags, onHashtagClick }: HashtagListProps) {
  if (hashtags.length === 0) {
    return (
      <div className="empty-state">
        <Hash aria-hidden="true" />
        <p>No hay hashtags disponibles</p>
      </div>
    );
  }

  return (
    <div className="list-content" role="list" aria-label="Lista de hashtags">
      {hashtags.map((hashtag) => (
        <HashtagItem
          key={hashtag.id_hashtag}
          hashtag={hashtag}
          onClick={() => onHashtagClick(hashtag)}
        />
      ))}
    </div>
  );
}
