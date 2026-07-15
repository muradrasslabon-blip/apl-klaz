package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.compose.u;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.constraintlayout.core.state.g {
    public final /* synthetic */ int n0;
    public float o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(u uVar, androidx.constraintlayout.core.state.l lVar, int i) {
        super(uVar, lVar);
        this.n0 = i;
    }

    @Override // androidx.constraintlayout.core.state.g, androidx.constraintlayout.core.state.b, androidx.constraintlayout.core.state.h
    public final void apply() {
        int i = this.n0;
        u uVar = this.k0;
        ArrayList arrayList = this.m0;
        switch (i) {
            case 0:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    androidx.constraintlayout.core.state.b bVarB = uVar.b(it.next());
                    bVarB.g();
                    Object obj = this.N;
                    if (obj != null) {
                        bVarB.o(obj);
                    } else {
                        Object obj2 = this.O;
                        if (obj2 != null) {
                            bVarB.d0 = androidx.constraintlayout.core.state.j.START_TO_END;
                            bVarB.O = obj2;
                        } else {
                            bVarB.o(0);
                        }
                    }
                    Object obj3 = this.P;
                    if (obj3 != null) {
                        bVarB.d0 = androidx.constraintlayout.core.state.j.END_TO_START;
                        bVarB.P = obj3;
                    } else {
                        Object obj4 = this.Q;
                        if (obj4 != null) {
                            bVarB.i(obj4);
                        } else {
                            bVarB.i(0);
                        }
                    }
                    float f = this.o0;
                    if (f != 0.5f) {
                        bVarB.h = f;
                    }
                }
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    androidx.constraintlayout.core.state.b bVarB2 = uVar.b(it2.next());
                    bVarB2.h();
                    Object obj5 = this.R;
                    if (obj5 != null) {
                        bVarB2.p(obj5);
                    } else {
                        Object obj6 = this.S;
                        if (obj6 != null) {
                            bVarB2.d0 = androidx.constraintlayout.core.state.j.TOP_TO_BOTTOM;
                            bVarB2.S = obj6;
                        } else {
                            bVarB2.p(0);
                        }
                    }
                    Object obj7 = this.U;
                    if (obj7 != null) {
                        bVarB2.d0 = androidx.constraintlayout.core.state.j.BOTTOM_TO_TOP;
                        bVarB2.U = obj7;
                    } else {
                        Object obj8 = this.V;
                        if (obj8 != null) {
                            bVarB2.e(obj8);
                        } else {
                            bVarB2.e(0);
                        }
                    }
                    float f2 = this.o0;
                    if (f2 != 0.5f) {
                        bVarB2.i = f2;
                    }
                }
                break;
        }
    }
}
