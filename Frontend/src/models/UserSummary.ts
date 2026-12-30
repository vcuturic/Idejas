export type UserRole = "USER" | "MODERATOR" | "ADMIN";

export interface UserSummary {
    id: number;
    username: string;
    displayName: string | null;
    profilePictureUrl: string | null;
    role: UserRole;
}
