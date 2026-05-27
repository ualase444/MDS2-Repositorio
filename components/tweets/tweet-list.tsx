"use client";

import { TweetItem } from "./tweet-item";
import type { Tweet } from "@/lib/types";

interface TweetListProps {
  tweets: Tweet[];
  onVerTweet?: (tweet: Tweet) => void;
  onVerPerfil?: (userId: number) => void;
  titulo?: string;
}

export function TweetList({
  tweets,
  onVerTweet,
  onVerPerfil,
  titulo = "MURAL PRINCIPAL",
}: TweetListProps) {
  return (
    <div className="w-full">
      {titulo && (
        <div className="sticky top-16 z-10 bg-[var(--background)]/95 backdrop-blur border-b border-[var(--border)] p-4">
          <h2 className="font-bold text-lg text-[var(--foreground)]">{titulo}</h2>
        </div>
      )}
      <div className="divide-y divide-[var(--border)]">
        {tweets.length === 0 ? (
          <div className="p-8 text-center text-[var(--muted-foreground)]">
            No hay tweets para mostrar
          </div>
        ) : (
          tweets.map((tweet) => (
            <TweetItem
              key={tweet.id}
              tweet={tweet}
              onVerTweet={onVerTweet}
              onVerPerfil={onVerPerfil}
            />
          ))
        )}
      </div>
    </div>
  );
}
