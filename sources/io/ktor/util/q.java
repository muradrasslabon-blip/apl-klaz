package io.ktor.util;

import androidx.collection.x;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.e0;
import kotlin.collections.i0;
import kotlin.jvm.functions.Function2;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class q implements n {
    public static final /* synthetic */ int i = 0;
    public final boolean c;
    public final String[] d;
    public final List[] e;
    public final int f;
    public final int[] g;
    public final int[] h;

    public q(Map map, boolean z) {
        map.getClass();
        this.c = z;
        if (map.isEmpty()) {
            this.f = 0;
            this.d = new String[0];
            this.e = new List[0];
            this.g = new int[0];
            this.h = new int[0];
            return;
        }
        if (!z) {
            int size = map.size();
            this.f = size;
            this.d = new String[size];
            this.e = new List[size];
            int iB = p.b(size);
            int[] iArr = new int[iB];
            for (int i2 = 0; i2 < iB; i2++) {
                iArr[i2] = -1;
            }
            this.g = iArr;
            int i3 = this.f;
            int[] iArr2 = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr2[i4] = -1;
            }
            this.h = iArr2;
            int i5 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                this.d[i5] = str;
                List[] listArr = this.e;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i6 = 0; i6 < size2; i6++) {
                    arrayList.add((String) list.get(i6));
                }
                listArr[i5] = arrayList;
                int iC = c(str) & (iB - 1);
                int[] iArr3 = this.h;
                int[] iArr4 = this.g;
                iArr3[i5] = iArr4[iC];
                iArr4[iC] = i5;
                i5++;
            }
            return;
        }
        i iVar = new i();
        iVar.a = i.i;
        iVar.b = i.j;
        iVar.d = i.k;
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            List list3 = (List) iVar.get(str2);
            if (list3 != null) {
                iVar.put(e0.e0(list2, list3), str2);
            } else {
                iVar.put(list2, str2);
            }
        }
        int i7 = iVar.c;
        this.f = i7;
        this.d = new String[i7];
        this.e = new List[i7];
        int iB2 = p.b(i7);
        int[] iArr5 = new int[iB2];
        for (int i8 = 0; i8 < iB2; i8++) {
            iArr5[i8] = -1;
        }
        this.g = iArr5;
        int i9 = this.f;
        int[] iArr6 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr6[i10] = -1;
        }
        this.h = iArr6;
        int i11 = 0;
        for (Map.Entry entry3 : (h) iVar.entrySet()) {
            String str3 = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            this.d[i11] = str3;
            List[] listArr2 = this.e;
            int size3 = list4.size();
            ArrayList arrayList2 = new ArrayList(size3);
            for (int i12 = 0; i12 < size3; i12++) {
                arrayList2.add((String) list4.get(i12));
            }
            listArr2[i11] = arrayList2;
            int iC2 = c(str3) & (iB2 - 1);
            int[] iArr7 = this.h;
            int[] iArr8 = this.g;
            iArr7[i11] = iArr8[iC2];
            iArr8[iC2] = i11;
            i11++;
        }
    }

    @Override // io.ktor.util.n
    public final Set a() {
        int i2 = this.f;
        if (i2 == 0) {
            return i0.a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i3 = 0; i3 < i2; i3++) {
            linkedHashSet.add(new x(this.d[i3], this.e[i3]));
        }
        return linkedHashSet;
    }

    @Override // io.ktor.util.n
    public final boolean b() {
        return this.c;
    }

    public final int c(String str) {
        if (!this.c) {
            return str.hashCode();
        }
        int length = str.length();
        int lowerCase = 0;
        for (int i2 = 0; i2 < length; i2++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i2));
        }
        return lowerCase;
    }

    public final List d(String str) {
        if (this.f == 0) {
            return null;
        }
        int iC = c(str);
        int i2 = this.g[iC & (r1.length - 1)];
        while (i2 >= 0) {
            if (w.s(this.d[i2], str, this.c)) {
                return this.e[i2];
            }
            i2 = this.h[i2];
        }
        return null;
    }

    @Override // io.ktor.util.n
    public final List e(String str) {
        str.getClass();
        return d(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.c != nVar.b()) {
            return false;
        }
        return a().equals(nVar.a());
    }

    @Override // io.ktor.util.n
    public final void f(Function2 function2) {
        for (int i2 = 0; i2 < this.f; i2++) {
            function2.invoke(this.d[i2], this.e[i2]);
        }
    }

    @Override // io.ktor.util.n
    public final String g(String str) {
        List listD = d(str);
        if (listD != null) {
            return (String) e0.M(listD);
        }
        return null;
    }

    @Override // io.ktor.util.n
    public final boolean h() {
        return d("Content-Encoding") != null;
    }

    public final int hashCode() {
        Set setA = a();
        return setA.hashCode() + (Boolean.hashCode(this.c) * 961);
    }

    @Override // io.ktor.util.n
    public final boolean isEmpty() {
        return this.f == 0;
    }

    @Override // io.ktor.util.n
    public final Set names() {
        int i2 = this.f;
        if (i2 == 0) {
            return i0.a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i3 = 0; i3 < i2; i3++) {
            linkedHashSet.add(this.d[i3]);
        }
        return linkedHashSet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.c);
        sb.append(") ");
        sb.append(a());
        return sb.toString();
    }
}
