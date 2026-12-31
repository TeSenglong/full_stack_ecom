import type { MetadataRoute } from "next";
import { unstable_cache } from "next/cache";
import { getAllProducts } from "@/lib/api/products";

// Build the sitemap on request, so a sleeping backend cannot break a deployment.
export const dynamic = "force-dynamic";

const siteUrl = "https://mohaori-store.vercel.app";
const PRODUCTS_TIMEOUT_MS = 25_000;

// Public pages only. Add a line here when you create a new one.
const publicPaths = ["/", "/products", "/categories", "/about"];

// Refresh the product list at most once an hour.
const getProductIds = unstable_cache(
  async () => (await getAllProducts()).map((product) => product.id),
  ["sitemap-product-ids"],
  { revalidate: 3600 },
);

// Search engines give up on slow responses, so stop waiting after a while.
function rejectAfter(milliseconds: number): Promise<never> {
  return new Promise((_, reject) => {
    setTimeout(
      () => reject(new Error("Timed out loading sitemap products")),
      milliseconds,
    );
  });
}

export default async function sitemap(): Promise<MetadataRoute.Sitemap> {
  const pages = publicPaths.map((path) => ({ url: `${siteUrl}${path}` }));

  try {
    const productIds = await Promise.race([
      getProductIds(),
      rejectAfter(PRODUCTS_TIMEOUT_MS),
    ]);

    return [
      ...pages,
      ...productIds.map((id) => ({ url: `${siteUrl}/products/${id}` })),
    ];
  } catch (error) {
    console.error("Sitemap: could not load products", error);
    return pages;
  }
}
