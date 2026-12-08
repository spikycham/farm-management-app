import { RouterProvider } from "react-router";
import { router } from "@/routes";
import service from "./apis/service";

service;

export default function App() {
    return <RouterProvider router={router} />;
}
