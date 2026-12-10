import type { RequestAuthLogin } from "@web/service/dtos/auth";
import type { ResponseUser } from "@web/service/dtos/user";

import { useState } from "react";
import { useNavigate } from "react-router";

import service from "@web/service";

import styles from "./index.module.css";

export default function LoginPage() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");

    const [errorPrompt, setErrorPrompt] = useState("");

    const navigate = useNavigate();
    const login = async (e: React.SubmitEvent<HTMLFormElement>) => {
        e.preventDefault();

        const formdata = new FormData(e.target);
        const email = formdata.get("email") as string;
        const password = formdata.get("password") as string;

        // TODO: validate the input and call message.
        if (!email) {
            setErrorPrompt("please provide email");
            return;
        }
        if (!password) {
            setErrorPrompt("please provide password");
            return;
        }

        try {
            const resp = await service.post<RequestAuthLogin, ResponseUser>("/api/auth/login", {
                body: {
                    email,
                    password,
                },
            });
            // TODO: set user store.
            console.log(resp);

            navigate("/");
        } catch (e) {
            console.log(e);
        }
    };

    return (
        <div className={styles["container"]}>
            <h3 className={styles["title"]}>Log in to Your Account</h3>

            <form className={styles["form"]} onSubmit={login}>
                <section>
                    <label htmlFor="username">Username</label>
                    <input
                        id="email"
                        name="email"
                        type="text"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                    />
                </section>
                <section>
                    <label htmlFor="password">Password</label>
                    <input
                        id="password"
                        name="password"
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />
                </section>

                {errorPrompt.length > 0 && <div className="error_prompt">{errorPrompt}</div>}
                <button>Log In</button>
            </form>
        </div>
    );
}
