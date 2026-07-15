package io.ktor.http;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final e a;
    public static final e b;

    static {
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        new e("application", "*", g0Var);
        new e("application", "atom+xml", g0Var);
        new e("application", "cbor", g0Var);
        a = new e("application", "json", g0Var);
        new e("application", "hal+json", g0Var);
        new e("application", "javascript", g0Var);
        b = new e("application", "octet-stream", g0Var);
        new e("application", "rss+xml", g0Var);
        new e("application", "soap+xml", g0Var);
        new e("application", "xml", g0Var);
        new e("application", "xml-dtd", g0Var);
        new e("application", "yaml", g0Var);
        new e("application", "zip", g0Var);
        new e("application", "gzip", g0Var);
        new e("application", "x-www-form-urlencoded", g0Var);
        new e("application", "pdf", g0Var);
        new e("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet", g0Var);
        new e("application", "vnd.openxmlformats-officedocument.wordprocessingml.document", g0Var);
        new e("application", "vnd.openxmlformats-officedocument.presentationml.presentation", g0Var);
        new e("application", "protobuf", g0Var);
        new e("application", "wasm", g0Var);
        new e("application", "problem+json", g0Var);
        new e("application", "problem+xml", g0Var);
    }
}
