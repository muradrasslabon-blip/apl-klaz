package androidx.compose.ui.text.input;

import androidx.compose.ui.graphics.i0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.p implements Function1 {
    public static final b c;
    public static final b d;
    public static final b e;
    public static final b f;
    public static final b g;
    public static final b h;
    public final /* synthetic */ int b;

    static {
        int i = 1;
        c = new b(i, 0);
        d = new b(i, 1);
        e = new b(i, 2);
        f = new b(i, 3);
        g = new b(i, 4);
        h = new b(i, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        int i = this.b;
        kotlin.c0 c0Var = kotlin.c0.a;
        switch (i) {
            case 0:
                float[] fArr = ((i0) obj).a;
                break;
            case 1:
                float[] fArr2 = ((i0) obj).a;
                break;
            case 2:
                break;
            case 3:
                int i2 = ((i) obj).a;
                break;
            case 4:
                break;
            default:
                int i3 = ((i) obj).a;
                break;
        }
        return c0Var;
    }
}
