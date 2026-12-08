import useAuth from "@/hooks/useAuth";
import type React from "react";
import { Navigate } from "react-router";

interface Props {
    to: "app" | "login";
    children: React.ReactElement;
}

export default function RouteGuard(props: Props) {
    const status = useAuth();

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
