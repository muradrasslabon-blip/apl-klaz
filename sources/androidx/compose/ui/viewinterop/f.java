package androidx.compose.ui.viewinterop;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.p implements Function0 {
    public static final f c;
    public static final f d;
    public static final f e;
    public final /* synthetic */ int b;

    static {
        int i = 0;
        c = new f(i, 0);
        d = new f(i, 1);
        e = new f(i, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        int i = this.b;
        return c0.a;
    }
}
