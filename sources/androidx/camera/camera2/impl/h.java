package androidx.camera.camera2.impl;

import android.os.Process;
import android.view.View;
import android.widget.ImageView;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.google.android.material.sidesheet.SideSheetBehavior;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.mraid.methods.MraidResize;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h(int i, Runnable runnable) {
        this.a = 1;
        this.b = i;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ((androidx.camera.core.impl.p) obj).a(i2);
                break;
            case 1:
                Process.setThreadPriority(i2);
                ((Runnable) obj).run();
                break;
            case 2:
                androidx.camera.core.i1 i1Var = (androidx.camera.core.i1) obj;
                if (i1Var.c.get()) {
                    ((androidx.camera.core.x1) i1Var.a.b).x(i2);
                }
                break;
            case 3:
                androidx.camera.core.imagecapture.m mVar = (androidx.camera.core.imagecapture.m) ((com.caverock.androidsvg.s2) ((androidx.camera.core.y0) obj).b).a;
                if (mVar != null) {
                    mVar.a(i2);
                }
                break;
            case 4:
                androidx.camera.video.internal.encoder.p pVar = (androidx.camera.video.internal.encoder.p) obj;
                boolean z = pVar.j;
                androidx.camera.video.internal.encoder.r rVar = pVar.l;
                if (z) {
                    androidx.camera.core.c.W(rVar.a, "Receives input frame after codec is reset.");
                    break;
                } else {
                    switch (rVar.v.ordinal()) {
                        case 0:
                        case 7:
                        case 8:
                            break;
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            rVar.k.offer(Integer.valueOf(i2));
                            rVar.b();
                            break;
                        default:
                            androidx.camera.core.internal.c.k(rVar.v, "Unknown state: ");
                            break;
                    }
                }
                break;
            case 5:
                androidx.camera.view.u uVar = (androidx.camera.view.u) obj;
                if (uVar.c.get()) {
                    androidx.camera.view.e eVar = uVar.a.a;
                    eVar.q = i2;
                    androidx.camera.core.k0 k0Var = eVar.e;
                    if (k0Var.E(i2)) {
                        k0Var.M();
                    }
                    eVar.d.N(i2);
                    androidx.camera.video.e0 e0Var = eVar.f;
                    if (e0Var.E(i2)) {
                        e0Var.U();
                    }
                }
                break;
            case 6:
                ((androidx.core.content.res.a) obj).k(i2);
                break;
            case 7:
                ((ContentCardAdapter) obj).notifyItemChanged(i2);
                break;
            case 8:
                com.google.android.exoplayer2.c cVar = ((com.google.android.exoplayer2.b) obj).b;
                if (i2 == -3 || i2 == -2) {
                    if (i2 == -2) {
                        com.google.android.exoplayer2.e1 e1Var = cVar.c;
                        if (e1Var != null) {
                            com.google.android.exoplayer2.g1 g1Var = e1Var.a;
                            boolean zV = g1Var.v();
                            g1Var.T0(0, zV ? 2 : 1, zV);
                        }
                        cVar.b(2);
                    } else {
                        cVar.b(3);
                    }
                } else if (i2 == -1) {
                    com.google.android.exoplayer2.e1 e1Var2 = cVar.c;
                    if (e1Var2 != null) {
                        com.google.android.exoplayer2.g1 g1Var2 = e1Var2.a;
                        boolean zV2 = g1Var2.v();
                        g1Var2.T0(-1, zV2 ? 2 : 1, zV2);
                    }
                    cVar.a();
                } else if (i2 == 1) {
                    cVar.b(1);
                    com.google.android.exoplayer2.e1 e1Var3 = cVar.c;
                    if (e1Var3 != null) {
                        com.google.android.exoplayer2.g1 g1Var3 = e1Var3.a;
                        g1Var3.T0(1, 1, g1Var3.v());
                    }
                } else {
                    com.adyen.checkout.components.core.internal.data.model.i.r(38, i2, "Unknown focus change type: ", "AudioFocusManager");
                }
                break;
            case 9:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.p.get();
                if (view != null) {
                    sideSheetBehavior.z(view, i2, false);
                }
                break;
            default:
                View view2 = ((MraidResize) obj).f;
                if (!(view2 instanceof ImageView)) {
                    LogUtil.c("Resize", "Close button isn't ImageView");
                } else {
                    ((ImageView) view2).setImageResource(i2);
                }
                break;
        }
    }

    public /* synthetic */ h(Object obj, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }
}
