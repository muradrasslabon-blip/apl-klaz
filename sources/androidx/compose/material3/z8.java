package androidx.compose.material3;

import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z8 implements androidx.compose.foundation.layout.n2 {
    @Override // androidx.compose.foundation.layout.n2
    public final Modifier b(float f, Modifier modifier, boolean z) {
        if (f <= 0.0d) {
            androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return modifier.j0(new androidx.compose.foundation.layout.t1(f, z));
    }
}
