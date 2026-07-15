package ebk.ui.plp.screens;

import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.internal.e1;
import androidx.compose.ui.platform.k1;
import androidx.compose.ui.platform.m2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements KeyboardActionHandler {
    public final /* synthetic */ m2 a;
    public final /* synthetic */ androidx.compose.ui.focus.l b;

    public l(m2 m2Var, androidx.compose.ui.focus.l lVar) {
        this.a = m2Var;
        this.b = lVar;
    }

    @Override // androidx.compose.foundation.text.input.KeyboardActionHandler
    public final void a(e1 e1Var) {
        m2 m2Var = this.a;
        if (m2Var != null) {
            ((k1) m2Var).a();
        }
        ((androidx.compose.ui.focus.q) this.b).b(false);
    }
}
