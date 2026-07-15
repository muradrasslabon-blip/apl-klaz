package coil3;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.g0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final List a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public final kotlin.r f;
    public final kotlin.r g;

    public d(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        final int i = 0;
        this.f = new kotlin.r(new Function0(this) { // from class: coil3.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                g0 g0Var = g0.a;
                int i3 = 0;
                d dVar = this.b;
                switch (i2) {
                    case 0:
                        List list6 = dVar.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i3 < size) {
                            b0.s((List) ((Function0) list6.get(i3)).invoke(), arrayList);
                            i3++;
                        }
                        dVar.d = g0Var;
                        return arrayList;
                    default:
                        List list7 = dVar.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i3 < size2) {
                            b0.s((List) ((Function0) list7.get(i3)).invoke(), arrayList2);
                            i3++;
                        }
                        dVar.e = g0Var;
                        return arrayList2;
                }
            }
        });
        final int i2 = 1;
        this.g = new kotlin.r(new Function0(this) { // from class: coil3.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i22 = i2;
                g0 g0Var = g0.a;
                int i3 = 0;
                d dVar = this.b;
                switch (i22) {
                    case 0:
                        List list6 = dVar.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i3 < size) {
                            b0.s((List) ((Function0) list6.get(i3)).invoke(), arrayList);
                            i3++;
                        }
                        dVar.d = g0Var;
                        return arrayList;
                    default:
                        List list7 = dVar.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i3 < size2) {
                            b0.s((List) ((Function0) list7.get(i3)).invoke(), arrayList2);
                            i3++;
                        }
                        dVar.e = g0Var;
                        return arrayList2;
                }
            }
        });
    }
}
