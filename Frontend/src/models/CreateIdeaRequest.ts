import type { CreatePostRequest } from "./CreatePostRequest";

export interface CreateIdeaRequest extends CreatePostRequest {
    requiredTagIds: number[];
    memberIds: number[];
}
