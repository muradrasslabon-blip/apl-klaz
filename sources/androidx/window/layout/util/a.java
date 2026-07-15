package androidx.window.layout.util;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final /* synthetic */ a a = new a();
    public static final String b = b.class.getSimpleName();

    public static b a() {
        int i = Build.VERSION.SDK_INT;
        return i >= 30 ? d.b : i >= 29 ? c.e : i >= 28 ? c.d : c.c;
    }
}
