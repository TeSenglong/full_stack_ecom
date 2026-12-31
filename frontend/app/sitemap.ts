import type { MetadataRoute } from "next";

export default function sitemap(): MetadataRoute.Sitemap {
  return [
    {
      url: "https://mohaori-store.vercel.app/",
      lastModified: new Date(),
    },
  ];
}
