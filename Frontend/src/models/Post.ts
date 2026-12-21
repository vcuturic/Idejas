import type { User } from "./User";

export interface Post {
    id: number;
    title: string | null;
    content: string;
    author: User;
    createdAt: string;
}