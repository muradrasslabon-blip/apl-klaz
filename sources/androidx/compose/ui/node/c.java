package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.compose.ui.focus.s {
    public static final c a = new c();
    public static Boolean b;

    @Override // androidx.compose.ui.focus.s
    public final void a(boolean z) {
        b = Boolean.valueOf(z);
    }

    @Override // androidx.compose.ui.focus.s
    public final boolean c() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw androidx.compose.material.c.C("canFocus is read before it is written");
    }
}
