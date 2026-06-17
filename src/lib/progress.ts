export type WatchRecord = {
  dramaId: string;
  episode: number;
  watchedAt: string;
};

export type AppProgress = {
  balance: number;
  completedEpisodes: string[];
  claimedTasks: string[];
  watchHistory: WatchRecord[];
};

export const WITHDRAW_TARGET = 300;

const STORAGE_KEY = "lucky-drama-progress";

export const defaultProgress: AppProgress = {
  balance: 0,
  completedEpisodes: [],
  claimedTasks: [],
  watchHistory: [],
};

export function episodeKey(dramaId: string, episode: number) {
  return `${dramaId}:${episode}`;
}

export function loadProgress(): AppProgress {
  if (typeof window === "undefined") {
    return defaultProgress;
  }

  try {
    const raw = window.localStorage.getItem(STORAGE_KEY);
    if (!raw) {
      return defaultProgress;
    }

    const parsed = JSON.parse(raw) as Partial<AppProgress>;

    return {
      balance: typeof parsed.balance === "number" ? parsed.balance : 0,
      completedEpisodes: Array.isArray(parsed.completedEpisodes) ? parsed.completedEpisodes : [],
      claimedTasks: Array.isArray(parsed.claimedTasks) ? parsed.claimedTasks : [],
      watchHistory: Array.isArray(parsed.watchHistory) ? parsed.watchHistory : [],
    };
  } catch {
    return defaultProgress;
  }
}

export function saveProgress(progress: AppProgress) {
  window.localStorage.setItem(STORAGE_KEY, JSON.stringify(progress));
  window.dispatchEvent(new Event("lucky-drama-progress"));
}

export function completeEpisode(progress: AppProgress, dramaId: string, episode: number, reward: number): AppProgress {
  const key = episodeKey(dramaId, episode);
  const hasCompleted = progress.completedEpisodes.includes(key);
  const nextHistory = [
    { dramaId, episode, watchedAt: new Date().toISOString() },
    ...progress.watchHistory.filter((item) => !(item.dramaId === dramaId && item.episode === episode)),
  ].slice(0, 20);

  return {
    ...progress,
    balance: hasCompleted ? progress.balance : roundMoney(progress.balance + reward),
    completedEpisodes: hasCompleted ? progress.completedEpisodes : [...progress.completedEpisodes, key],
    watchHistory: nextHistory,
  };
}

export function claimTask(progress: AppProgress, taskId: string, reward: number): AppProgress {
  if (progress.claimedTasks.includes(taskId)) {
    return progress;
  }

  return {
    ...progress,
    balance: roundMoney(progress.balance + reward),
    claimedTasks: [...progress.claimedTasks, taskId],
  };
}

export function roundMoney(value: number) {
  return Math.round(value * 100) / 100;
}
