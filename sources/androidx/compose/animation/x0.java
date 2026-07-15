package androidx.compose.animation;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Function0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(boolean z, Function0 function0) {
        super(1);
        this.b = z;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((androidx.compose.ui.graphics.q0) obj).e(!this.b && ((Boolean) this.c.invoke()).booleanValue());
        return kotlin.c0.a;
    }
}
