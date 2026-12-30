import type { Tag } from "./Tag";
import type { UserSummary } from "./UserSummary";

export interface IdeaMember {
    user: UserSummary;
    teamRole: string;
}

export interface IdeaDetails {
    requiredTags: Tag[];
    members: IdeaMember[];
}
