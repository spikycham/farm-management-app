import type { RouteObject } from "react-router";

import DashboardPage from "@/pages/dashboard/DashboardPage";
import OrganizationPage from "@/pages/organization/OrganizationPage";
import UserPage from "@/pages/user/UserPage";

import { createBrowserRouter } from "react-router";
import RouteGuard from "@/routes/RouteGuard";
import Layout from "@/layout/Layout";
import LoginPage from "@/pages/auth/LoginPage";
import NotFoundPage from "@/pages/not-found/NotFoundPage";

type AppHandle = {
    nav: string;
    label: string;
};
type AppRouteObject = RouteObject & {
    handle: AppHandle;
};

export const appRoutes: AppRouteObject[] = [
    {
        index: true,
        Component: DashboardPage,
        handle: {
            nav: "/",
            label: "Dashboard",
        },
    },
    {
        path: "organization",
        Component: OrganizationPage,
        handle: {
            nav: "/organization",
            label: "Organization",
        },
    },
    {
        path: "user",
        Component: UserPage,
        handle: {
            nav: "/user",
            label: "User",
        },
    },
];

const routes: RouteObject[] = [
    {
        path: "/",
        element: (
            <RouteGuard to="app">
                <Layout />
            </RouteGuard>
        ),
        children: appRoutes,
    },
    {
        path: "/login",
        element: (
            <RouteGuard to="login">
                <LoginPage />
            </RouteGuard>
        ),
    },
    {
        path: "*",
        Component: NotFoundPage,
    },
];

export const router = createBrowserRouter(routes);
