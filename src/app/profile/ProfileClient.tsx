"use client";

import { Clock3, Gift, Home, WalletCards } from "lucide-react";
import Link from "next/link";
import { useEffect, useMemo, useState } from "react";
import { DesktopNav } from "@/components/DesktopNav";
import { MobileNav } from "@/components/MobileNav";
import { dramas } from "@/data/dramas";
import { loadProgress, WITHDRAW_TARGET, type AppProgress } from "@/lib/progress";

export function ProfileClient() {
  const [progress, setProgress] = useState<AppProgress | null>(null);

  useEffect(() => {
    const sync = () => setProgress(loadProgress());

    sync();
    window.addEventListener("storage", sync);
    window.addEventListener("lucky-drama-progress", sync);

    return () => {
      window.removeEventListener("storage", sync);
      window.removeEventListener("lucky-drama-progress", sync);
    };
  }, []);

  const watchHistory = useMemo(() => {
    if (!progress) return [];

    return progress.watchHistory.map((item) => ({
      ...item,
      drama: dramas.find((drama) => drama.id === item.dramaId),
    }));
  }, [progress]);

  if (!progress) {
    return <main className="min-h-screen bg-[#08090b] text-white" />;
  }

  return (
    <main className="min-h-screen bg-[#08090b] text-white">
      <section className="mx-auto flex min-h-screen w-full max-w-5xl flex-col gap-5 px-4 pb-24 pt-5 sm:px-6 lg:px-8">
        <header className="flex items-start justify-between gap-4 border-b border-white/10 pb-4">
          <div>
            <p className="text-sm font-semibold text-[#ffcf5a]">Profile</p>
            <h1 className="mt-1 text-2xl font-bold sm:text-3xl">我的</h1>
            <p className="mt-2 text-sm text-zinc-400">这里展示用户资产和观看历史，后续会接登录系统。</p>
          </div>
          <DesktopNav />
        </header>

        <section className="grid gap-3 sm:grid-cols-3">
          <div className="rounded bg-[#14161b] p-4 ring-1 ring-white/10">
            <div className="flex items-center gap-2 text-sm text-zinc-400">
              <WalletCards size={17} aria-hidden="true" />
              余额
            </div>
            <p className="mt-2 text-2xl font-bold text-[#ffcf5a]">$ {progress.balance.toFixed(2)}</p>
          </div>
          <div className="rounded bg-[#14161b] p-4 ring-1 ring-white/10">
            <div className="flex items-center gap-2 text-sm text-zinc-400">
              <Clock3 size={17} aria-hidden="true" />
              已看剧集
            </div>
            <p className="mt-2 text-2xl font-bold">{progress.completedEpisodes.length}</p>
          </div>
          <div className="rounded bg-[#14161b] p-4 ring-1 ring-white/10">
            <div className="flex items-center gap-2 text-sm text-zinc-400">
              <Gift size={17} aria-hidden="true" />
              提现目标
            </div>
            <p className="mt-2 text-2xl font-bold">$ {WITHDRAW_TARGET}</p>
          </div>
        </section>

        <section className="rounded bg-[#111318] p-4 ring-1 ring-white/10">
          <div className="flex items-center justify-between gap-3">
            <h2 className="text-xl font-bold">观看历史</h2>
            <Link className="inline-flex h-10 items-center gap-2 rounded bg-[#191c23] px-3 text-sm font-bold ring-1 ring-white/10" href="/">
              <Home size={17} aria-hidden="true" />
              回首页
            </Link>
          </div>

          <div className="mt-4 grid gap-3">
            {watchHistory.length === 0 ? (
              <div className="rounded bg-[#171a20] p-5 text-sm text-zinc-400">还没有观看记录。先去播放页完成一集。</div>
            ) : (
              watchHistory.map((item) => (
                <Link
                  key={`${item.dramaId}-${item.episode}`}
                  className="flex items-center gap-3 rounded bg-[#171a20] p-3 ring-1 ring-white/10 transition hover:ring-[#ffcf5a]/50"
                  href={`/watch/${item.dramaId}/${item.episode}`}
                >
                  <div className={`h-16 w-11 shrink-0 rounded bg-gradient-to-br ${item.drama?.posterTone ?? "from-zinc-800 to-black"}`} />
                  <div className="min-w-0">
                    <p className="truncate font-bold">{item.drama?.title ?? "Unknown Drama"}</p>
                    <p className="mt-1 text-sm text-zinc-400">第 {item.episode} 集</p>
                  </div>
                </Link>
              ))
            )}
          </div>
        </section>
      </section>
      <MobileNav />
    </main>
  );
}
