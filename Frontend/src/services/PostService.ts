import type { Post } from "../models/Post";
import type { CreatePostRequest } from "../models/CreatePostRequest"

const BACKEND_URL = import.meta.env.VITE_BACKEND_URL;

export async function getPosts(): Promise<Post[]> {
    const response = await fetch(`${BACKEND_URL}/api/posts`);

    if (!response.ok) {
        throw new Error("Failed to fetch posts");
    }

    return response.json();
}

export async function getPost(id: number): Promise<Post> {
    const response = await fetch(`${BACKEND_URL}/api/posts/${id}`);

    if (!response.ok) {
        throw new Error("Failed to fetch post");
    }

    return response.json();
}

export async function createPost(request: CreatePostRequest): Promise<Post> {
    const response = await fetch(`${BACKEND_URL}/api/posts`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(request)
    });

    if (!response.ok) {
        throw new Error("Failed to create post");
    }

    return response.json();
}