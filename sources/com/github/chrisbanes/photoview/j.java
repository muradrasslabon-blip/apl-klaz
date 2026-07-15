package com.github.chrisbanes.photoview;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements GestureDetector.OnDoubleTapListener {
    public final /* synthetic */ m a;

    public j(m mVar) {
        this.a = mVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float fD;
        float x;
        float y;
        float f;
        m mVar = this.a;
        try {
            fD = mVar.d();
            x = motionEvent.getX();
            y = motionEvent.getY();
            f = mVar.d;
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        if (fD < f) {
            mVar.e(f, x, y, true);
            return true;
        }
        if (fD >= f) {
            float f2 = mVar.e;
            if (fD < f2) {
                mVar.e(f2, x, y, true);
                return true;
            }
        }
        mVar.e(mVar.c, x, y, true);
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        m mVar = this.a;
        PhotoView photoView = mVar.h;
        View.OnClickListener onClickListener = mVar.p;
        if (onClickListener != null) {
            onClickListener.onClick(photoView);
        }
        mVar.b();
        Matrix matrixC = mVar.c();
        RectF rectF = mVar.n;
        if (photoView.getDrawable() != null) {
            rectF.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
            matrixC.mapRect(rectF);
        } else {
            rectF = null;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (rectF == null || !rectF.contains(x, y)) {
            return false;
        }
        rectF.width();
        rectF.height();
        return true;
    }
}
