"use client";

import { WalletCards } from "lucide-react";
import { useEffect, useState } from "react";
import { loadProgress } from "@/lib/progress";

export function BalanceBadge() {
  const [balance, setBalance] = useState(0);

  useEffect(() => {
    const sync = () => setBalance(loadProgress().balance);

    sync();
    window.addEventListener("storage", sync);
    window.addEventListener("lucky-drama-progress", sync);

    return () => {
      window.removeEventListener("storage", sync);
      window.removeEventListener("lucky-drama-progress", sync);
    };
  }, []);

  return (
    <div className="flex h-10 items-center gap-2 rounded bg-[#15171c] px-3 text-sm font-bold text-[#ffcf5a] ring-1 ring-[#ffcf5a]/40">
      <WalletCards size={18} aria-hidden="true" />
      $ {balance.toFixed(2)}
    </div>
  );
}
