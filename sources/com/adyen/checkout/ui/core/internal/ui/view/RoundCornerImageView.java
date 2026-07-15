package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class RoundCornerImageView extends AppCompatImageView {
    public final Paint d;
    public float e;
    public float f;
    public int g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.d = new Paint();
        this.h = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.adyen.checkout.ui.core.b.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            setStrokeColor(typedArrayObtainStyledAttributes.getColor(1, -16777216));
            setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(2, 4.0f));
            setRadius(typedArrayObtainStyledAttributes.getDimension(0, 9.0f));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean getBorderEnabled() {
        return this.h;
    }

    public final float getRadius() {
        return this.e;
    }

    public final int getStrokeColor() {
        return this.g;
    }

    public final float getStrokeWidth() {
        return this.f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (!this.h) {
            super.onDraw(canvas);
            return;
        }
        float f = this.f;
        RectF rectF = new RectF(f / 2.0f, f / 2.0f, getWidth() - (this.f / 2.0f), getHeight() - (this.f / 2.0f));
        Paint paint = this.d;
        paint.reset();
        if (this.f > BitmapDescriptorFactory.HUE_RED) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            paint.setColor(this.g);
            paint.setStrokeWidth(this.f);
            float f2 = this.e;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        Path path = new Path();
        float f3 = this.e;
        path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        float f = this.f;
        super.onMeasure((((int) f) * 2) + i, (((int) f) * 2) + i2);
    }

    public final void setBorderEnabled(boolean z) {
        this.h = z;
        invalidate();
    }

    public final void setRadius(float f) {
        this.e = f;
        invalidate();
    }

    public final void setStrokeColor(int i) {
        this.g = i;
        invalidate();
    }

    public final void setStrokeWidth(float f) {
        this.f = f;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ RoundCornerImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context) {
        this(context, null, 6, 0);
        context.getClass();
    }
}
