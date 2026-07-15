package androidx.compose.material;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    public final androidx.camera.camera2.pipe.config.c a;

    public m0(n0 n0Var, Function1 function1) {
        int i = 4;
        this.a = new androidx.camera.camera2.pipe.config.c(n0Var, new androidx.compose.foundation.text.input.internal.p0(this, i), new androidx.compose.foundation.text.input.internal.l0(this, i), l0.a, function1);
    }

    public final androidx.compose.ui.unit.c a() {
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }
}
