"use client";

import { useRouter } from "next/navigation";
import { useEffect, useState } from "react";

const BACKEND_URL = process.env.NEXT_PUBLIC_BACKEND_URL?.trim().replace(/\/+$/, "");
const POLL_INTERVAL_MS = 5_000;
const WAKE_INTERVAL_MS = 20_000;
const GIVE_UP_AFTER_MS = 4 * 60_000;

interface BackendWakeUpProps {
  loadingText: string;
  errorText: string;
  retryText: string;
}

// Shown when the backend could not be reached (for example, Render's free
// instance is asleep). The visitor's browser wakes the backend, then the page
// polls our own server and refreshes once the backend answers.
export default function BackendWakeUp({
  loadingText,
  errorText,
  retryText,
}: BackendWakeUpProps) {
  const router = useRouter();
  const [attempt, setAttempt] = useState(0);
  const [failed, setFailed] = useState(false);

  useEffect(() => {
    let stopped = false;
    let pollTimer: ReturnType<typeof setTimeout> | undefined;
    const startedAt = Date.now();

    // Public read-only request, no token or cookies. "no-cors" means the
    // browser does not need CORS permission; we only want to wake the server.
    const wake = () => {
      if (!BACKEND_URL) return;
      fetch(`${BACKEND_URL}/products?size=1`, {
        mode: "no-cors",
        credentials: "omit",
        cache: "no-store",
      }).catch(() => {});
    };

    const poll = async () => {
      if (stopped) return;

      try {
        const response = await fetch("/api/backend-status", { cache: "no-store" });
        const data: { ready?: boolean } = await response.json();

        if (!stopped && data.ready) {
          router.refresh();
        }
      } catch {
        // Keep polling until the time limit.
      }

      if (stopped) return;

      if (Date.now() - startedAt > GIVE_UP_AFTER_MS) {
        setFailed(true);
        return;
      }

      pollTimer = setTimeout(poll, POLL_INTERVAL_MS);
    };

    wake();
    const wakeTimer = setInterval(wake, WAKE_INTERVAL_MS);
    poll();

    return () => {
      stopped = true;
      clearInterval(wakeTimer);
      clearTimeout(pollTimer);
    };
  }, [attempt, router]);

  if (failed) {
    return (
      <div className="py-20 text-center" role="alert">
        <p className="text-lg font-medium text-primary">{errorText}</p>
        <button
          type="button"
          onClick={() => {
            setFailed(false);
            setAttempt((value) => value + 1);
          }}
          className="mt-4 cursor-pointer rounded bg-secondary px-6 py-2 text-[13px] font-medium uppercase text-on-secondary"
        >
          {retryText}
        </button>
      </div>
    );
  }

  return (
    <div className="flex flex-col items-center gap-4 py-20 text-center" role="status">
      <div className="h-8 w-8 animate-spin rounded-full border-2 border-secondary border-t-transparent" />
      <p className="text-lg font-medium text-primary">{loadingText}</p>
    </div>
  );
}
