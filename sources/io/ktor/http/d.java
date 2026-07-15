package io.ktor.http;

import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final e a;
    public static final e b;

    static {
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        new e("text", "*", g0Var);
        a = new e("text", "plain", g0Var);
        new e("text", "css", g0Var);
        new e("text", "csv", g0Var);
        new e("text", SMConstants.HTML, g0Var);
        new e("text", "javascript", g0Var);
        new e("text", "vcard", g0Var);
        new e("text", "xml", g0Var);
        b = new e("text", "event-stream", g0Var);
    }
}
