import Layout from "@/layout/Layout";
import LoginPage from "@/pages/auth/LoginPage";
import DashboardPage from "@/pages/dashboard/DashboardPage";
import OrganizationPage from "@/pages/organization/OrganizationPage";
import UserPage from "@/pages/user/UserPage";
import { createBrowserRouter } from "react-router";
import type { RouteObject } from "react-router";

const contentPages: RouteObject[] = [
    {
        index: true,
        Component: DashboardPage,
    },
    {
        path: "organization",
        Component: OrganizationPage,
    },
    {
        path: "user",
        Component: UserPage,
    },
];

const routes: RouteObject[] = [
    {
        path: "",
        Component: Layout,
        children: contentPages,
    },
    {
        path: "/login",
        Component: LoginPage,
    },
];

export const router = createBrowserRouter(routes);
