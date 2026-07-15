package okio;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements Comparable {
    public static final String b;
    public final h a;

    static {
        String str = File.separator;
        str.getClass();
        b = str;
    }

    public w(h hVar) {
        hVar.getClass();
        this.a = hVar;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = okio.internal.c.a(this);
        h hVar = this.a;
        if (iA == -1) {
            iA = 0;
        } else if (iA < hVar.d() && hVar.i(iA) == 92) {
            iA++;
        }
        int iD = hVar.d();
        int i = iA;
        while (iA < iD) {
            if (hVar.i(iA) == 47 || hVar.i(iA) == 92) {
                arrayList.add(hVar.o(i, iA));
                i = iA + 1;
            }
            iA++;
        }
        if (i < hVar.d()) {
            arrayList.add(hVar.o(i, hVar.d()));
        }
        return arrayList;
    }

    public final String b() {
        h hVar = okio.internal.c.a;
        h hVarP = this.a;
        int iK = h.k(hVarP, hVar);
        if (iK == -1) {
            iK = h.k(hVarP, okio.internal.c.b);
        }
        if (iK != -1) {
            hVarP = h.p(hVarP, iK + 1, 0, 2);
        } else if (f() != null && hVarP.d() == 2) {
            hVarP = h.d;
        }
        return hVarP.r();
    }

    public final w c() {
        h hVar = okio.internal.c.d;
        h hVar2 = this.a;
        if (kotlin.jvm.internal.n.d(hVar2, hVar)) {
            return null;
        }
        h hVar3 = okio.internal.c.a;
        if (kotlin.jvm.internal.n.d(hVar2, hVar3)) {
            return null;
        }
        h hVar4 = okio.internal.c.b;
        if (kotlin.jvm.internal.n.d(hVar2, hVar4)) {
            return null;
        }
        h hVar5 = okio.internal.c.e;
        hVar2.getClass();
        hVar5.getClass();
        int iD = hVar2.d();
        byte[] bArr = hVar5.a;
        if (hVar2.l(iD - bArr.length, hVar5, bArr.length) && (hVar2.d() == 2 || hVar2.l(hVar2.d() - 3, hVar3, 1) || hVar2.l(hVar2.d() - 3, hVar4, 1))) {
            return null;
        }
        int iK = h.k(hVar2, hVar3);
        if (iK == -1) {
            iK = h.k(hVar2, hVar4);
        }
        if (iK == 2 && f() != null) {
            if (hVar2.d() == 3) {
                return null;
            }
            return new w(h.p(hVar2, 0, 3, 1));
        }
        if (iK == 1) {
            hVar4.getClass();
            if (hVar2.l(0, hVar4, hVar4.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            return iK == -1 ? new w(hVar) : iK == 0 ? new w(h.p(hVar2, 0, 1, 1)) : new w(h.p(hVar2, 0, iK, 1));
        }
        if (hVar2.d() == 2) {
            return null;
        }
        return new w(h.p(hVar2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        w wVar = (w) obj;
        wVar.getClass();
        return this.a.compareTo(wVar.a);
    }

    public final w d(w wVar) {
        wVar.getClass();
        h hVar = wVar.a;
        int iA = okio.internal.c.a(this);
        h hVar2 = this.a;
        w wVar2 = iA == -1 ? null : new w(hVar2.o(0, iA));
        int iA2 = okio.internal.c.a(wVar);
        if (!kotlin.jvm.internal.n.d(wVar2, iA2 == -1 ? null : new w(hVar.o(0, iA2)))) {
            okhttp3.internal.f.k("Paths of different roots cannot be relative to each other: ", this, " and ", wVar);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = wVar.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && kotlin.jvm.internal.n.d(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && hVar2.d() == hVar.d()) {
            return io.ktor.util.f.b(".");
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(okio.internal.c.e) != -1) {
            okhttp3.internal.f.k("Impossible relative path to resolve: ", this, " and ", wVar);
            return null;
        }
        if (kotlin.jvm.internal.n.d(hVar, okio.internal.c.d)) {
            return this;
        }
        e eVar = new e();
        h hVarC = okio.internal.c.c(wVar);
        if (hVarC == null && (hVarC = okio.internal.c.c(this)) == null) {
            hVarC = okio.internal.c.f(b);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            eVar.S(okio.internal.c.e);
            eVar.S(hVarC);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            eVar.S((h) arrayListA.get(i));
            eVar.S(hVarC);
            i++;
        }
        return okio.internal.c.d(eVar, false);
    }

    public final w e(String str) {
        str.getClass();
        e eVar = new e();
        eVar.j0(str);
        return okio.internal.c.b(this, okio.internal.c.d(eVar, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w) && kotlin.jvm.internal.n.d(((w) obj).a, this.a);
    }

    public final Character f() {
        h hVar = okio.internal.c.a;
        h hVar2 = this.a;
        if (h.g(hVar2, hVar) != -1 || hVar2.d() < 2 || hVar2.i(1) != 58) {
            return null;
        }
        char cI = (char) hVar2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final File toFile() {
        return new File(this.a.r());
    }

    public final String toString() {
        return this.a.r();
    }
}
