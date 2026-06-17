"use client";

import { CheckCircle2, Coins, RotateCcw } from "lucide-react";
import Link from "next/link";
import { useEffect, useMemo, useState } from "react";
import { DesktopNav } from "@/components/DesktopNav";
import type { Drama } from "@/data/dramas";
import { completeEpisode, episodeKey, loadProgress, saveProgress } from "@/lib/progress";

type WatchPlayerProps = {
  drama: Drama;
  episode: number;
};

export function WatchPlayer({ drama, episode }: WatchPlayerProps) {
  const [isCompleted, setIsCompleted] = useState(false);
  const [balance, setBalance] = useState(0);
  const nextEpisode = Math.min(episode + 1, drama.episodes);
  const episodeId = useMemo(() => episodeKey(drama.id, episode), [drama.id, episode]);

  useEffect(() => {
    const progress = loadProgress();
    setBalance(progress.balance);
    setIsCompleted(progress.completedEpisodes.includes(episodeId));
  }, [episodeId]);

  function handleComplete() {
    const next = completeEpisode(loadProgress(), drama.id, episode, drama.reward);
    saveProgress(next);
    setBalance(next.balance);
    setIsCompleted(true);
  }

  return (
    <section className="mx-auto flex min-h-screen w-full max-w-6xl flex-col gap-5 px-4 pb-24 pt-5 sm:px-6 lg:px-8">
      <header className="flex items-center justify-between gap-4 border-b border-white/10 pb-4">
        <div className="min-w-0">
          <p className="text-sm font-semibold text-[#ffcf5a]">Episode {episode}</p>
          <h1 className="truncate text-2xl font-bold sm:text-3xl">{drama.title}</h1>
        </div>
        <div className="flex shrink-0 items-center gap-3">
          <DesktopNav />
          <div className="rounded bg-[#15171c] px-3 py-2 text-sm font-bold text-[#ffcf5a] ring-1 ring-[#ffcf5a]/40">
            $ {balance.toFixed(2)}
          </div>
        </div>
      </header>

      <div className={`relative flex aspect-video items-center justify-center overflow-hidden rounded bg-gradient-to-br ${drama.posterTone} ring-1 ring-white/10`}>
        <div className="absolute inset-0 bg-black/25" />
        <div className="relative flex h-20 w-20 items-center justify-center rounded-full bg-white/10 ring-1 ring-white/30">
          <div className="ml-1 h-0 w-0 border-y-[16px] border-l-[24px] border-y-transparent border-l-white" />
        </div>
        <div className="absolute bottom-4 left-4 right-4">
          <div className="h-1.5 overflow-hidden rounded-full bg-white/15">
            <div className="h-full w-3/4 rounded-full bg-[#ff4f8a]" />
          </div>
          <p className="mt-2 text-sm text-zinc-200">模拟播放器：本阶段用于跑通观看行为和奖励闭环。</p>
        </div>
      </div>

      <section className="grid gap-3 lg:grid-cols-[1fr_280px]">
        <div className="rounded bg-[#111318] p-4 ring-1 ring-white/10">
          <h2 className="text-xl font-bold">第 {episode} 集</h2>
          <p className="mt-2 text-sm leading-6 text-zinc-300">{drama.hook}</p>
          <div className="mt-5 flex flex-col gap-3 sm:flex-row">
            <button
              className={`inline-flex h-12 items-center justify-center gap-2 rounded px-4 text-sm font-bold ${
                isCompleted ? "bg-[#20242c] text-zinc-400 ring-1 ring-white/10" : "bg-[#ff4f8a] text-white"
              }`}
              disabled={isCompleted}
              onClick={handleComplete}
              type="button"
            >
              {isCompleted ? <CheckCircle2 size={18} aria-hidden="true" /> : <Coins size={18} aria-hidden="true" />}
              {isCompleted ? "已完成观看" : `完成观看，领取 $${drama.reward.toFixed(2)}`}
            </button>
            <Link
              className="inline-flex h-12 items-center justify-center gap-2 rounded bg-[#191c23] px-4 text-sm font-bold text-zinc-100 ring-1 ring-white/10"
              href={`/watch/${drama.id}/${nextEpisode}`}
            >
              <RotateCcw size={18} aria-hidden="true" />
              下一集
            </Link>
          </div>
        </div>

        <aside className="rounded bg-[#111318] p-4 ring-1 ring-white/10">
          <h3 className="font-bold">为什么这样设计</h3>
          <p className="mt-2 text-sm leading-6 text-zinc-400">
            MVP 先用模拟播放器记录用户行为。真实公司会先验证“观看完成是否能带动任务与留存”，再接真实视频 SDK。
          </p>
        </aside>
      </section>
    </section>
  );
}
