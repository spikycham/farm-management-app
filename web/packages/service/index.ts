type ServiceResponseKind = "text" | "json";

type RequestParams = Record<string, string | number>;

interface ServiceGetOption<K extends ServiceResponseKind> {
    params?: RequestParams;
    kind?: K;
}

class ServiceVisitor {
    private base: URL;
    private callbacks: Map<number, Array<() => void>> = new Map();
    constructor(base: URL) {
        this.base = base;
    }

    private parseRequestParams(params: RequestParams): string {
        const paramStr = Object.entries(params)
            .map(([k, v]) => `${k}=${v}`)
            .join("&");
        return paramStr === "" ? "" : `?${paramStr}`;
    }

    // Register the callback functions.
    public registerCallback(status: number, cb: () => void) {
        const cbArr = this.callbacks.get(status) ?? [];
        cbArr.push(cb);
        this.callbacks.set(status, cbArr);
    }
    // Run the callbacks when status achieves.
    private executeCallback(status: number) {
        const cbArr = this.callbacks.get(status) ?? [];
        for (const cb of cbArr) {
            cb();
        }
    }

    async get(path: string, opts?: ServiceGetOption<"text">): Promise<string>;
    async get<R extends object>(path: string, opts?: ServiceGetOption<"json">): Promise<R>;
    public async get<R extends object>(
        path: string,
        opts?: ServiceGetOption<ServiceResponseKind>,
    ): Promise<string | R> {
        const { kind = "text", params = {} } = opts ?? {};

        path += this.parseRequestParams(params);
        const url = new URL(path, this.base);

        try {
            const resp = await fetch(url);

            this.executeCallback(resp.status);

            switch (kind) {
                case "text":
                    return resp.text();
                case "json":
                    return resp.json();
            }
        } catch {
            throw new Error("[SERVICE] get response error: " + path);
        }
    }

    // PERF: not sure if these 3 methods need overload for text response.
    public async post<Req extends object, Res extends object>(
        path: string,
        body: Req,
    ): Promise<Res> {
        const url = new URL(path, this.base);

        try {
            const resp = await fetch(url, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(body),
            });

            this.executeCallback(resp.status);

            const data = (await resp.json()) satisfies Res;
            return data;
        } catch {
            throw new Error("[SERVICE] post response error: " + path);
        }
    }

    public async patch<Req extends object, Res extends object>(
        path: string,
        body: Req,
    ): Promise<Res> {
        const url = new URL(path, this.base);

        try {
            const resp = await fetch(url, {
                method: "PATCH",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(body),
            });

            this.executeCallback(resp.status);

            const data = (await resp.json()) satisfies Res;
            return data;
        } catch {
            throw new Error("[SERVICE] patch response error: " + path);
        }
    }

    public async delete(path: string) {
        const url = new URL(path, this.base);

        try {
            const resp = await fetch(url, {
                method: "DELETE",
                headers: { "Content-Type": "application/json" },
            });

            this.executeCallback(resp.status);

            if (resp.status === 204) return;
        } catch {
            throw new Error("[SERVICE] delete response error: " + path);
        }
    }
}

const service = new ServiceVisitor(new URL("http://localhost:8080"));
// service.registerCallback(401, () => {
//     console.log("LOG OUT!!");
// });
// service.get("/api/user/me");
export default service;
