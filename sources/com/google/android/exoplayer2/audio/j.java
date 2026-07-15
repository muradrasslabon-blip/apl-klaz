package com.google.android.exoplayer2.audio;

import androidx.transition.l0;
import com.google.android.exoplayer2.e1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(com.pierfrancescosoffritti.androidyoutubeplayer.core.player.i iVar, long j, boolean z) {
        this.a = 2;
        this.c = iVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                e1 e1Var = (e1) ((com.airbnb.lottie.model.animatable.d) obj).c;
                int i2 = com.google.android.exoplayer2.util.v.a;
                com.google.android.exoplayer2.analytics.b bVar = e1Var.a.m;
                bVar.K(bVar.J(), 1011, new com.braze.models.r(18));
                break;
            case 1:
                com.google.android.material.datepicker.g gVar = (com.google.android.material.datepicker.g) obj;
                gVar.a.setError(String.format(gVar.e, androidx.camera.core.impl.utils.executor.g.E(j).replace(' ', (char) 160)));
                gVar.a();
                break;
            default:
                if (((com.pierfrancescosoffritti.androidyoutubeplayer.core.player.i) obj).b.remove(Long.valueOf(j)) != null) {
                    l0.o();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }
}
