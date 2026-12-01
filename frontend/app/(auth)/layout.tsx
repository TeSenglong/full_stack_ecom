

import Link from "next/link";
import { ShoppingBag } from "lucide-react";

// Array: demo accounts shown on the auth pages for testing
const DEMO_ACCOUNTS = [
  {
    role: "Customer",
    note: "Shop, use the bag, and place orders.",
    email: "longuser@gmail.com",
    password: "useruser123123",
  },
  {
    role: "Staff",
    note: "Opens the management system under Admin.",
    email: "staff@gmail.com",
    password: "staffstaff123123",
  },
];

export default function AuthLayout({
  children,
}: {
  children: React.ReactNode;
}) {
  return (
    <main className="grid min-h-screen bg-surface lg:grid-cols-2">
      <section className="flex items-center justify-center px-5 py-12">
        <div className="w-full max-w-md">
          <Link
            href="/"
            className="mb-8 inline-flex items-center gap-2 font-serif text-xl font-semibold text-primary"
          >
            <span className="flex size-9 items-center justify-center rounded-lg bg-primary text-primary-foreground">
              <ShoppingBag className="size-4" />
            </span>

            MOHAORI
          </Link>

          {children}

          {/* Demo accounts for mobile/tablet: the side panel is hidden below lg */}
          <div className="mt-10 lg:hidden">
            <div className="flex items-center gap-2">
              <span className="h-px w-8 bg-primary/30" />
              <span className="text-xs font-semibold uppercase tracking-[0.12em] text-primary">
                Demo accounts
              </span>
            </div>
            <p className="mt-2 text-sm text-muted-foreground">
              Sign in with one of the demo accounts below to try the store.
            </p>

            <div className="mt-4 grid gap-3 sm:grid-cols-2">
              {DEMO_ACCOUNTS.map((account) => (
                <div
                  key={account.email}
                  className="rounded-xl border border-primary/15 bg-primary/5 p-4"
                >
                  <p className="font-serif text-base font-semibold text-primary">
                    {account.role}
                  </p>
                  <p className="mt-0.5 text-xs text-muted-foreground">
                    {account.note}
                  </p>

                  <dl className="mt-3 space-y-2 text-sm">
                    <div>
                      <dt className="text-[11px] font-semibold uppercase tracking-widest text-muted-foreground">
                        Email
                      </dt>
                      <dd className="mt-0.5 select-all break-all font-mono">
                        {account.email}
                      </dd>
                    </div>
                    <div>
                      <dt className="text-[11px] font-semibold uppercase tracking-widest text-muted-foreground">
                        Password
                      </dt>
                      <dd className="mt-0.5 select-all break-all font-mono">
                        {account.password}
                      </dd>
                    </div>
                  </dl>
                </div>
              ))}
            </div>
          </div>
        </div>
      </section>

      <section className="relative hidden overflow-hidden bg-primary lg:flex">
        <div className="relative z-10 flex w-full flex-col justify-between gap-12 p-12 text-primary-foreground xl:p-16">
          <div className="max-w-lg">
            <div className="flex items-center gap-2">
              <span className="h-px w-8 bg-secondary" />
              <span className="text-xs font-semibold uppercase tracking-[0.12em] text-secondary">
                Demo accounts
              </span>
            </div>
            <p className="mt-4 text-base leading-relaxed opacity-75">
              Create your own account to try the store, or sign in with one of
              the demo accounts below.
            </p>

            <div className="mt-6 grid gap-4 sm:grid-cols-2">
              {DEMO_ACCOUNTS.map((account) => (
                <div
                  key={account.email}
                  className="rounded-xl border border-primary-foreground/15 bg-primary-foreground/5 p-5"
                >
                  <p className="font-serif text-lg font-semibold">
                    {account.role}
                  </p>
                  <p className="mt-1 text-xs opacity-60">{account.note}</p>

                  <dl className="mt-4 space-y-3 text-sm">
                    <div>
                      <dt className="text-[11px] font-semibold uppercase tracking-widest opacity-50">
                        Email
                      </dt>
                      <dd className="mt-0.5 select-all break-all font-mono">
                        {account.email}
                      </dd>
                    </div>
                    <div>
                      <dt className="text-[11px] font-semibold uppercase tracking-widest opacity-50">
                        Password
                      </dt>
                      <dd className="mt-0.5 select-all break-all font-mono">
                        {account.password}
                      </dd>
                    </div>
                  </dl>
                </div>
              ))}
            </div>
          </div>

          <h2 className="max-w-xl font-serif text-5xl leading-tight">
            Objects designed to make everyday moments feel intentional.
          </h2>
        </div>
      </section>
    </main>
  );
}
