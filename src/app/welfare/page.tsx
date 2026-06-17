import type { Metadata } from "next";
import { WelfareClient } from "./WelfareClient";

export const metadata: Metadata = {
  title: "福利中心 | LuckyDrama MVP",
};

export default function WelfarePage() {
  return <WelfareClient />;
}
