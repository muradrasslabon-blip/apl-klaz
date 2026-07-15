package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.google.android.exoplayer2.drm.d b;
    public final /* synthetic */ t c;
    public final /* synthetic */ h d;
    public final /* synthetic */ m e;

    public /* synthetic */ r(com.google.android.exoplayer2.drm.d dVar, t tVar, h hVar, m mVar, int i) {
        this.a = i;
        this.b = dVar;
        this.c = tVar;
        this.d = hVar;
        this.e = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        m mVar = this.e;
        h hVar = this.d;
        t tVar = this.c;
        com.google.android.exoplayer2.drm.d dVar = this.b;
        switch (i) {
            case 0:
                tVar.v(dVar.a, dVar.b, hVar, mVar);
                break;
            case 1:
                tVar.D(dVar.a, dVar.b, hVar, mVar);
                break;
            default:
                tVar.u(dVar.a, dVar.b, hVar, mVar);
                break;
        }
    }
}
