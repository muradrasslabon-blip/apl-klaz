package androidx.compose.ui.platform;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ComposeView extends AbstractComposeView {
    public final androidx.compose.runtime.b1 i;
    public boolean j;

    public ComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = androidx.compose.runtime.s.I(null);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void a(Composer composer, int i) {
        androidx.compose.runtime.r rVar = (androidx.compose.runtime.r) composer;
        rVar.h0(420213850);
        int i2 = 4;
        int i3 = (rVar.i(this) ? 4 : 2) | i;
        if (rVar.W(i3 & 1, (i3 & 3) != 2)) {
            Function2 function2 = (Function2) ((androidx.compose.runtime.o2) this.i).getValue();
            if (function2 == null) {
                rVar.f0(-1238823553);
            } else {
                rVar.f0(98585282);
                function2.invoke(rVar, 0);
            }
            rVar.r(false);
        } else {
            rVar.Z();
        }
        androidx.compose.runtime.p1 p1VarV = rVar.v();
        if (p1VarV != null) {
            p1VarV.d = new androidx.compose.animation.h(this, i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.platform.ComposeView";
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.j;
    }

    public final void setContent(Function2 function2) {
        this.j = true;
        ((androidx.compose.runtime.o2) this.i).setValue(function2);
        if (isAttachedToWindow()) {
            c();
        }
    }

    public ComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public ComposeView(Context context) {
        this(context, null, 6, 0);
    }

    public /* synthetic */ ComposeView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
