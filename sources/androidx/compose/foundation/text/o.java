package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements androidx.compose.ui.platform.p2 {
    public final /* synthetic */ androidx.compose.ui.platform.p2 a;
    public final /* synthetic */ androidx.compose.ui.platform.p2 b;

    public o(androidx.compose.ui.platform.p2 p2Var) {
        this.b = p2Var;
        this.a = p2Var;
    }

    @Override // androidx.compose.ui.platform.p2
    public final void a(androidx.compose.ui.geometry.c cVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        this.b.a(cVar, null, function02, null, function04, function05);
    }

    @Override // androidx.compose.ui.platform.p2
    public final androidx.compose.ui.platform.q2 getStatus() {
        return this.a.getStatus();
    }

    @Override // androidx.compose.ui.platform.p2
    public final void hide() {
        this.a.hide();
    }
}
