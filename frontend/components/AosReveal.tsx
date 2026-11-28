"use client";

import { useEffect, useRef, type HTMLAttributes } from "react";
import AOS from "aos";

let refreshFrame: number | undefined;

// Refresh once per frame, even when a whole grid mounts together.
function scheduleRefresh() {
  if (refreshFrame !== undefined) return;
  refreshFrame = requestAnimationFrame(() => {
    refreshFrame = undefined;
    AOS.refreshHard();
  });
}

// Type alias: describes the allowed aos reveal props values
type AosRevealProps = HTMLAttributes<HTMLElement> & {
  as?: "div" | "li";
  animation?: string;
  delay?: number;
  once?: boolean;
};

// Function component: renders the aos reveal
export default function AosReveal({
  as: Tag = "div",
  animation,
  delay = 0,
  once = false,
  children,
  ...props
}: AosRevealProps) {
  const elementRef = useRef<HTMLDivElement & HTMLLIElement>(null);

  useEffect(() => {
    const element = elementRef.current;
    if (!element || !animation) return;

    // Keep server HTML and the first client render identical. Only expose
    // this element to AOS after its own hydration has finished.
    element.dataset.aos = animation;
    element.dataset.aosDelay = String(delay);
    element.dataset.aosOnce = String(once);
    scheduleRefresh();

    return () => {
      delete element.dataset.aos;
      delete element.dataset.aosDelay;
      delete element.dataset.aosOnce;
      element.classList.remove("aos-init", "aos-animate");
      scheduleRefresh();
    };
  }, [animation, delay, once]);

  return <Tag ref={elementRef} {...props}>{children}</Tag>;
}
