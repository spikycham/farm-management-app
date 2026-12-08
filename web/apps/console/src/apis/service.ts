type ServiceResponseKind = "text" | "json";

type RequestParams = Record<string, string | number>;

interface ServiceGetOption<K extends ServiceResponseKind> {
    params?: RequestParams;
    kind?: K;
}

class ServiceVisitor {
    private base: URL;
    private unauthorizedHandler: (() => void) | null = null;
    constructor(base: URL) {
        this.base = base;
    }

    private parseRequestParams(params: RequestParams): string {
        const paramStr = Object.entries(params)
            .map(([k, v]) => `${k}=${v}`)
            .join("&");
        return paramStr === "" ? "" : `?${paramStr}`;
    }

    // Execute the unauthorized response handler
    // like to navigate to /login path.
    private validateUnauthorized(status: number) {
        if (status !== 401 || !this.unauthorizedHandler) return;
        this.unauthorizedHandler();
    }

    public handleUnauthorized(fn: () => void) {
        this.unauthorizedHandler = fn;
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
            this.validateUnauthorized(resp.status);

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
            this.validateUnauthorized(resp.status);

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
            this.validateUnauthorized(resp.status);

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
            this.validateUnauthorized(resp.status);

            if (resp.status === 204) return;
        } catch {
            throw new Error("[SERVICE] delete response error: " + path);
        }
    }
}

const service = new ServiceVisitor(new URL("http://localhost:8080"));
service.get("/api/user/me");
export default service;
