package com.amazon.device.ads;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ DTBAdMRAIDBannerController b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ d(DTBAdMRAIDBannerController dTBAdMRAIDBannerController, ViewGroup viewGroup, boolean z, int i) {
        this.a = i;
        this.b = dTBAdMRAIDBannerController;
        this.c = viewGroup;
        this.d = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        boolean z = this.d;
        ViewGroup viewGroup = this.c;
        DTBAdMRAIDBannerController dTBAdMRAIDBannerController = this.b;
        switch (i) {
            case 0:
                dTBAdMRAIDBannerController.lambda$moveExpandedToDefaultImpl$3(viewGroup, z, valueAnimator);
                break;
            default:
                dTBAdMRAIDBannerController.lambda$moveResizedToDefaultImpl$1(viewGroup, z, valueAnimator);
                break;
        }
    }
}
