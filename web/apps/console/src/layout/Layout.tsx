import { NavLink, Outlet } from "react-router";
import { appRoutes } from "@/routes";

import styles from "./index.module.css";

export default function Layout() {
    return (
        <main className={styles["layout_main"]}>
            <section className={styles["nav"]}>
                <ul>
                    {appRoutes.map((r) => (
                        <li key={r.path}>
                            <NavLink to={r.handle.nav}>{r.handle.label}</NavLink>
                        </li>
                    ))}
                </ul>
            </section>

            <section>
                <Outlet />
            </section>
        </main>
    );
}
