package ebk.design.examples.compose.radiobutton;

import androidx.compose.runtime.b1;
import java.util.ArrayList;
import java.util.List;
import kotlin.c0;
import kotlin.collections.w;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(b1 b1Var, int i, int i2) {
        this.a = i2;
        this.b = b1Var;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        int i2 = this.c;
        b1 b1Var = this.b;
        switch (i) {
            case 0:
                List list = (List) b1Var.getValue();
                ArrayList arrayList = new ArrayList(x.o(list, 10));
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        w.n();
                        throw null;
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    if (i3 == i2 && !zBooleanValue) {
                        zBooleanValue = true;
                    } else if (i3 != i2 && zBooleanValue) {
                        zBooleanValue = false;
                    }
                    arrayList.add(Boolean.valueOf(zBooleanValue));
                    i3 = i4;
                }
                b1Var.setValue(arrayList);
                return c0Var;
            default:
                List list2 = (List) b1Var.getValue();
                ArrayList arrayList2 = new ArrayList(x.o(list2, 10));
                int i5 = 0;
                for (Object obj2 : list2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        w.n();
                        throw null;
                    }
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    if (i5 == i2 && !zBooleanValue2) {
                        zBooleanValue2 = true;
                    } else if (i5 != i2 && zBooleanValue2) {
                        zBooleanValue2 = false;
                    }
                    arrayList2.add(Boolean.valueOf(zBooleanValue2));
                    i5 = i6;
                }
                b1Var.setValue(arrayList2);
                return c0Var;
        }
    }
}
