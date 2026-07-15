package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements w {
    public final /* synthetic */ int a;
    public final /* synthetic */ y b;
    public final /* synthetic */ float c;

    public /* synthetic */ s(y yVar, float f, int i) {
        this.a = i;
        this.b = yVar;
        this.c = f;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        int i = this.a;
        float f = this.c;
        y yVar = this.b;
        switch (i) {
            case 0:
                i iVar = yVar.a;
                if (iVar != null) {
                    com.airbnb.lottie.utils.f fVar = yVar.b;
                    fVar.j(fVar.j, com.airbnb.lottie.utils.h.f(iVar.l, iVar.m, f));
                } else {
                    yVar.g.add(new s(yVar, f, 0));
                }
                break;
            case 1:
                i iVar2 = yVar.a;
                if (iVar2 != null) {
                    yVar.x((int) com.airbnb.lottie.utils.h.f(iVar2.l, iVar2.m, f));
                } else {
                    yVar.g.add(new s(yVar, f, 1));
                }
                break;
            default:
                yVar.z(f);
                break;
        }
    }
}
