import type { RouteObject } from "react-router";

import DashboardPage from "@/pages/dashboard/DashboardPage";
import OrganizationPage from "@/pages/organization/OrganizationPage";
import UserPage from "@/pages/user/UserPage";

import Layout from "@/layout/Layout";
import LoginPage from "@/pages/auth/LoginPage";
import { createBrowserRouter } from "react-router";

export const contentRoutes: RouteObject[] = [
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
        Component: Layout,
        children: contentRoutes,
    },
    {
        path: "/login",
        Component: LoginPage,
    },
];

export const router = createBrowserRouter(routes);
