package androidx.compose.foundation.contextmenu;

import androidx.compose.ui.window.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements c0 {
    public final Function0 a;

    public k(Function0 function0) {
        this.a = function0;
    }

    @Override // androidx.compose.ui.window.c0
    public final long a(androidx.compose.ui.unit.k kVar, long j, androidx.compose.ui.unit.m mVar, long j2) {
        long j3 = ((androidx.compose.ui.unit.j) this.a.invoke()).a;
        int iC = c.c(kVar.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), mVar == androidx.compose.ui.unit.m.Ltr);
        return (((long) c.c(kVar.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iC) << 32);
    }
}
