package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {
    public static final g0 a = new g0();

    public final void a(View view, androidx.compose.ui.input.pointer.q qVar) {
        Context context = view.getContext();
        PointerIcon systemIcon = qVar instanceof androidx.compose.ui.input.pointer.a ? PointerIcon.getSystemIcon(context, ((androidx.compose.ui.input.pointer.a) qVar).b) : PointerIcon.getSystemIcon(context, 1000);
        if (kotlin.jvm.internal.n.d(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
