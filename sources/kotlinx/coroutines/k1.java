package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class k1 extends u1 {
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(j1 j1Var) {
        super(true);
        boolean z = true;
        W(j1Var);
        o oVarS = S();
        p pVar = oVarS instanceof p ? (p) oVarS : null;
        if (pVar == null) {
            z = false;
            break;
        }
        u1 u1VarQ = pVar.q();
        while (!u1VarQ.N()) {
            o oVarS2 = u1VarQ.S();
            p pVar2 = oVarS2 instanceof p ? (p) oVarS2 : null;
            if (pVar2 == null) {
                z = false;
                break;
            }
            u1VarQ = pVar2.q();
        }
        this.e = z;
    }

    @Override // kotlinx.coroutines.u1
    public final boolean N() {
        return this.e;
    }

    @Override // kotlinx.coroutines.u1
    public final boolean O() {
        return true;
    }

    public final void s0() {
        a0(kotlin.c0.a);
    }
}
