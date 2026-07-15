package androidx.compose.ui.scrollcapture;

import kotlin.c0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p implements Function1 {
    public static final b c;
    public static final b d;
    public static final b e;
    public final /* synthetic */ int b;

    static {
        int i = 1;
        c = new b(i, 0);
        d = new b(i, 1);
        e = new b(i, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                ((Number) obj).longValue();
                return c0.a;
            case 1:
                return Integer.valueOf(((i) obj).b);
            default:
                return Integer.valueOf(((i) obj).c.b());
        }
    }
}
