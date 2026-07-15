package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 implements a2 {
    public static final c2 a = new c2();

    @Override // androidx.compose.foundation.a2
    public final z1 a(View view, boolean z, long j, float f, float f2, boolean z2, androidx.compose.ui.unit.c cVar, float f3) {
        return new b2(new Magnifier(view));
    }

    @Override // androidx.compose.foundation.a2
    public final boolean b() {
        return false;
    }
}
