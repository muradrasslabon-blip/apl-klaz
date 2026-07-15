package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements com.google.android.exoplayer2.util.g {
    public final /* synthetic */ int a;
    public final /* synthetic */ s b;

    public /* synthetic */ o(s sVar, int i) {
        this.a = i;
        this.b = sVar;
    }

    @Override // com.google.android.exoplayer2.util.g
    public void invoke(Object obj) {
        int i = this.a;
        s sVar = this.b;
        s0 s0Var = (s0) obj;
        switch (i) {
            case 1:
                s0Var.e(sVar.B);
                break;
            default:
                s0Var.b(sVar.A);
                break;
        }
    }
}
