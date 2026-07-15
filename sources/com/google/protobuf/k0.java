package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends m0 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // com.google.protobuf.m0
    public final void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) x1.c.i(j, obj);
        if (list instanceof j0) {
            objUnmodifiableList = ((j0) list).D0();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof c1) && (list instanceof f0)) {
                b bVar = (b) ((f0) list);
                boolean z = bVar.a;
                if (z && z) {
                    bVar.a = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        x1.o(obj, j, objUnmodifiableList);
    }

    @Override // com.google.protobuf.m0
    public final void b(Object obj, long j, Object obj2) {
        List list;
        List list2;
        w1 w1Var = x1.c;
        List list3 = (List) w1Var.i(j, obj2);
        int size = list3.size();
        List list4 = (List) w1Var.i(j, obj);
        if (list4.isEmpty()) {
            List i0Var = list4 instanceof j0 ? new i0(size) : ((list4 instanceof c1) && (list4 instanceof f0)) ? ((f0) list4).b0(size) : new ArrayList(size);
            x1.o(obj, j, i0Var);
            list2 = i0Var;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                x1.o(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof s1) {
                s1 s1Var = (s1) list4;
                i0 i0Var2 = new i0(s1Var.size() + size);
                i0Var2.addAll(s1Var);
                x1.o(obj, j, i0Var2);
                list = i0Var2;
            } else {
                boolean z = list4 instanceof c1;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof f0;
                    list2 = list4;
                    if (z2) {
                        f0 f0Var = (f0) list4;
                        list2 = list4;
                        if (!((b) f0Var).a) {
                            f0 f0VarB0 = f0Var.b0(list4.size() + size);
                            x1.o(obj, j, f0VarB0);
                            list2 = f0VarB0;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        x1.o(obj, j, list3);
    }
}
