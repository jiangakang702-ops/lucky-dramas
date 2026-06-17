import { Search } from "lucide-react";
import Link from "next/link";
import { BalanceBadge } from "@/components/BalanceBadge";
import { DesktopNav } from "@/components/DesktopNav";
import { MobileNav } from "@/components/MobileNav";
import { dramas } from "@/data/dramas";

export default function HomePage() {
  const featured = dramas.slice(0, 3);

  return (
    <main className="min-h-screen bg-[#08090b] text-white">
      <section className="mx-auto flex min-h-screen w-full max-w-6xl flex-col px-4 pb-24 pt-5 sm:px-6 lg:px-8">
        <header className="flex items-center justify-between gap-4 border-b border-white/10 pb-4">
          <div>
            <p className="text-sm font-semibold text-[#ffcf5a]">LuckyDrama MVP</p>
            <h1 className="mt-1 text-2xl font-bold sm:text-3xl">短剧观看与奖励平台</h1>
          </div>
          <div className="flex items-center gap-3">
            <DesktopNav />
            <BalanceBadge />
          </div>
        </header>

        <section className="py-6">
          <div className="flex items-end justify-between gap-4">
            <div>
              <h2 className="text-xl font-bold">Featured</h2>
              <p className="mt-1 text-sm text-zinc-400">先用模拟数据搭出内容入口，后面再接数据库。</p>
            </div>
            <button
              className="flex h-10 w-10 items-center justify-center rounded bg-[#171a20] text-zinc-200 ring-1 ring-white/10"
              type="button"
              aria-label="搜索短剧"
              title="搜索短剧"
            >
              <Search size={18} aria-hidden="true" />
            </button>
          </div>

          <div className="mt-4 grid gap-3 md:grid-cols-3">
            {featured.map((drama) => (
              <Link
                key={drama.id}
                className="overflow-hidden rounded bg-[#14161b] ring-1 ring-white/10 transition hover:-translate-y-0.5 hover:ring-[#ffcf5a]/60"
                href={`/dramas/${drama.id}`}
              >
                <div className={`flex aspect-[4/5] items-end bg-gradient-to-br ${drama.posterTone} p-4`}>
                  <div>
                    <p className="text-xs font-bold uppercase tracking-wide text-[#ffcf5a]">{drama.genre}</p>
                    <h3 className="mt-1 text-2xl font-bold leading-tight">{drama.title}</h3>
                  </div>
                </div>
                <div className="p-4">
                  <p className="line-clamp-2 min-h-10 text-sm text-zinc-300">{drama.hook}</p>
                  <div className="mt-4 flex items-center justify-between text-sm">
                    <span className="text-zinc-400">{drama.episodes} 集</span>
                    <span className="font-bold text-[#ffcf5a]">看完 +${drama.reward.toFixed(2)}</span>
                  </div>
                </div>
              </Link>
            ))}
          </div>
        </section>

        <section className="grid gap-3 pb-8 sm:grid-cols-2 lg:grid-cols-3">
          {dramas.map((drama) => (
            <Link
              key={drama.id}
              className="flex gap-3 rounded bg-[#121419] p-3 ring-1 ring-white/10 transition hover:bg-[#171a20] hover:ring-[#ffcf5a]/50"
              href={`/dramas/${drama.id}`}
            >
              <div className={`h-24 w-16 shrink-0 rounded bg-gradient-to-br ${drama.posterTone}`} />
              <div className="min-w-0">
                <p className="text-xs font-bold text-[#ffcf5a]">{drama.genre}</p>
                <h3 className="mt-1 truncate text-base font-bold">{drama.title}</h3>
                <p className="mt-2 line-clamp-2 text-sm text-zinc-400">{drama.hook}</p>
              </div>
            </Link>
          ))}
        </section>
      </section>

      <MobileNav />
    </main>
  );
}
