package sh.calvin.reorderable;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends kotlin.jvm.internal.p implements Function1 {
    public static final j c;
    public static final j d;
    public final /* synthetic */ int b;

    static {
        int i = 1;
        c = new j(i, 0);
        d = new j(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                long j = ((androidx.compose.ui.geometry.b) obj).a;
                return kotlin.c0.a;
            default:
                ((a0) obj).getClass();
                return Boolean.TRUE;
        }
    }
}
