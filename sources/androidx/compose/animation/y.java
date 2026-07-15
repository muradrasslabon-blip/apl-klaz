package androidx.compose.animation;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ ArrayList c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i, ArrayList arrayList) {
        super(1);
        this.b = i;
        this.c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        kotlin.c0 c0Var = kotlin.c0.a;
        ArrayList arrayList = this.c;
        switch (i) {
            case 0:
                androidx.compose.ui.layout.r1 r1Var = (androidx.compose.ui.layout.r1) obj;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    r1Var.g((androidx.compose.ui.layout.s1) arrayList.get(i2), 0, 0, BitmapDescriptorFactory.HUE_RED);
                }
                return c0Var;
            case 1:
                androidx.compose.ui.layout.r1 r1Var2 = (androidx.compose.ui.layout.r1) obj;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    androidx.compose.ui.layout.r1.k(r1Var2, (androidx.compose.ui.layout.s1) arrayList.get(i3), 0, 0);
                }
                return c0Var;
            case 2:
                androidx.compose.ui.layout.r1 r1Var3 = (androidx.compose.ui.layout.r1) obj;
                int size3 = arrayList.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    androidx.compose.ui.layout.r1.j(r1Var3, (androidx.compose.ui.layout.s1) arrayList.get(i4), 0, 0);
                }
                return c0Var;
            case 3:
                androidx.compose.ui.layout.r1 r1Var4 = (androidx.compose.ui.layout.r1) obj;
                int size4 = arrayList.size() - 1;
                if (size4 >= 0) {
                    int i5 = 0;
                    while (true) {
                        androidx.compose.ui.layout.r1.j(r1Var4, (androidx.compose.ui.layout.s1) arrayList.get(i5), 0, 0);
                        if (i5 != size4) {
                            i5++;
                        }
                    }
                }
                return c0Var;
            default:
                arrayList.get(((Number) obj).intValue());
                return null;
        }
    }
}
