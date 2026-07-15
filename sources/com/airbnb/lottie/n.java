package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements w {
    public final /* synthetic */ int a;
    public final /* synthetic */ y b;
    public final /* synthetic */ String c;

    public /* synthetic */ n(y yVar, String str, int i) {
        this.a = i;
        this.b = yVar;
        this.c = str;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        int i = this.a;
        String str = this.c;
        y yVar = this.b;
        switch (i) {
            case 0:
                yVar.u(str);
                break;
            case 1:
                yVar.s(str);
                break;
            default:
                yVar.y(str);
                break;
        }
    }
}
