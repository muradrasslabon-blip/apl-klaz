package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements w {
    public final /* synthetic */ int a;
    public final /* synthetic */ y b;
    public final /* synthetic */ int c;

    public /* synthetic */ o(y yVar, int i, int i2) {
        this.a = i2;
        this.b = yVar;
        this.c = i;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        int i = this.a;
        int i2 = this.c;
        y yVar = this.b;
        switch (i) {
            case 0:
                yVar.q(i2);
                break;
            case 1:
                yVar.r(i2);
                break;
            default:
                yVar.x(i2);
                break;
        }
    }
}
