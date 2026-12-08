import type React from "react";
import { useEffect, useState } from "react";
import { Navigate } from "react-router";

interface Props {
    to: "app" | "login";
    children: React.ReactElement;
}

type AuthStatus = "pending" | "authenticated" | "unauthenticated";

export default function RouteGuard(props: Props) {
    const [status, setStatus] = useState<AuthStatus>("pending");

    useEffect(() => {
        setTimeout(() => setStatus("unauthenticated"), 500);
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
