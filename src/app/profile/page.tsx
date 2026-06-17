import type { Metadata } from "next";
import { ProfileClient } from "./ProfileClient";

export const metadata: Metadata = {
  title: "我的 | LuckyDrama MVP",
};

export default function ProfilePage() {
  return <ProfileClient />;
}
