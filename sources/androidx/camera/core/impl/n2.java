package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n2 {
    public final ArrayList a = new ArrayList();

    public static void b(ArrayList arrayList, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(arrayList, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public final void a(s2 s2Var) {
        this.a.add(s2Var);
    }

    public final List c(ArrayList arrayList) {
        m2 m2Var;
        m2 m2Var2;
        m2 m2Var3;
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = this.a;
        if (size != arrayList2.size()) {
            return null;
        }
        int size2 = arrayList2.size();
        ArrayList<int[]> arrayList3 = new ArrayList();
        b(arrayList3, size2, new int[size2], 0);
        s2[] s2VarArr = new s2[arrayList.size()];
        for (int[] iArr : arrayList3) {
            boolean z = true;
            for (int i = 0; i < arrayList2.size(); i++) {
                if (iArr[i] < arrayList.size()) {
                    s2 s2Var = (s2) arrayList2.get(i);
                    s2 s2Var2 = (s2) arrayList.get(iArr[i]);
                    s2Var.getClass();
                    s2Var2.getClass();
                    z &= s2Var2.b.a() <= s2Var.b.a() && s2Var2.a == s2Var.a && ((m2Var = s2Var.c) == (m2Var2 = m2.DEFAULT) || (m2Var3 = s2Var2.c) == m2Var2 || m2Var3 == m2Var);
                    if (!z) {
                        break;
                    }
                    s2VarArr[iArr[i]] = (s2) arrayList2.get(i);
                }
            }
            if (z) {
                return Arrays.asList(s2VarArr);
            }
        }
        return null;
    }
}
