package androidx.compose.ui.text;

import com.confiant.android.sdk.h5;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements CharSequence {
    public static final /* synthetic */ int e = 0;
    public final List a;
    public final String b;
    public final ArrayList c;
    public final ArrayList d;

    static {
        h5 h5Var = p0.a;
    }

    public h(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.a = list;
        this.b = str;
        int i = 0;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i2 = 0; i2 < size; i2++) {
                f fVar = (f) list.get(i2);
                Object obj = fVar.a;
                if (obj instanceof r0) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(fVar);
                } else if (obj instanceof d0) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(fVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.c = arrayList;
        this.d = arrayList2;
        List listK0 = arrayList2 != null ? kotlin.collections.e0.k0(new g(i), arrayList2) : null;
        if (listK0 == null || listK0.isEmpty()) {
            return;
        }
        int i3 = ((f) kotlin.collections.e0.K(listK0)).c;
        androidx.collection.b0 b0Var = androidx.collection.n.a;
        androidx.collection.b0 b0Var2 = new androidx.collection.b0(1);
        b0Var2.a(i3);
        int size2 = listK0.size();
        for (int i4 = 1; i4 < size2; i4++) {
            f fVar2 = (f) listK0.get(i4);
            while (true) {
                if (b0Var2.b != 0) {
                    int iD = b0Var2.d();
                    int i5 = fVar2.b;
                    int i6 = fVar2.c;
                    if (i5 >= iD) {
                        b0Var2.e(b0Var2.b - 1);
                    } else if (i6 > iD) {
                        androidx.compose.ui.text.internal.a.a("Paragraph overlap not allowed, end " + i6 + " should be less than or equal to " + iD);
                    }
                }
            }
            b0Var2.a(fVar2.c);
        }
    }

    public final List a(int i) {
        List list = this.a;
        if (list == null) {
            return kotlin.collections.g0.a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            f fVar = (f) obj;
            if ((fVar.a instanceof w) && i.b(0, i, fVar.b, fVar.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List b(int i, int i2, String str) {
        List list = this.a;
        if (list == null) {
            return kotlin.collections.g0.a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            f fVar = (f) list.get(i3);
            Object obj = fVar.a;
            int i4 = fVar.c;
            int i5 = fVar.b;
            String str2 = fVar.d;
            if ((obj instanceof t0) && str.equals(str2) && i.b(i, i2, i5, i4)) {
                Object obj2 = fVar.a;
                obj2.getClass();
                arrayList.add(new f(i5, i4, ((t0) obj2).a, str2));
            }
        }
        return arrayList;
    }

    public final h c(Function1 function1) {
        e eVar = new e(this);
        ArrayList arrayList = eVar.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f fVar = (f) function1.invoke(((d) arrayList.get(i)).a(Integer.MIN_VALUE));
            arrayList.set(i, new d(fVar.b, fVar.c, fVar.a, fVar.d));
        }
        return eVar.l();
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.text.h subSequence(int r10, int r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 > r11) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            r2 = 41
            java.lang.String r3 = "start ("
            if (r1 != 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r10)
            java.lang.String r4 = ") should be less or equal to end ("
            r1.append(r4)
            r1.append(r11)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            androidx.compose.ui.text.internal.a.a(r1)
        L26:
            java.lang.String r1 = r9.b
            if (r10 != 0) goto L31
            int r4 = r1.length()
            if (r11 != r4) goto L31
            return r9
        L31:
            java.lang.String r1 = r1.substring(r10, r11)
            androidx.compose.ui.text.h r4 = androidx.compose.ui.text.i.a
            if (r10 > r11) goto L3a
            goto L54
        L3a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r10)
            java.lang.String r3 = ") should be less than or equal to end ("
            r4.append(r3)
            r4.append(r11)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            androidx.compose.ui.text.internal.a.a(r2)
        L54:
            java.util.List r9 = r9.a
            if (r9 != 0) goto L59
            goto L99
        L59:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r9.size()
            r2.<init>(r3)
            int r3 = r9.size()
        L66:
            if (r0 >= r3) goto L93
            java.lang.Object r4 = r9.get(r0)
            androidx.compose.ui.text.f r4 = (androidx.compose.ui.text.f) r4
            int r5 = r4.b
            int r6 = r4.c
            boolean r5 = androidx.compose.ui.text.i.b(r10, r11, r5, r6)
            if (r5 == 0) goto L90
            androidx.compose.ui.text.f r5 = new androidx.compose.ui.text.f
            java.lang.Object r7 = r4.a
            int r8 = r4.b
            int r8 = java.lang.Math.max(r10, r8)
            int r8 = r8 - r10
            int r6 = java.lang.Math.min(r11, r6)
            int r6 = r6 - r10
            java.lang.String r4 = r4.d
            r5.<init>(r8, r6, r7, r4)
            r2.add(r5)
        L90:
            int r0 = r0 + 1
            goto L66
        L93:
            boolean r9 = r2.isEmpty()
            if (r9 == 0) goto L9a
        L99:
            r2 = 0
        L9a:
            androidx.compose.ui.text.h r9 = new androidx.compose.ui.text.h
            r9.<init>(r2, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.h.subSequence(int, int):androidx.compose.ui.text.h");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.n.d(this.b, hVar.b) && kotlin.jvm.internal.n.d(this.a, hVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        List list = this.a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(String str, ArrayList arrayList) {
        this(arrayList.isEmpty() ? null : arrayList, str);
        h hVar = i.a;
    }

    public /* synthetic */ h(String str) {
        this(str, kotlin.collections.g0.a);
    }

    public h(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
