package io.ktor.http;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final e e = new e("*", "*", kotlin.collections.g0.a);
    public final String a;
    public final List b;
    public final String c;
    public final String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(String str, String str2, List list) {
        this(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.c = str;
        this.d = str2;
    }

    public final boolean a(e eVar) {
        boolean zS;
        eVar.getClass();
        String str = eVar.d;
        String str2 = eVar.c;
        if (!kotlin.jvm.internal.n.d(str2, "*") && !kotlin.text.w.s(str2, this.c, true)) {
            return false;
        }
        if (!kotlin.jvm.internal.n.d(str, "*") && !kotlin.text.w.s(str, this.d, true)) {
            return false;
        }
        for (k kVar : eVar.b) {
            String str3 = kVar.a;
            String str4 = kVar.b;
            if (kotlin.jvm.internal.n.d(str3, "*")) {
                if (!kotlin.jvm.internal.n.d(str4, "*")) {
                    List list = this.b;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (kotlin.text.w.s(((k) it.next()).b, str4, true)) {
                            }
                        }
                    }
                    zS = false;
                }
                zS = true;
                break;
            }
            String strB = b(str3);
            if (!kotlin.jvm.internal.n.d(str4, "*")) {
                zS = kotlin.text.w.s(strB, str4, true);
            } else {
                if (strB != null) {
                    zS = true;
                    break;
                    break;
                }
                zS = false;
            }
            if (!zS) {
                return false;
            }
        }
        return true;
    }

    public final String b(String str) {
        str.getClass();
        List list = this.b;
        int iG = kotlin.collections.w.g(list);
        if (iG < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            k kVar = (k) list.get(i);
            if (kotlin.text.w.s(kVar.a, str, true)) {
                return kVar.b;
            }
            if (i == iG) {
                return null;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (kotlin.text.w.s(r1.b, r7, true) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.ktor.http.e c(java.lang.String r7) {
        /*
            r6 = this;
            java.util.List r0 = r6.b
            int r1 = r0.size()
            java.lang.String r2 = "charset"
            if (r1 == 0) goto L4d
            r3 = 1
            if (r1 == r3) goto L35
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L14
            goto L4d
        L14:
            java.util.Iterator r1 = r0.iterator()
        L18:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r1.next()
            io.ktor.http.k r4 = (io.ktor.http.k) r4
            java.lang.String r5 = r4.a
            boolean r5 = kotlin.text.w.s(r5, r2, r3)
            if (r5 == 0) goto L18
            java.lang.String r4 = r4.b
            boolean r4 = kotlin.text.w.s(r4, r7, r3)
            if (r4 == 0) goto L18
            goto L4c
        L35:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            io.ktor.http.k r1 = (io.ktor.http.k) r1
            java.lang.String r4 = r1.a
            boolean r4 = kotlin.text.w.s(r4, r2, r3)
            if (r4 == 0) goto L4d
            java.lang.String r1 = r1.b
            boolean r1 = kotlin.text.w.s(r1, r7, r3)
            if (r1 == 0) goto L4d
        L4c:
            return r6
        L4d:
            io.ktor.http.e r1 = new io.ktor.http.e
            io.ktor.http.k r3 = new io.ktor.http.k
            r3.<init>(r2, r7)
            java.util.ArrayList r7 = kotlin.collections.e0.f0(r0, r3)
            java.lang.String r0 = r6.c
            java.lang.String r2 = r6.d
            java.lang.String r6 = r6.a
            r1.<init>(r0, r2, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.e.c(java.lang.String):io.ktor.http.e");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.text.w.s(this.c, eVar.c, true) && kotlin.text.w.s(this.d, eVar.d, true) && kotlin.jvm.internal.n.d(this.b, eVar.b);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.c.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.d.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (this.b.hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011f A[LOOP:1: B:12:0x0044->B:64:0x011f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012a A[EDGE_INSN: B:71:0x012a->B:67:0x012a BREAK  A[LOOP:1: B:12:0x0044->B:64:0x011f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.e.toString():java.lang.String");
    }

    public e(String str, List list) {
        list.getClass();
        this.a = str;
        this.b = list;
    }

    public e(String str, String str2, String str3, ArrayList arrayList) {
        this(str3, arrayList);
        this.c = str;
        this.d = str2;
    }
}
