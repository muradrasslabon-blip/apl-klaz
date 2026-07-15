package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.airbnb.lottie.network.e;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.yalantis.ucrop.UCropActivity;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class CropImageView extends TransformImageView {
    public b A;
    public float B;
    public float C;
    public int D;
    public int E;
    public long F;
    public final RectF u;
    public final Matrix v;
    public float w;
    public float x;
    public com.yalantis.ucrop.callback.a y;
    public a z;

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = new RectF();
        this.v = new Matrix();
        this.x = 10.0f;
        this.A = null;
        this.D = 0;
        this.E = 0;
        this.F = 500L;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public final void e() {
        super.e();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.w == BitmapDescriptorFactory.HUE_RED) {
            this.w = intrinsicWidth / intrinsicHeight;
        }
        int i = this.h;
        float f = i;
        float f2 = this.w;
        int i2 = (int) (f / f2);
        int i3 = this.i;
        RectF rectF = this.u;
        if (i2 > i3) {
            float f3 = i3;
            rectF.set((i - ((int) (f2 * f3))) / 2, BitmapDescriptorFactory.HUE_RED, r5 + r2, f3);
        } else {
            rectF.set(BitmapDescriptorFactory.HUE_RED, (i3 - i2) / 2, f, i2 + r7);
        }
        g(intrinsicWidth, intrinsicHeight);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fMax = Math.max(rectF.width() / intrinsicWidth, rectF.height() / intrinsicHeight);
        float f4 = ((fWidth - (intrinsicWidth * fMax)) / 2.0f) + rectF.left;
        float f5 = ((fHeight - (intrinsicHeight * fMax)) / 2.0f) + rectF.top;
        Matrix matrix = this.g;
        matrix.reset();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(f4, f5);
        setImageMatrix(matrix);
        com.yalantis.ucrop.callback.a aVar = this.y;
        if (aVar != null) {
            ((UCropView) ((e) aVar).b).b.setTargetAspectRatio(this.w);
        }
        d dVar = this.j;
        if (dVar != null) {
            ((com.yalantis.ucrop.b) dVar).d(getCurrentScale());
            d dVar2 = this.j;
            float currentAngle = getCurrentAngle();
            TextView textView = ((UCropActivity) ((com.yalantis.ucrop.b) dVar2).b).w;
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(currentAngle)));
            }
        }
    }

    public final void g(float f, float f2) {
        RectF rectF = this.u;
        float fMin = Math.min(Math.min(rectF.width() / f, rectF.width() / f2), Math.min(rectF.height() / f2, rectF.height() / f));
        this.C = fMin;
        this.B = fMin * this.x;
    }

    public com.yalantis.ucrop.callback.a getCropBoundsChangeListener() {
        return this.y;
    }

    public float getMaxScale() {
        return this.B;
    }

    public float getMinScale() {
        return this.C;
    }

    public float getTargetAspectRatio() {
        return this.w;
    }

    public final void h() {
        removeCallbacks(this.z);
        removeCallbacks(this.A);
    }

    public final boolean i(float[] fArr) {
        Matrix matrix = this.v;
        matrix.reset();
        matrix.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        matrix.mapPoints(fArrCopyOf);
        RectF rectF = this.u;
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        float[] fArr2 = {f, f2, f3, f2, f3, f4, f, f4};
        matrix.mapPoints(fArr2);
        return kotlin.math.a.k0(fArrCopyOf).contains(kotlin.math.a.k0(fArr2));
    }

    public final void j(float f, float f2, float f3) {
        Matrix matrix = this.g;
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            if (f != BitmapDescriptorFactory.HUE_RED) {
                matrix.postScale(f, f, f2, f3);
                setImageMatrix(matrix);
                d dVar = this.j;
                if (dVar != null) {
                    ((com.yalantis.ucrop.b) dVar).d(c(matrix));
                    return;
                }
                return;
            }
            return;
        }
        if (f >= 1.0f || getCurrentScale() * f < getMinScale() || f == BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        matrix.postScale(f, f, f2, f3);
        setImageMatrix(matrix);
        d dVar2 = this.j;
        if (dVar2 != null) {
            ((com.yalantis.ucrop.b) dVar2).d(c(matrix));
        }
    }

    public final void k(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            j(f / getCurrentScale(), f2, f3);
        }
    }

    public void setCropBoundsChangeListener(com.yalantis.ucrop.callback.a aVar) {
        this.y = aVar;
    }

    public void setCropRect(RectF rectF) {
        this.w = rectF.width() / rectF.height();
        this.u.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        if (getDrawable() != null) {
            g(r5.getIntrinsicWidth(), r5.getIntrinsicHeight());
        }
        setImageToWrapCropBounds();
    }

    public void setImageToWrapCropBounds(boolean z) {
        boolean z2;
        float f;
        float fMax;
        if (this.n) {
            float[] fArr = this.d;
            if (i(fArr)) {
                return;
            }
            float[] fArr2 = this.e;
            float f2 = fArr2[0];
            float f3 = fArr2[1];
            float currentScale = getCurrentScale();
            RectF rectF = this.u;
            float fCenterX = rectF.centerX() - f2;
            float fCenterY = rectF.centerY() - f3;
            Matrix matrix = this.v;
            matrix.reset();
            matrix.setTranslate(fCenterX, fCenterY);
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            matrix.mapPoints(fArrCopyOf);
            boolean zI = i(fArrCopyOf);
            if (zI) {
                matrix.reset();
                matrix.setRotate(-getCurrentAngle());
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, fArr.length);
                float f4 = rectF.left;
                float f5 = rectF.top;
                float f6 = rectF.right;
                float f7 = rectF.bottom;
                float[] fArr3 = {f4, f5, f6, f5, f6, f7, f4, f7};
                matrix.mapPoints(fArrCopyOf2);
                matrix.mapPoints(fArr3);
                RectF rectFK0 = kotlin.math.a.k0(fArrCopyOf2);
                RectF rectFK02 = kotlin.math.a.k0(fArr3);
                float f8 = rectFK0.left - rectFK02.left;
                float f9 = rectFK0.top - rectFK02.top;
                float f10 = rectFK0.right - rectFK02.right;
                float f11 = rectFK0.bottom - rectFK02.bottom;
                fMax = BitmapDescriptorFactory.HUE_RED;
                if (f8 <= BitmapDescriptorFactory.HUE_RED) {
                    f8 = 0.0f;
                }
                if (f9 <= BitmapDescriptorFactory.HUE_RED) {
                    f9 = 0.0f;
                }
                if (f10 >= BitmapDescriptorFactory.HUE_RED) {
                    f10 = 0.0f;
                }
                if (f11 >= BitmapDescriptorFactory.HUE_RED) {
                    f11 = 0.0f;
                }
                float[] fArr4 = {f8, f9, f10, f11};
                matrix.reset();
                matrix.setRotate(getCurrentAngle());
                matrix.mapPoints(fArr4);
                fCenterX = -(fArr4[0] + fArr4[2]);
                fCenterY = -(fArr4[1] + fArr4[3]);
                f = f3;
                z2 = zI;
            } else {
                RectF rectF2 = new RectF(rectF);
                matrix.reset();
                matrix.setRotate(getCurrentAngle());
                matrix.mapRect(rectF2);
                z2 = zI;
                f = f3;
                float[] fArr5 = {(float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d)), (float) Math.sqrt(Math.pow(fArr[3] - fArr[5], 2.0d) + Math.pow(fArr[2] - fArr[4], 2.0d))};
                fMax = (Math.max(rectF2.width() / fArr5[0], rectF2.height() / fArr5[1]) * currentScale) - currentScale;
            }
            float f12 = fCenterY;
            float f13 = fMax;
            if (z) {
                a aVar = new a(this, this.F, f2, f, fCenterX, f12, currentScale, f13, z2);
                this.z = aVar;
                post(aVar);
                return;
            }
            f(fCenterX, f12);
            if (z2) {
                return;
            }
            k(currentScale + f13, rectF.centerX(), rectF.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(long j) {
        if (j > 0) {
            this.F = j;
        } else {
            com.google.gson.internal.b.n("Animation duration cannot be negative value.");
        }
    }

    public void setMaxResultImageSizeX(int i) {
        this.D = i;
    }

    public void setMaxResultImageSizeY(int i) {
        this.E = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.x = f;
    }

    public void setTargetAspectRatio(float f) {
        if (getDrawable() == null) {
            this.w = f;
            return;
        }
        if (f == BitmapDescriptorFactory.HUE_RED) {
            this.w = r0.getIntrinsicWidth() / r0.getIntrinsicHeight();
        } else {
            this.w = f;
        }
        com.yalantis.ucrop.callback.a aVar = this.y;
        if (aVar != null) {
            ((UCropView) ((e) aVar).b).b.setTargetAspectRatio(this.w);
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public void setImageToWrapCropBounds() {
        setImageToWrapCropBounds(true);
    }
}
