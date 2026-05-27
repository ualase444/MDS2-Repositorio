import type { Metadata } from "next";
import { Inter } from "next/font/google";
import "./globals.css";

const inter = Inter({ 
  subsets: ["latin"],
  variable: "--font-sans"
});

export const metadata: Metadata = {
  title: "TwitClone - Red Social",
  description: "Aplicacion tipo Twitter - Migrado de Vaadin a React",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="es" className={inter.variable}>
      <body className="bg-[var(--background)] min-h-screen antialiased">
        {children}
      </body>
    </html>
  );
}
