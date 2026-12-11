import { NavLink, Outlet, useNavigate } from "react-router";
import { appRoutes } from "@/routes";

import styles from "./index.module.css";
import service from "@web/service";

export default function Layout() {
    const navigate = useNavigate();

    return (
        <main className={styles["layout_main"]}>
            <section className={styles["nav"]}>
                <ul>
                    {appRoutes.map((r) => (
                        <li key={r.handle.nav}>
                            <NavLink to={r.handle.nav}>{r.handle.label}</NavLink>
                        </li>
                    ))}
                </ul>

                {/* TODO: used to test log out here. */}
                <button
                    onClick={() => {
                        service
                            .post("/api/auth/logout", {
                                kind: "empty",
                            })
                            .then(() => navigate("/login"));
                    }}
                >
                    Log Out
                </button>
            </section>

            <section>
                <Outlet />
            </section>
        </main>
    );
}
