import type { User, UserRole } from "../models/user";

export interface RequestCreateUser {
    organization_id: string;
    email: string;
    password: string;
    name: string;
    role: UserRole;
}

export interface RequestPatchPassword {
    current_password: string;
    new_password: string;
}

export interface RquestUpdateUser {
    organization_id: string;
    email: string;
    name: string;
    role: UserRole;
}

export type ResponseUser = User;
