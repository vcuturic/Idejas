import type { IdeaDetails } from "./IdeaDetails";
import type { UserSummary } from "./UserSummary";

export interface Post {
    id: number;
    title: string | null;
    content: string;
    author: UserSummary;
    createdAt: string;
    // null for a standard post
    idea: IdeaDetails | null;
}
