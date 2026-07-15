package com.confiant.android.sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n4 {
    public static final n4 a = new n4();
    public static final Character[] b = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static final Handler c = new Handler(Looper.getMainLooper());

    public static String a(int i) {
        kotlin.ranges.h hVarG = io.ktor.util.pipeline.j.g(0, i);
        ArrayList arrayList = new ArrayList(kotlin.collections.x.o(hVarG, 10));
        Iterator it = hVarG.iterator();
        while (true) {
            kotlin.ranges.g gVar = (kotlin.ranges.g) it;
            if (!gVar.b) {
                return kotlin.collections.e0.S(arrayList, "", null, null, null, 62);
            }
            gVar.next();
            kotlin.random.c cVar = kotlin.random.d.a;
            arrayList.add(Character.valueOf(kotlin.text.z.v0("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz")));
        }
    }

    public static String b(int i, String str) {
        ArrayList arrayList = new ArrayList(str.length());
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            arrayList.add(new kotlin.t(cCharAt < 256 ? (byte) cCharAt : (byte) 0));
        }
        kotlin.t[] tVarArr = (kotlin.t[]) arrayList.toArray(new kotlin.t[0]);
        int length = tVarArr.length;
        int i4 = (int) ((((long) i) & 4294967295L) % 52);
        kotlin.v[] vVarArr = new kotlin.v[16];
        for (int i5 = 0; i5 < 16; i5++) {
            vVarArr[i5] = new kotlin.v(i4);
        }
        vVarArr[14] = new kotlin.v(26);
        vVarArr[15] = new kotlin.v(26);
        int iMax = Math.max(length, 16);
        for (int i6 = 0; i6 < iMax; i6++) {
            int i7 = i6 % 16;
            vVarArr[i7] = new kotlin.v(((tVarArr[i6 % length].a & 255) ^ vVarArr[i7].a) ^ 16777619);
        }
        ArrayList arrayList2 = new ArrayList(16);
        for (int i8 = 0; i8 < 16; i8++) {
            Character ch = b[(int) ((((long) vVarArr[i8].a) & 4294967295L) % 52)];
            ch.getClass();
            arrayList2.add(ch);
        }
        char[] cArr = new char[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            cArr[i2] = ((Character) it.next()).charValue();
            i2++;
        }
        return new String(cArr);
    }

    public static String c(int i) {
        kotlin.ranges.h hVarG = io.ktor.util.pipeline.j.g(0, i);
        ArrayList arrayList = new ArrayList(kotlin.collections.x.o(hVarG, 10));
        Iterator it = hVarG.iterator();
        while (true) {
            kotlin.ranges.g gVar = (kotlin.ranges.g) it;
            if (!gVar.b) {
                return kotlin.collections.e0.S(arrayList, "", null, null, null, 62);
            }
            gVar.next();
            kotlin.random.c cVar = kotlin.random.d.a;
            arrayList.add(Character.valueOf(kotlin.text.z.v0("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789")));
        }
    }
}
