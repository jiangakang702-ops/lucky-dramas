"use client";

import { Gift, Home, Play, UserRound } from "lucide-react";
import Link from "next/link";
import { usePathname } from "next/navigation";

const links = [
  { href: "/", label: "首页", icon: Home, match: "/" },
  { href: "/watch/hidden-heiress/1", label: "播放", icon: Play, match: "/watch" },
  { href: "/welfare", label: "福利", icon: Gift, match: "/welfare" },
  { href: "/profile", label: "我的", icon: UserRound, match: "/profile" },
];

export function DesktopNav() {
  const pathname = usePathname();

  return (
    <nav className="hidden items-center gap-1 md:flex">
      {links.map((link) => {
        const Icon = link.icon;
        const active = link.match === "/" ? pathname === "/" : pathname.startsWith(link.match);

        return (
          <Link
            key={link.href}
            className={`inline-flex h-10 items-center gap-2 rounded px-3 text-sm font-bold ${
              active ? "bg-[#ff4f8a] text-white" : "bg-[#15171c] text-zinc-300 ring-1 ring-white/10"
            }`}
            href={link.href}
          >
            <Icon size={17} aria-hidden="true" />
            {link.label}
          </Link>
        );
      })}
    </nav>
  );
}
