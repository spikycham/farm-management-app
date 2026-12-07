import { NavLink, Outlet } from "react-router";
import styles from "./index.module.css";
import { contentRoutes } from "@/routes";

export default function Layout() {
    return (
        <main className={styles["layout_main"]}>
            <section className={styles["nav"]}>
                <ul>
                    {contentRoutes.map((r) => (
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
