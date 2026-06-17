"use client";

import { Gift, Home, Play, UserRound } from "lucide-react";
import Link from "next/link";
import { usePathname } from "next/navigation";

const items = [
  { href: "/", label: "首页", icon: Home },
  { href: "/watch/hidden-heiress/1", label: "播放", icon: Play },
  { href: "/welfare", label: "福利", icon: Gift },
  { href: "/profile", label: "我的", icon: UserRound },
];

export function MobileNav() {
  const pathname = usePathname();

  return (
    <nav className="fixed inset-x-0 bottom-0 z-20 border-t border-white/10 bg-[#0b0c0f]/95 px-4 py-2 backdrop-blur md:hidden">
      <div className="mx-auto grid max-w-xl grid-cols-4 gap-1">
        {items.map((item) => {
          const Icon = item.icon;
          const active = item.href === "/" ? pathname === "/" : pathname.startsWith(item.href.split("/")[1] ? `/${item.href.split("/")[1]}` : item.href);

          return (
            <Link
              key={item.href}
              className={`flex h-12 flex-col items-center justify-center rounded text-xs ${
                active ? "text-[#ff4f8a]" : "text-zinc-500"
              }`}
              href={item.href}
            >
              <Icon size={19} aria-hidden="true" />
              <span className="mt-1">{item.label}</span>
            </Link>
          );
        })}
      </div>
    </nav>
  );
}
