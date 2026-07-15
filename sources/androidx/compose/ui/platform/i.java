package androidx.compose.ui.platform;

import android.os.Trace;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t b;

    public /* synthetic */ i(t tVar, int i) {
        this.a = i;
        this.b = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        t tVar = this.b;
        switch (i) {
            case 0:
                kotlin.collections.m mVar = tVar.h;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!mVar.isEmpty()) {
                    try {
                        ((Function0) mVar.removeLast()).invoke();
                    } finally {
                        Trace.endSection();
                    }
                    break;
                }
                return;
            default:
                tVar.I1 = false;
                MotionEvent motionEvent = tVar.A1;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    tVar.H(motionEvent);
                    return;
                } else {
                    com.braze.l1.a("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
        }
    }
}
