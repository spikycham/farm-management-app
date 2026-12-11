import type { User } from "@web/service/models/user";

import { create } from "zustand";

type UserState = {
    user: User | null;
    initialized: boolean;
};

type UserActions = {
    setUser: (user: User) => void;
    clearUser: () => void;
};

const initialState: UserState = {
    user: null,
    initialized: false,
};

export const useUserStore = create<UserState & UserActions>((set) => ({
    ...initialState,

    setUser: (user: User) => set((state) => ({ ...user, ...state })),
    clearUser: () => set((state) => ({ ...initialState, ...state })),
}));
