"use client";

import { CheckCircle2, Gift, Play, WalletCards } from "lucide-react";
import Link from "next/link";
import { useEffect, useMemo, useState } from "react";
import { DesktopNav } from "@/components/DesktopNav";
import { MobileNav } from "@/components/MobileNav";
import { claimTask, loadProgress, saveProgress, WITHDRAW_TARGET, type AppProgress } from "@/lib/progress";

type Task = {
  id: string;
  title: string;
  description: string;
  reward: number;
  canClaim: (progress: AppProgress) => boolean;
};

const tasks: Task[] = [
  {
    id: "daily-check-in",
    title: "每日签到",
    description: "每天打开福利中心，先给用户一个轻奖励。",
    reward: 1,
    canClaim: () => true,
  },
  {
    id: "watch-one",
    title: "完成 1 集观看",
    description: "让用户完成第一次核心行为。",
    reward: 2,
    canClaim: (progress) => progress.completedEpisodes.length >= 1,
  },
  {
    id: "watch-three",
    title: "完成 3 集观看",
    description: "把单次观看推进到连续观看。",
    reward: 5,
    canClaim: (progress) => progress.completedEpisodes.length >= 3,
  },
];

export function WelfareClient() {
  const [progress, setProgress] = useState<AppProgress | null>(null);

  useEffect(() => {
    setProgress(loadProgress());
  }, []);

  const remaining = useMemo(() => Math.max(0, WITHDRAW_TARGET - (progress?.balance ?? 0)), [progress?.balance]);
  const percent = useMemo(() => Math.min(100, ((progress?.balance ?? 0) / WITHDRAW_TARGET) * 100), [progress?.balance]);

  function handleClaim(task: Task) {
    if (!progress || progress.claimedTasks.includes(task.id) || !task.canClaim(progress)) {
      return;
    }

    const next = claimTask(progress, task.id, task.reward);
    saveProgress(next);
    setProgress(next);
  }

  if (!progress) {
    return <main className="min-h-screen bg-[#08090b] text-white" />;
  }

  return (
    <main className="min-h-screen bg-[#08090b] text-white">
      <section className="mx-auto flex min-h-screen w-full max-w-5xl flex-col gap-5 px-4 pb-24 pt-5 sm:px-6 lg:px-8">
        <header className="flex items-start justify-between gap-4 border-b border-white/10 pb-4">
          <div>
            <p className="text-sm font-semibold text-[#ffcf5a]">Welfare Center</p>
            <h1 className="mt-1 text-2xl font-bold sm:text-3xl">福利中心</h1>
            <p className="mt-2 text-sm text-zinc-400">用任务把用户从“看一眼”引导到“持续观看”。</p>
          </div>
          <DesktopNav />
        </header>

        <section className="rounded bg-[#14161b] p-5 ring-1 ring-[#ffcf5a]/30">
          <div className="flex items-start justify-between gap-4">
            <div>
              <p className="text-sm font-bold text-[#ffcf5a]">当前余额</p>
              <p className="mt-2 text-4xl font-bold">$ {progress.balance.toFixed(2)}</p>
            </div>
            <WalletCards className="text-[#ffcf5a]" size={32} aria-hidden="true" />
          </div>
          <div className="mt-5">
            <div className="flex justify-between text-sm text-zinc-400">
              <span>提现目标 $300</span>
              <span>还差 $ {remaining.toFixed(2)}</span>
            </div>
            <div className="mt-2 h-3 overflow-hidden rounded-full bg-black/40">
              <div className="h-full rounded-full bg-[#ff4f8a]" style={{ width: `${percent}%` }} />
            </div>
          </div>
        </section>

        <section className="grid gap-3">
          {tasks.map((task) => {
            const claimed = progress.claimedTasks.includes(task.id);
            const available = task.canClaim(progress);

            return (
              <article key={task.id} className="rounded bg-[#111318] p-4 ring-1 ring-white/10">
                <div className="flex flex-col gap-3 sm:flex-row sm:items-center sm:justify-between">
                  <div>
                    <h2 className="font-bold">{task.title}</h2>
                    <p className="mt-1 text-sm text-zinc-400">{task.description}</p>
                    <p className="mt-2 text-sm font-bold text-[#ffcf5a]">奖励 +$ {task.reward.toFixed(2)}</p>
                  </div>
                  <button
                    className={`inline-flex h-11 items-center justify-center gap-2 rounded px-4 text-sm font-bold ${
                      claimed
                        ? "bg-[#20242c] text-zinc-400"
                        : available
                          ? "bg-[#ff4f8a] text-white"
                          : "bg-[#191c23] text-zinc-500 ring-1 ring-white/10"
                    }`}
                    disabled={claimed || !available}
                    onClick={() => handleClaim(task)}
                    type="button"
                  >
                    {claimed ? <CheckCircle2 size={18} aria-hidden="true" /> : <Gift size={18} aria-hidden="true" />}
                    {claimed ? "已领取" : available ? "领取" : "未完成"}
                  </button>
                </div>
              </article>
            );
          })}
        </section>

        <Link
          className="inline-flex h-12 items-center justify-center gap-2 rounded bg-[#191c23] px-4 text-sm font-bold text-zinc-100 ring-1 ring-white/10"
          href="/watch/hidden-heiress/1"
        >
          <Play size={18} aria-hidden="true" />
          去看剧完成任务
        </Link>
      </section>
      <MobileNav />
    </main>
  );
}
