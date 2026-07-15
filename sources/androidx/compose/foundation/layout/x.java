package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements w {
    public static final x a = new x();

    @Override // androidx.compose.foundation.layout.w
    public final Modifier a(Modifier modifier, androidx.compose.ui.e eVar) {
        return modifier.j0(new o(eVar, false));
    }

    @Override // androidx.compose.foundation.layout.w
    public final Modifier b(Modifier modifier) {
        return modifier.j0(new o(androidx.compose.ui.c.e, true));
    }
}
