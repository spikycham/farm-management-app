import { useEffect, useState } from "react";
import { getAuthStatus } from "@/apis/auth/get-auth-status";

type AuthStatus = "pending" | "authenticated" | "unauthenticated";

export default function useAuth() {
    const [status, setStatus] = useState<AuthStatus>("pending");

    useEffect(() => {
        getAuthStatus().then((active) => {
            if (active) {
                setStatus("authenticated");
                return;
            }
            setStatus("unauthenticated");
        });
    }, []);

    return status;
}
