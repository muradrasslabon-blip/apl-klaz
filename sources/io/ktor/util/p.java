package io.ktor.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.x;
import okhttp3.c0;
import okio.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p {
    public static final boolean a(w wVar) {
        w wVar2 = okio.internal.g.f;
        return !kotlin.text.w.r(wVar.b(), ".class", true);
    }

    public static final int b(int i) {
        int i2 = q.i;
        int i3 = i - 1;
        int i4 = i3 | (i3 >>> 1);
        int i5 = i4 | (i4 >>> 2);
        int i6 = i5 | (i5 >>> 4);
        int i7 = i6 | (i6 >>> 8);
        int i8 = i7 | (i7 >>> 16);
        if (i8 < 4) {
            return 4;
        }
        return i8 + 1;
    }

    public static ArrayList c(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((c0) obj) != c0.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(x.o(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((c0) it.next()).toString());
        }
        return arrayList2;
    }

    public static byte[] d(List list) {
        list.getClass();
        okio.e eVar = new okio.e();
        for (String str : c(list)) {
            eVar.U(str.length());
            eVar.j0(str);
        }
        return eVar.y(eVar.b);
    }
}
