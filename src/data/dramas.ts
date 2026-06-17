export type Drama = {
  id: string;
  title: string;
  genre: string;
  episodes: number;
  hook: string;
  summary: string;
  reward: number;
  posterTone: string;
};

export const dramas: Drama[] = [
  {
    id: "hidden-heiress",
    title: "The Hidden Heiress",
    genre: "Revenge",
    episodes: 68,
    hook: "She returns under a new name to reclaim everything that was taken.",
    summary:
      "After being framed by her own family, a hidden heiress rebuilds her life in secret. Every episode pushes her closer to the truth, the inheritance, and the people who tried to erase her.",
    reward: 0.35,
    posterTone: "from-rose-900 via-stone-900 to-black",
  },
  {
    id: "contract-wife",
    title: "Contract Wife",
    genre: "Romance",
    episodes: 72,
    hook: "A fake marriage turns into the most dangerous secret in the city.",
    summary:
      "A temporary contract marriage starts as a business deal, but private debts, family pressure, and unexpected loyalty turn it into a high-stakes romance.",
    reward: 0.3,
    posterTone: "from-amber-800 via-zinc-900 to-black",
  },
  {
    id: "return-to-summit",
    title: "Return to Summit",
    genre: "Comeback",
    episodes: 80,
    hook: "The man everyone betrayed comes back with power, money, and patience.",
    summary:
      "Once abandoned by everyone he trusted, a fallen founder returns with a new identity. His plan is simple: expose every betrayal one episode at a time.",
    reward: 0.4,
    posterTone: "from-emerald-900 via-slate-900 to-black",
  },
  {
    id: "mist-of-love",
    title: "Mist of Love",
    genre: "Drama",
    episodes: 56,
    hook: "One lost memory pulls two families into an old unfinished promise.",
    summary:
      "A missing memory connects two families, one old promise, and a love story nobody is ready to admit. The truth keeps changing as the past returns.",
    reward: 0.25,
    posterTone: "from-fuchsia-900 via-neutral-900 to-black",
  },
  {
    id: "rogue-doctor",
    title: "The Rogue Doctor",
    genre: "Action",
    episodes: 64,
    hook: "A street doctor saves one patient and becomes the target of an empire.",
    summary:
      "A brilliant underground doctor saves the wrong patient and is dragged into a fight between money, medicine, and power. His only weapon is skill.",
    reward: 0.32,
    posterTone: "from-cyan-900 via-zinc-900 to-black",
  },
  {
    id: "chosen-husband",
    title: "Her Chosen Husband",
    genre: "Romance",
    episodes: 60,
    hook: "She rejects the perfect match and chooses the man no one understands.",
    summary:
      "Everyone expects her to marry for status. Instead, she chooses the quiet man in the corner, setting off a chain of family conflict and hidden devotion.",
    reward: 0.28,
    posterTone: "from-red-900 via-neutral-900 to-black",
  },
];

export function getDramaById(id: string) {
  return dramas.find((drama) => drama.id === id);
}

export function getEpisodePreview(episodeCount: number) {
  return Array.from({ length: Math.min(episodeCount, 12) }, (_, index) => index + 1);
}
