import type { Metadata } from "next";
import { notFound } from "next/navigation";
import { dramas, getDramaById } from "@/data/dramas";
import { MobileNav } from "@/components/MobileNav";
import { WatchPlayer } from "./WatchPlayer";

type WatchPageProps = {
  params: Promise<{
    id: string;
    episode: string;
  }>;
};

export function generateStaticParams() {
  return dramas.flatMap((drama) =>
    Array.from({ length: Math.min(drama.episodes, 12) }, (_, index) => ({
      id: drama.id,
      episode: String(index + 1),
    })),
  );
}

export async function generateMetadata({ params }: WatchPageProps): Promise<Metadata> {
  const { id, episode } = await params;
  const drama = getDramaById(id);

  return {
    title: drama ? `${drama.title} 第 ${episode} 集 | LuckyDrama MVP` : "播放页 | LuckyDrama MVP",
  };
}

export default async function WatchPage({ params }: WatchPageProps) {
  const { id, episode } = await params;
  const drama = getDramaById(id);
  const episodeNumber = Number(episode);

  if (!drama || !Number.isInteger(episodeNumber) || episodeNumber < 1 || episodeNumber > drama.episodes) {
    notFound();
  }

  return (
    <main className="min-h-screen bg-[#08090b] text-white">
      <WatchPlayer drama={drama} episode={episodeNumber} />
      <MobileNav />
    </main>
  );
}
