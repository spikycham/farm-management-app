import type { User } from "@web/service/models/user";

import { useEffect, useState } from "react";
import { Navigate } from "react-router";

import service from "@web/service";

interface Props {
    to: "app" | "login";
    children: React.ReactElement;
}

type AuthStatus = "pending" | "authenticated" | "unauthenticated";

// PERF: what is the best practice for checking user session status?
// I always think this way (show the checking prompt) is not good.
export default function RouteGuard(props: Props) {
    const [status, setStatus] = useState<AuthStatus>("pending");

    const check = () => {
        // At least show the pending status for 500ms,
        // otherwise the screen will flash.
        Promise.allSettled([
            service.get<User>("/api/user/me"),
            new Promise((resolve) => setTimeout(() => resolve(0), 500)),
        ])
            .then(([user]) => {
                if (user.status === "rejected") throw new Error();
                console.log(user);
                setStatus("authenticated");
            })
            .catch(() => {
                setStatus("unauthenticated");
            });
    };

    useEffect(() => {
        check();
    }, []);

    if (status === "pending") {
        return <div>Authentication Checking...</div>;
    }

    if (props.to === "login" && status === "authenticated") {
        return <Navigate to="/" replace />;
    }
    if (props.to === "app" && status === "unauthenticated") {
        return <Navigate to="/login" replace />;
    }

    return props.children;
}
