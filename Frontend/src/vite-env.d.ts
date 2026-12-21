interface ImportMetaEnv {
    readonly VITE_BACKEND_URL: string,
    readonly VITE_PRIMEUI_LICENSE: string;
}

interface ImportMeta {
    readonly env: ImportMetaEnv;
}