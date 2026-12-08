import type { User } from "../models/User";

const BACKEND_URL = import.meta.env.VITE_BACKEND_URL;

export async function getUsers(): Promise<User[]> {
    const response = await fetch(`${BACKEND_URL}/api/users`);

    if (!response.ok) {
        throw new Error("Failed to fetch users");
    }

    return response.json();
}