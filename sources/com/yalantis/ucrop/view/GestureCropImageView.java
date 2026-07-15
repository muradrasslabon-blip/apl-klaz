package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.TextView;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.yalantis.ucrop.UCropActivity;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class GestureCropImageView extends CropImageView {
    public ScaleGestureDetector G;
    public com.yalantis.ucrop.util.c H;
    public GestureDetector I;
    public float J;
    public float K;
    public boolean L;
    public boolean N;
    public boolean V;
    public int W;

    public GestureCropImageView(Context context) {
        super(context);
        this.L = true;
        this.N = true;
        this.V = true;
        this.W = 5;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public final void d() {
        super.d();
        this.I = new GestureDetector(getContext(), new androidx.camera.viewfinder.core.c(this, 4), null, true);
        this.G = new ScaleGestureDetector(getContext(), new c(this));
        com.adyen.checkout.ui.core.internal.a aVar = new com.adyen.checkout.ui.core.internal.a(this);
        com.yalantis.ucrop.util.c cVar = new com.yalantis.ucrop.util.c();
        cVar.i = aVar;
        cVar.e = -1;
        cVar.f = -1;
        this.H = cVar;
    }

    public int getDoubleTapScaleSteps() {
        return this.W;
    }

    public float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.W));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            h();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.J = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.K = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
        }
        if (this.V) {
            this.I.onTouchEvent(motionEvent);
        }
        if (this.N) {
            this.G.onTouchEvent(motionEvent);
        }
        if (this.L) {
            com.yalantis.ucrop.util.c cVar = this.H;
            cVar.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                cVar.c = motionEvent.getX();
                cVar.d = motionEvent.getY();
                cVar.e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
                cVar.g = BitmapDescriptorFactory.HUE_RED;
                cVar.h = true;
            } else if (actionMasked == 1) {
                cVar.e = -1;
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    cVar.a = motionEvent.getX();
                    cVar.b = motionEvent.getY();
                    cVar.f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                    cVar.g = BitmapDescriptorFactory.HUE_RED;
                    cVar.h = true;
                } else if (actionMasked == 6) {
                    cVar.f = -1;
                }
            } else if (cVar.e != -1 && cVar.f != -1 && motionEvent.getPointerCount() > cVar.f) {
                float x = motionEvent.getX(cVar.e);
                float y = motionEvent.getY(cVar.e);
                float x2 = motionEvent.getX(cVar.f);
                float y2 = motionEvent.getY(cVar.f);
                if (cVar.h) {
                    cVar.g = BitmapDescriptorFactory.HUE_RED;
                    cVar.h = false;
                } else {
                    float f = cVar.a;
                    float degrees = (((float) Math.toDegrees((float) Math.atan2(y2 - y, x2 - x))) % 360.0f) - (((float) Math.toDegrees((float) Math.atan2(cVar.b - cVar.d, f - cVar.c))) % 360.0f);
                    cVar.g = degrees;
                    if (degrees < -180.0f) {
                        cVar.g = degrees + 360.0f;
                    } else if (degrees > 180.0f) {
                        cVar.g = degrees - 360.0f;
                    }
                }
                GestureCropImageView gestureCropImageView = (GestureCropImageView) cVar.i.a;
                float f2 = cVar.g;
                float f3 = gestureCropImageView.J;
                float f4 = gestureCropImageView.K;
                Matrix matrix = gestureCropImageView.g;
                if (f2 != BitmapDescriptorFactory.HUE_RED) {
                    matrix.postRotate(f2, f3, f4);
                    gestureCropImageView.setImageMatrix(matrix);
                    d dVar = gestureCropImageView.j;
                    if (dVar != null) {
                        float[] fArr = gestureCropImageView.f;
                        matrix.getValues(fArr);
                        double d = fArr[1];
                        matrix.getValues(fArr);
                        float f5 = (float) (-(Math.atan2(d, fArr[0]) * 57.29577951308232d));
                        TextView textView = ((UCropActivity) ((com.yalantis.ucrop.b) dVar).b).w;
                        if (textView != null) {
                            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f5)));
                        }
                    }
                }
                cVar.a = x2;
                cVar.b = y2;
                cVar.c = x;
                cVar.d = y;
            }
        }
        if ((motionEvent.getAction() & 255) == 1) {
            setImageToWrapCropBounds();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.W = i;
    }

    public void setGestureEnabled(boolean z) {
        this.V = z;
    }

    public void setRotateEnabled(boolean z) {
        this.L = z;
    }

    public void setScaleEnabled(boolean z) {
        this.N = z;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.L = true;
        this.N = true;
        this.V = true;
        this.W = 5;
    }
}
