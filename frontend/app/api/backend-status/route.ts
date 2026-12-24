import { getBackendUrl } from "@/lib/api/backend-url";

export const dynamic = "force-dynamic";

// Tells the browser whether the backend answers requests from this server yet.
export async function GET() {
  try {
    const response = await fetch(`${getBackendUrl()}/products?size=1`, {
      cache: "no-store",
      signal: AbortSignal.timeout(8_000),
    });

    return Response.json(
      { ready: response.ok, status: response.status },
      { headers: { "Cache-Control": "no-store" } },
    );
  } catch {
    return Response.json(
      { ready: false, status: 0 },
      { headers: { "Cache-Control": "no-store" } },
    );
  }
}
