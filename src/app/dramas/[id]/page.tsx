import { ArrowLeft, Clock3, Gift, Play, WalletCards } from "lucide-react";
import type { Metadata } from "next";
import Link from "next/link";
import { notFound } from "next/navigation";
import { BalanceBadge } from "@/components/BalanceBadge";
import { DesktopNav } from "@/components/DesktopNav";
import { MobileNav } from "@/components/MobileNav";
import { dramas, getDramaById, getEpisodePreview } from "@/data/dramas";

type DramaDetailPageProps = {
  params: Promise<{
    id: string;
  }>;
};

export function generateStaticParams() {
  return dramas.map((drama) => ({
    id: drama.id,
  }));
}

export async function generateMetadata({ params }: DramaDetailPageProps): Promise<Metadata> {
  const { id } = await params;
  const drama = getDramaById(id);

  if (!drama) {
    return {
      title: "短剧不存在 | LuckyDrama MVP",
    };
  }

  return {
    title: `${drama.title} | LuckyDrama MVP`,
    description: drama.hook,
  };
}

export default async function DramaDetailPage({ params }: DramaDetailPageProps) {
  const { id } = await params;
  const drama = getDramaById(id);

  if (!drama) {
    notFound();
  }

  const episodePreview = getEpisodePreview(drama.episodes);

  return (
    <main className="min-h-screen bg-[#08090b] text-white">
      <section className="mx-auto grid min-h-screen w-full max-w-6xl gap-6 px-4 pb-16 pt-5 sm:px-6 lg:grid-cols-[360px_1fr] lg:px-8">
        <aside>
          <div className="mb-4 flex items-center justify-between gap-3">
            <Link
              className="inline-flex h-10 items-center gap-2 rounded bg-[#15171c] px-3 text-sm font-bold text-zinc-200 ring-1 ring-white/10"
              href="/"
            >
              <ArrowLeft size={17} aria-hidden="true" />
              返回首页
            </Link>
            <div className="flex items-center gap-3">
              <DesktopNav />
              <BalanceBadge />
            </div>
          </div>

          <div className={`flex aspect-[4/5] items-end rounded bg-gradient-to-br ${drama.posterTone} p-5 ring-1 ring-white/10`}>
            <div>
              <p className="text-xs font-bold uppercase tracking-wide text-[#ffcf5a]">{drama.genre}</p>
              <h1 className="mt-2 text-3xl font-bold leading-tight">{drama.title}</h1>
            </div>
          </div>
        </aside>

        <section className="flex flex-col gap-6">
          <header className="border-b border-white/10 pb-5">
            <p className="text-sm font-semibold text-[#ffcf5a]">Drama Detail</p>
            <h2 className="mt-2 text-3xl font-bold sm:text-4xl">{drama.title}</h2>
            <p className="mt-4 max-w-2xl text-base leading-7 text-zinc-300">{drama.summary}</p>

            <div className="mt-5 grid gap-3 sm:grid-cols-3">
              <div className="rounded bg-[#14161b] p-4 ring-1 ring-white/10">
                <div className="flex items-center gap-2 text-sm text-zinc-400">
                  <Clock3 size={17} aria-hidden="true" />
                  集数
                </div>
                <p className="mt-2 text-xl font-bold">{drama.episodes} 集</p>
              </div>
              <div className="rounded bg-[#14161b] p-4 ring-1 ring-white/10">
                <div className="flex items-center gap-2 text-sm text-zinc-400">
                  <Gift size={17} aria-hidden="true" />
                  单集奖励
                </div>
                <p className="mt-2 text-xl font-bold text-[#ffcf5a]">+${drama.reward.toFixed(2)}</p>
              </div>
              <div className="rounded bg-[#14161b] p-4 ring-1 ring-white/10">
                <div className="flex items-center gap-2 text-sm text-zinc-400">
                  <WalletCards size={17} aria-hidden="true" />
                  当前余额
                </div>
                <p className="mt-2 text-xl font-bold">$ 0.00</p>
              </div>
            </div>
          </header>

          <section className="rounded bg-[#111318] p-4 ring-1 ring-white/10">
            <div className="flex flex-col gap-3 sm:flex-row sm:items-center sm:justify-between">
              <div>
                <h3 className="text-xl font-bold">剧集列表</h3>
                <p className="mt-1 text-sm text-zinc-400">点击任意剧集进入模拟播放页，完成观看后会获得奖励。</p>
              </div>
              <Link
                className="inline-flex h-11 items-center justify-center gap-2 rounded bg-[#ff4f8a] px-4 text-sm font-bold text-white"
                href={`/watch/${drama.id}/1`}
              >
                <Play size={18} aria-hidden="true" />
                开始观看
              </Link>
            </div>

            <div id="episodes" className="mt-4 grid grid-cols-3 gap-2 sm:grid-cols-4 lg:grid-cols-6">
              {episodePreview.map((episode) => (
                <Link
                  key={episode}
                  className="flex h-12 items-center justify-center rounded bg-[#191c23] text-sm font-bold text-zinc-100 ring-1 ring-white/10 transition hover:bg-[#232734] hover:ring-[#ffcf5a]/50"
                  href={`/watch/${drama.id}/${episode}`}
                >
                  第 {episode} 集
                </Link>
              ))}
            </div>
          </section>
        </section>
      </section>
      <MobileNav />
    </main>
  );
}
