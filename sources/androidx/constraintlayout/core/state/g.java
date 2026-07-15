package androidx.constraintlayout.core.state;

import androidx.constraintlayout.compose.u;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class g extends b implements androidx.constraintlayout.core.state.helpers.e {
    public final u k0;
    public final l l0;
    public final ArrayList m0;

    public g(u uVar, l lVar) {
        super(uVar);
        this.m0 = new ArrayList();
        this.k0 = uVar;
        this.l0 = lVar;
    }

    @Override // androidx.constraintlayout.core.state.b, androidx.constraintlayout.core.state.h
    public final androidx.constraintlayout.core.widgets.g b() {
        return s();
    }

    public final void q(Object... objArr) {
        Collections.addAll(this.m0, objArr);
    }

    public final void r() {
        super.apply();
    }

    public androidx.constraintlayout.core.widgets.m s() {
        return null;
    }

    @Override // androidx.constraintlayout.core.state.b, androidx.constraintlayout.core.state.h
    public void apply() {
    }
}
