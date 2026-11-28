"use client";

import AosReveal from "@/components/AosReveal";

import ProgressiveImage from "@/components/products/ProgressiveImage";
import { useLanguage } from "@/app/provider/languageProvider";

// Array: stores the dashboard features
const DASHBOARD_FEATURES = [
  {
    icon: "dashboard",
    imageUrl:
      "https://lzfudmcajnsccibezqgb.supabase.co/storage/v1/object/public/image/dashboard3.png",
  },
  {
    icon: "inventory_2",
    imageUrl:
      "https://lzfudmcajnsccibezqgb.supabase.co/storage/v1/object/public/image/dashboard1.png",
  },
  {
    icon: "manage_accounts",
    imageUrl:
      "https://lzfudmcajnsccibezqgb.supabase.co/storage/v1/object/public/image/dashboard2.png",
  },
];

// Array: icons for the admin and staff role cards
const ROLE_ICONS = ["admin_panel_settings", "local_shipping"];

// Function component: renders the dashboard section
export default function DashboardSection() {
  const { messages } = useLanguage();
  const text = messages.about.dashboard;

  return (
    <section id="dashboard" className="py-24">
      <div className="mx-auto max-w-350 px-5 md:px-8 lg:px-12">
        <div className="mx-auto max-w-3xl text-center">
          <span className="text-[12px] font-semibold uppercase tracking-[0.12em] text-secondary">
            {text.eyebrow}
          </span>
          <h2 className="mt-2 font-serif text-4xl font-semibold text-primary md:text-5xl">
            {text.title}
          </h2>
          <p className="mt-5 text-[17px] leading-relaxed text-on-surface-variant">
            {text.description}
          </p>
        </div>

        <AosReveal animation="fade-up"
           className="mt-14 grid gap-6 md:grid-cols-2 lg:grid-cols-3">
          {DASHBOARD_FEATURES.map((feature, index) => (
            <article
              key={feature.icon}
              className="group overflow-hidden rounded-xl border border-outline/15 bg-surface-lowest transition-transform hover:-translate-y-1 hover:shadow-lg"
            >
              {feature.imageUrl ? (
                <ProgressiveImage
                  src={feature.imageUrl}
                  alt={`${text.imageAlt} — ${text.features[index].title}`}
                // className="aspect-16/10 w-full"
                />
              ) : (
                <div className="flex aspect-16/10 items-center justify-center bg-surface-low">
                  <span className="material-symbols-outlined text-6xl text-secondary">
                    {feature.icon}
                  </span>
                </div>
              )}

              <div className="p-7">
                <div className="flex items-center justify-between">
                  <span className="material-symbols-outlined text-3xl text-secondary">
                    {feature.icon}
                  </span>
                  <span className="font-serif text-sm text-outline">
                    {String(index + 1).padStart(2, "0")}
                  </span>
                </div>
                <h3 className="mt-6 font-serif text-2xl font-semibold text-primary">
                  {text.features[index].title}
                </h3>
                <p className="mt-3 text-sm leading-relaxed text-on-surface-variant">
                  {text.features[index].text}
                </p>
              </div>
            </article>
          ))}
        </AosReveal>

        <div className="mt-24">
          <div className="mx-auto max-w-2xl text-center">
            <span className="text-[12px] font-semibold uppercase tracking-[0.12em] text-secondary">
              {text.rolesEyebrow}
            </span>
            <h3 className="mt-2 font-serif text-3xl font-semibold text-primary md:text-4xl">
              {text.rolesTitle}
            </h3>
          </div>

          <AosReveal
            animation="fade-up"
            className="mx-auto mt-10 grid max-w-5xl gap-6 md:grid-cols-2"
          >
            {text.roles.map((role, index) => {
              const isAdmin = index === 0;
              return (
                <article
                  key={role.name}
                  className={`flex flex-col rounded-xl border p-7 md:p-8 ${
                    isAdmin
                      ? "border-secondary/40 bg-secondary/5"
                      : "border-outline/15 bg-surface-lowest"
                  }`}
                >
                  <div className="flex items-start justify-between gap-4">
                    <span className="flex size-12 items-center justify-center rounded-lg bg-secondary/10 text-secondary">
                      <span className="material-symbols-outlined text-2xl">
                        {ROLE_ICONS[index]}
                      </span>
                    </span>
                    <span className="rounded-full border border-secondary/30 px-3 py-1 text-[11px] font-semibold uppercase tracking-widest text-secondary">
                      {role.badge}
                    </span>
                  </div>

                  <h4 className="mt-6 font-serif text-2xl font-semibold text-primary">
                    {role.name}
                  </h4>
                  <p className="mt-2 text-sm leading-relaxed text-on-surface-variant">
                    {role.description}
                  </p>

                  <ul className="mt-6 space-y-3 border-t border-outline/15 pt-6">
                    {role.permissions.map((permission, permissionIndex) => {
                      // Last staff item describes a restriction, not a permission
                      const isRestriction =
                        !isAdmin &&
                        permissionIndex === role.permissions.length - 1;
                      return (
                        <li
                          key={permission}
                          className={`flex items-start gap-3 text-sm leading-relaxed ${
                            isRestriction
                              ? "text-outline"
                              : "text-on-surface-variant"
                          }`}
                        >
                          <span
                            className={`material-symbols-outlined mt-0.5 text-[18px] ${
                              isRestriction ? "text-outline" : "text-secondary"
                            }`}
                          >
                            {isRestriction ? "lock" : "check_circle"}
                          </span>
                          {permission}
                        </li>
                      );
                    })}
                  </ul>
                </article>
              );
            })}
          </AosReveal>
        </div>
      </div>
    </section>
  );
}
