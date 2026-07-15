package androidx.camera.camera2.impl;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface w2 {
    static kotlinx.coroutines.i0 k(w2 w2Var, Map map) {
        return w2Var.h(map, v2.DEFAULT, u2.b);
    }

    kotlinx.coroutines.i0 a(List list, List list2, List list3, androidx.camera.camera2.pipe.s0 s0Var, androidx.camera.camera2.pipe.a aVar, long j);

    Object b(kotlin.coroutines.jvm.internal.i iVar);

    List c(ArrayList arrayList, int i, int i2, int i3);

    void close();

    kotlinx.coroutines.i0 d(LinkedHashSet linkedHashSet, boolean z);

    kotlinx.coroutines.i0 e();

    kotlinx.coroutines.i0 f();

    kotlinx.coroutines.i0 g(List list, List list2, List list3);

    kotlinx.coroutines.i0 h(Map map, v2 v2Var, androidx.camera.core.impl.w0 w0Var);

    kotlinx.coroutines.i0 i(List list, v2 v2Var);

    kotlinx.coroutines.i0 j(int i);

    kotlinx.coroutines.i0 l(a aVar, Map map);

    kotlinx.coroutines.i0 m(Map map, v2 v2Var, androidx.camera.core.impl.w0 w0Var);
}
