export async function getAuthStatus(): Promise<boolean> {
    try {
        const resp = await fetch("");
        const data = await resp.text();
        switch (data) {
            case "true":
                return true;
            case "false":
                return false;
            default:
                throw new Error("[GET_AUTH_STATUS] invalid authentication status");
        }
    } catch (err) {
        if (err instanceof Error) {
            console.log(err.message);
        }
        return false;
    }
}
