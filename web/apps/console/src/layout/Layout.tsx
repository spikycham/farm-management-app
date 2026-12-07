import { Outlet } from "react-router";

export default function Layout() {
    return (
        <main>
            <div>Layout</div>
            <Outlet />
        </main>
    );
}
