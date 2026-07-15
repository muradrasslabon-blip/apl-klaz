package androidx.webkit.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends b {
    @Override // androidx.webkit.internal.c
    public final boolean b() {
        if (!super.b() || !okhttp3.internal.platform.android.g.O("MULTI_PROCESS")) {
            return false;
        }
        int i = androidx.webkit.h.a;
        if (l.c.b()) {
            return n.a.getStatics().isMultiProcessEnabled();
        }
        throw l.a();
    }
}
