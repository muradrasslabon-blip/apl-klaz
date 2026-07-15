package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements h {
    public final /* synthetic */ int a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.caverock.androidsvg.h
    public final boolean a(o1 o1Var) {
        switch (this.a) {
            case 0:
                if ((o1Var instanceof m1) && ((m1) o1Var).e().size() != 0) {
                    break;
                }
                break;
            case 1:
                if (o1Var.b != null) {
                    break;
                }
                break;
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "empty";
            case 1:
                return "root";
            default:
                return "target";
        }
    }
}
