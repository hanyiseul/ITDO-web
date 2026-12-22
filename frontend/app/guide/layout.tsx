import type { Metadata } from "next";
import "./guide.css";
import GuideNav from "./GuideNav";
import ToastProvider from "@/shared/components/Toast/ToastProvider";
import QueryProvider from "@/shared/providers/QueryProvider";

export const metadata: Metadata = {
  title: "ITDO Design System",
  robots: { index: false, follow: false },
};

export default function GuideLayout({ children }: { children: React.ReactNode }) {
  return (
    <QueryProvider>
      <ToastProvider>
        <div className="guideLayout">
          <GuideNav />
          <main className="guideMain">
            {children}
          </main>
        </div>
      </ToastProvider>
    </QueryProvider>
  );
}
