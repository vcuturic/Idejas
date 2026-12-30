import type { CreateIdeaRequest } from "../models/CreateIdeaRequest";
import type { Post } from "../models/Post";

const BACKEND_URL = import.meta.env.VITE_BACKEND_URL;

export async function createIdea(request: CreateIdeaRequest): Promise<Post> {
    const response = await fetch(`${BACKEND_URL}/api/ideas`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(request)
    });

    if (!response.ok) {
        throw new Error("Failed to create idea");
    }

    return response.json();
}
