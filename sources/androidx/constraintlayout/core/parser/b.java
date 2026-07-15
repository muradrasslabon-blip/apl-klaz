package androidx.constraintlayout.core.parser;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends c {
    public ArrayList e;

    public b(char[] cArr) {
        super(cArr);
        this.e = new ArrayList();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.e.equals(((b) obj).e);
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.parser.c
    public int hashCode() {
        return Objects.hash(this.e, Integer.valueOf(super.hashCode()));
    }

    public final void i(c cVar) {
        this.e.add(cVar);
    }

    @Override // androidx.constraintlayout.core.parser.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b clone() {
        b bVar = (b) super.clone();
        ArrayList arrayList = new ArrayList(this.e.size());
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            c cVarClone = ((c) it.next()).clone();
            cVarClone.d = bVar;
            arrayList.add(cVarClone);
        }
        bVar.e = arrayList;
        return bVar;
    }

    public final c k(int i) throws CLParsingException {
        if (i < 0 || i >= this.e.size()) {
            throw new CLParsingException(s.l(i, "no element at index "), this);
        }
        return (c) this.e.get(i);
    }

    public final c l(String str) throws CLParsingException {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            d dVar = (d) ((c) it.next());
            if (dVar.c().equals(str)) {
                if (dVar.e.size() > 0) {
                    return (c) dVar.e.get(0);
                }
                return null;
            }
        }
        throw new CLParsingException(s.s("no element for key <", str, ">"), this);
    }

    public final float m(int i) throws CLParsingException {
        c cVarK = k(i);
        if (cVarK != null) {
            return cVarK.d();
        }
        throw new CLParsingException(s.l(i, "no float at index "), this);
    }

    public final float n(String str) throws CLParsingException {
        c cVarL = l(str);
        if (cVarL != null) {
            return cVarL.d();
        }
        StringBuilder sbG = b0.g("no float found for key <", str, ">, found [");
        sbG.append(cVarL.g());
        sbG.append("] : ");
        sbG.append(cVarL);
        throw new CLParsingException(sbG.toString(), this);
    }

    public final int o(int i) throws CLParsingException {
        c cVarK = k(i);
        if (cVarK != null) {
            return cVarK.f();
        }
        throw new CLParsingException(s.l(i, "no int at index "), this);
    }

    public final c p(int i) {
        if (i < 0 || i >= this.e.size()) {
            return null;
        }
        return (c) this.e.get(i);
    }

    public final c q(String str) {
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            d dVar = (d) ((c) it.next());
            if (dVar.c().equals(str)) {
                if (dVar.e.size() > 0) {
                    return (c) dVar.e.get(0);
                }
            }
        }
        return null;
    }

    public final String r(int i) throws CLParsingException {
        c cVarK = k(i);
        if (cVarK instanceof h) {
            return cVarK.c();
        }
        throw new CLParsingException(s.l(i, "no string at index "), this);
    }

    public final String s(String str) throws CLParsingException {
        c cVarL = l(str);
        if (cVarL instanceof h) {
            return cVarL.c();
        }
        StringBuilder sbW = g1.w("no string found for key <", str, ">, found [", cVarL != null ? cVarL.g() : null, "] : ");
        sbW.append(cVarL);
        throw new CLParsingException(sbW.toString(), this);
    }

    public final String t(String str) {
        c cVarQ = q(str);
        if (cVarQ instanceof h) {
            return cVarQ.c();
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.parser.c
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (c cVar : this.e) {
            if (sb.length() > 0) {
                sb.append("; ");
            }
            sb.append(cVar);
        }
        return super.toString() + " = <" + ((Object) sb) + " >";
    }

    public final boolean u(String str) {
        for (c cVar : this.e) {
            if ((cVar instanceof d) && ((d) cVar).c().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList v() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.e) {
            if (cVar instanceof d) {
                arrayList.add(((d) cVar).c());
            }
        }
        return arrayList;
    }

    public final void x(String str, c cVar) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            d dVar = (d) ((c) it.next());
            if (dVar.c().equals(str)) {
                int size = dVar.e.size();
                ArrayList arrayList = dVar.e;
                if (size > 0) {
                    arrayList.set(0, cVar);
                    return;
                } else {
                    arrayList.add(cVar);
                    return;
                }
            }
        }
        d dVar2 = new d(str.toCharArray());
        dVar2.b = 0L;
        dVar2.h(str.length() - 1);
        int size2 = dVar2.e.size();
        ArrayList arrayList2 = dVar2.e;
        if (size2 > 0) {
            arrayList2.set(0, cVar);
        } else {
            arrayList2.add(cVar);
        }
        this.e.add(dVar2);
    }
}
