package androidx.compose.foundation.interaction;

import androidx.compose.runtime.b1;
import java.util.ArrayList;
import kotlin.c0;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ b1 c;

    public /* synthetic */ f(ArrayList arrayList, b1 b1Var, int i) {
        this.a = i;
        this.b = arrayList;
        this.c = b1Var;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object emit(Object obj, Continuation continuation) {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.c;
        ArrayList arrayList = this.b;
        switch (i) {
            case 0:
                j jVar = (j) obj;
                if (jVar instanceof d) {
                    arrayList.add(jVar);
                } else if (jVar instanceof e) {
                    arrayList.remove(((e) jVar).a);
                }
                b1Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                j jVar2 = (j) obj;
                if (jVar2 instanceof h) {
                    arrayList.add(jVar2);
                } else if (jVar2 instanceof i) {
                    arrayList.remove(((i) jVar2).a);
                }
                b1Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                j jVar3 = (j) obj;
                if (jVar3 instanceof n) {
                    arrayList.add(jVar3);
                } else if (jVar3 instanceof o) {
                    arrayList.remove(((o) jVar3).a);
                } else if (jVar3 instanceof m) {
                    arrayList.remove(((m) jVar3).a);
                }
                b1Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return c0Var;
    }
}
