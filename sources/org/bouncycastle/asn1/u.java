package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class u extends r implements Iterable {
    public static final a b = new a(u.class, 5);
    public e[] a;

    public u(e eVar) {
        if (eVar != null) {
            this.a = new e[]{eVar};
        } else {
            com.braze.models.r.c("'element' cannot be null");
            throw null;
        }
    }

    public static u s(Object obj) {
        if (obj == null || (obj instanceof u)) {
            return (u) obj;
        }
        if (obj instanceof e) {
            r rVarF = ((e) obj).f();
            if (rVarF instanceof u) {
                return (u) rVarF;
            }
        } else if (obj instanceof byte[]) {
            try {
                a aVar = b;
                r rVarN = r.n((byte[]) obj);
                aVar.d0(rVarN);
                return (u) rVarN;
            } catch (IOException e) {
                androidx.transition.l0.i(e.getMessage(), "failed to construct sequence from byte[]: ");
                return null;
            }
        }
        com.google.gson.internal.b.n("unknown object in getInstance: ".concat(obj.getClass().getName()));
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.k
    public int hashCode() {
        int length = this.a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ this.a[length].f().hashCode();
        }
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean i(r rVar) {
        if (rVar instanceof u) {
            u uVar = (u) rVar;
            int size = size();
            if (uVar.size() == size) {
                for (int i = 0; i < size; i++) {
                    r rVarF = this.a[i].f();
                    r rVarF2 = uVar.a[i].f();
                    if (rVarF == rVarF2 || rVarF.i(rVarF2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public Iterator iterator() {
        return new org.bouncycastle.util.a(this.a);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean k() {
        return true;
    }

    @Override // org.bouncycastle.asn1.r
    public r o() {
        v0 v0Var = new v0(this.a);
        v0Var.c = -1;
        return v0Var;
    }

    @Override // org.bouncycastle.asn1.r
    public r p() {
        f1 f1Var = new f1(this.a);
        f1Var.c = -1;
        return f1Var;
    }

    public final b[] q() {
        int size = size();
        b[] bVarArr = new b[size];
        for (int i = 0; i < size; i++) {
            bVarArr[i] = b.s(this.a[i]);
        }
        return bVarArr;
    }

    public final o[] r() {
        int size = size();
        o[] oVarArr = new o[size];
        for (int i = 0; i < size; i++) {
            oVarArr[i] = o.q(this.a[i]);
        }
        return oVarArr;
    }

    public int size() {
        return this.a.length;
    }

    public e t(int i) {
        return this.a[i];
    }

    public final String toString() {
        int size = size();
        if (size == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i = 0;
        while (true) {
            stringBuffer.append(this.a[i]);
            i++;
            if (i >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public Enumeration u() {
        return new t(this);
    }

    public abstract b v();

    public abstract o w();

    public abstract v x();

    public u() {
        this.a = f.d;
    }

    public u(f fVar) {
        if (fVar != null) {
            this.a = fVar.c();
        } else {
            com.braze.models.r.c("'elementVector' cannot be null");
            throw null;
        }
    }

    public u(e[] eVarArr) {
        this.a = eVarArr;
    }
}
