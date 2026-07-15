package sh.calvin.reorderable;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends kotlin.jvm.internal.p implements Function2 {
    public static final z c;
    public static final z d;
    public final /* synthetic */ int b;

    static {
        int i = 2;
        c = new z(i, 0);
        d = new z(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = false;
        switch (this.b) {
            case 0:
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) obj;
                androidx.compose.ui.geometry.c cVar2 = (androidx.compose.ui.geometry.c) obj2;
                cVar.getClass();
                cVar2.getClass();
                float f = cVar.b;
                float f2 = cVar.d;
                float fG = androidx.compose.ui.geometry.b.g(cVar2.f());
                if (fG >= f && fG < f2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                androidx.compose.ui.geometry.c cVar3 = (androidx.compose.ui.geometry.c) obj;
                androidx.compose.ui.geometry.c cVar4 = (androidx.compose.ui.geometry.c) obj2;
                cVar3.getClass();
                cVar4.getClass();
                float f3 = cVar3.a;
                float f4 = cVar3.c;
                float f5 = androidx.compose.ui.geometry.b.f(cVar4.f());
                if (f5 >= f3 && f5 < f4) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
