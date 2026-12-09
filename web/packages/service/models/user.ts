export type UserRole = "ROOT" | "ADMIN" | "COLLECTOR" | "USER";

export interface User {
    id: string;
    organization_id: string;
    email: string;
    name: string;
    role: UserRole;
    created_at: string;
}
