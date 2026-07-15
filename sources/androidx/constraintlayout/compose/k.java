package androidx.constraintlayout.compose;

import androidx.camera.camera2.adapter.b0;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.core.parser.CLParsingException;
import java.util.ArrayList;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final androidx.constraintlayout.core.parser.g a;
    public int b;
    public final int c;
    public int d;
    public b e;
    public int f;
    public final ArrayList g;

    public k() {
        new ArrayList();
        this.a = new androidx.constraintlayout.core.parser.g(new char[0]);
        this.c = 1000;
        this.d = 1000;
        this.f = 0;
        this.g = new ArrayList();
    }

    public static Modifier b(Modifier modifier, e eVar, Function1 function1) {
        return modifier.j0(new j(eVar, function1));
    }

    public final androidx.constraintlayout.core.parser.g a(q qVar) throws CLParsingException {
        String string = qVar.a().toString();
        androidx.constraintlayout.core.parser.g gVar = this.a;
        androidx.constraintlayout.core.parser.c cVarQ = gVar.q(string);
        if ((cVarQ instanceof androidx.constraintlayout.core.parser.g ? (androidx.constraintlayout.core.parser.g) cVarQ : null) == null) {
            gVar.x(string, new androidx.constraintlayout.core.parser.g(new char[0]));
        }
        androidx.constraintlayout.core.parser.c cVarL = gVar.l(string);
        if (cVarL instanceof androidx.constraintlayout.core.parser.g) {
            return (androidx.constraintlayout.core.parser.g) cVarL;
        }
        StringBuilder sbG = b0.g("no object found for key <", string, ">, found [");
        sbG.append(cVarL.g());
        sbG.append("] : ");
        sbG.append(cVarL);
        throw new CLParsingException(sbG.toString(), gVar);
    }

    public final e c() {
        int i = this.f;
        this.f = i + 1;
        ArrayList arrayList = this.g;
        e eVar = (e) e0.N(i, arrayList);
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(Integer.valueOf(this.f));
        arrayList.add(eVar2);
        return eVar2;
    }

    public final b d() {
        b bVar = this.e;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.e = bVar2;
        return bVar2;
    }

    public final void e() {
        this.a.e.clear();
        this.d = this.c;
        this.b = 0;
        this.f = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        return kotlin.jvm.internal.n.d(this.a, ((k) obj).a);
    }

    public final void f(int i) {
        this.b = b0.j(this.b, 1009, i, 1000000007);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
