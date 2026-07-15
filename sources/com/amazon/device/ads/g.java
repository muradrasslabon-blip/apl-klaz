package com.amazon.device.ads;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ DTBAdMRAIDController b;

    public /* synthetic */ g(DTBAdMRAIDController dTBAdMRAIDController, int i) {
        this.a = i;
        this.b = dTBAdMRAIDController;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.a;
        DTBAdMRAIDController dTBAdMRAIDController = this.b;
        switch (i) {
            case 0:
                return dTBAdMRAIDController.lambda$setCloseIndicatorContent$3(view, motionEvent);
            default:
                return ((DTBAdMRAIDExpandedController) dTBAdMRAIDController).lambda$addCloseIndicator$0(view, motionEvent);
        }
    }
}
