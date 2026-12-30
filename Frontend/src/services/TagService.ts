import type { Tag } from "../models/Tag";

const BACKEND_URL = import.meta.env.VITE_BACKEND_URL;

export async function getTags(): Promise<Tag[]> {
    const response = await fetch(`${BACKEND_URL}/api/tags`);

    if (!response.ok) {
        throw new Error("Failed to fetch tags");
    }

    return response.json();
}
