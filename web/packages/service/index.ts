type ServiceResponseKind = "text" | "json";

type RequestParams = Record<string, string | number>;

interface ServiceGetOption<K extends ServiceResponseKind> {
    params?: RequestParams;
    kind?: K;
}

class ServiceVisitor {
    private base: URL;
    private callbacks: Map<number, Set<() => void>> = new Map();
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
        const set = this.callbacks.get(status) ?? new Set();
        set.add(cb);
        this.callbacks.set(status, set);
    }
    // Run the callbacks when status achieves.
    private executeCallback(status: number) {
        const set = this.callbacks.get(status) ?? new Set();
        for (const cb of set) {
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

        const resp = await fetch(url);
        if (!resp.ok) throw new Error(`GET ${resp.status}: ${path}`);

        this.executeCallback(resp.status);

        switch (kind) {
            case "text":
                return resp.text();
            case "json":
                return resp.json();
        }
    }

    // PERF: not sure if these 3 methods need overload for text response.
    public async post<Req extends object, Res extends object>(
        path: string,
        body: Req,
    ): Promise<Res> {
        const url = new URL(path, this.base);

        const resp = await fetch(url, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(body),
        });
        if (!resp.ok) throw new Error(`POST ${resp.status}: ${path}`);

        this.executeCallback(resp.status);

        const data = (await resp.json()) satisfies Res;
        return data;
    }

    public async patch<Req extends object, Res extends object>(
        path: string,
        body: Req,
    ): Promise<Res> {
        const url = new URL(path, this.base);

        const resp = await fetch(url, {
            method: "PATCH",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(body),
        });
        if (!resp.ok) throw new Error(`PATCH ${resp.status}: ${path}`);

        this.executeCallback(resp.status);

        const data = (await resp.json()) satisfies Res;
        return data;
    }

    public async delete(path: string) {
        const url = new URL(path, this.base);

        const resp = await fetch(url, {
            method: "DELETE",
            headers: { "Content-Type": "application/json" },
        });
        if (!resp.ok) throw new Error(`DELETE ${resp.status}: ${path}`);

        this.executeCallback(resp.status);

        if (resp.status === 204) return;
    }
}

const service = new ServiceVisitor(new URL("http://localhost:8080"));
// service.registerCallback(401, () => {
//     console.log("LOG OUT!!");
// });
// service.get("/api/user/me");
export default service;
