package androidx.camera.core.impl;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j2 {
    public static final List j = Arrays.asList(1, 5, 3);
    public final ArrayList a;
    public final l b;
    public final List c;
    public final List d;
    public final List e;
    public final g2 f;
    public final u0 g;
    public final int h;
    public final InputConfiguration i;

    public j2(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, u0 u0Var, g2 g2Var, InputConfiguration inputConfiguration, int i, l lVar) {
        this.a = arrayList;
        this.c = Collections.unmodifiableList(arrayList2);
        this.d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f = g2Var;
        this.g = u0Var;
        this.i = inputConfiguration;
        this.h = i;
        this.b = lVar;
    }

    public static j2 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        s1 s1VarK = s1.k();
        ArrayList arrayList5 = new ArrayList();
        t1 t1VarA = t1.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        w1 w1VarI = w1.i(s1VarK);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        u2 u2Var = u2.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = t1VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new j2(arrayList, arrayList2, arrayList3, arrayList4, new u0(arrayList6, w1VarI, -1, arrayList7, new u2(arrayMap)), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        for (l lVar : this.a) {
            arrayList.add(lVar.a);
            Iterator it = lVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add((b1) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
