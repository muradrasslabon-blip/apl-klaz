package androidx.compose.ui.platform;

import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t1 implements kotlin.coroutines.e, w2, androidx.compose.ui.text.font.g {
    public static final /* synthetic */ t1 b = new t1(0);
    public static final t1 c = new t1(1);
    public static final t1 d = new t1(2);
    public static final e3 e = new e3();
    public final /* synthetic */ int a;

    public /* synthetic */ t1(int i) {
        this.a = i;
    }

    @Override // androidx.compose.ui.platform.w2
    public Function0 a(AbstractComposeView abstractComposeView) {
        int i = 0;
        switch (this.a) {
            case 1:
                r2 r2Var = new r2(abstractComposeView, i);
                abstractComposeView.addOnAttachStateChangeListener(r2Var);
                return new androidx.compose.ui.draw.e(7, abstractComposeView, r2Var);
            default:
                if (!abstractComposeView.isAttachedToWindow()) {
                    kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
                    v2 v2Var = new v2(abstractComposeView, j0Var, i);
                    abstractComposeView.addOnAttachStateChangeListener(v2Var);
                    j0Var.a = new androidx.compose.ui.draw.e(8, abstractComposeView, v2Var);
                    return new u2(0, j0Var);
                }
                LifecycleOwner lifecycleOwnerA = androidx.lifecycle.l1.a(abstractComposeView);
                if (lifecycleOwnerA != null) {
                    return y2.a(abstractComposeView, lifecycleOwnerA.getLifecycle());
                }
                androidx.compose.ui.internal.a.c("View tree for " + abstractComposeView + " has no ViewTreeLifecycleOwner");
                com.google.gson.internal.b.u();
                return null;
        }
    }
}
