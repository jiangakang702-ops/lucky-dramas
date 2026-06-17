import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "LuckyDrama MVP",
  description: "A short-drama watch-and-earn product learning project.",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="zh-CN">
      <body>{children}</body>
    </html>
  );
}
