package io.ktor.http;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final e a;

    static {
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        new e("multipart", "*", g0Var);
        new e("multipart", "mixed", g0Var);
        new e("multipart", "alternative", g0Var);
        new e("multipart", "related", g0Var);
        a = new e("multipart", "form-data", g0Var);
        new e("multipart", "signed", g0Var);
        new e("multipart", "encrypted", g0Var);
        new e("multipart", "byteranges", g0Var);
    }
}
