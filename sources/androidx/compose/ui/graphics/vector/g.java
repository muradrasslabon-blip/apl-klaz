package androidx.compose.ui.graphics.vector;

import android.graphics.PathMeasure;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.p implements Function0 {
    public static final g c;
    public static final g d;
    public final /* synthetic */ int b;

    static {
        int i = 0;
        c = new g(i, 0);
        d = new g(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new androidx.compose.ui.graphics.l(new PathMeasure());
            default:
                return kotlin.c0.a;
        }
    }
}
