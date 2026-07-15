package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends q {
    public final /* synthetic */ int k;

    @Override // androidx.constraintlayout.motion.utils.q
    public final boolean d(float f, long j, View view, androidx.constraintlayout.core.motion.utils.e eVar) {
        switch (this.k) {
            case 0:
                view.setAlpha(b(f, j, view, eVar));
                break;
            case 1:
                view.setElevation(b(f, j, view, eVar));
                break;
            case 2:
                view.setRotation(b(f, j, view, eVar));
                break;
            case 3:
                view.setRotationX(b(f, j, view, eVar));
                break;
            case 4:
                view.setRotationY(b(f, j, view, eVar));
                break;
            case 5:
                view.setScaleX(b(f, j, view, eVar));
                break;
            case 6:
                view.setScaleY(b(f, j, view, eVar));
                break;
            case 7:
                view.setTranslationX(b(f, j, view, eVar));
                break;
            case 8:
                view.setTranslationY(b(f, j, view, eVar));
                break;
            default:
                view.setTranslationZ(b(f, j, view, eVar));
                break;
        }
        return this.h;
    }
}
