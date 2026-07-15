package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class HorizontalProgressWheelView extends View {
    public final Rect a;
    public a b;
    public float c;
    public final Paint d;
    public final Paint e;
    public final int f;
    public final int g;
    public final int h;
    public boolean i;
    public float j;
    public int k;

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Rect();
        this.k = getContext().getColor(R.color.ucrop_color_widget_rotate_mid_line);
        this.f = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_horizontal_wheel_progress_line);
        this.g = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_height_horizontal_wheel_progress_line);
        this.h = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_margin_horizontal_wheel_progress_line);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(this.f);
        this.d.setColor(getResources().getColor(R.color.ucrop_color_progress_wheel_line));
        Paint paint2 = new Paint(this.d);
        this.e = paint2;
        paint2.setColor(this.k);
        this.e.setStrokeCap(Paint.Cap.ROUND);
        this.e.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_middle_wheel_progress_line));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = this.a;
        Canvas canvas2 = canvas;
        canvas.getClipBounds(rect);
        int iWidth = rect.width() / (this.f + this.h);
        float f = this.j % (r8 + r7);
        int i = 0;
        while (true) {
            int i2 = this.g;
            if (i >= iWidth) {
                canvas.drawLine(rect.centerX(), rect.centerY() - (i2 / 2.0f), rect.centerX(), (i2 / 2.0f) + rect.centerY(), this.e);
                return;
            }
            int i3 = iWidth / 4;
            Paint paint = this.d;
            if (i < i3) {
                paint.setAlpha((int) ((i / i3) * 255.0f));
            } else if (i > (iWidth * 3) / 4) {
                paint.setAlpha((int) (((iWidth - i) / i3) * 255.0f));
            } else {
                paint.setAlpha(255);
            }
            float f2 = -f;
            canvas2.drawLine(rect.left + f2 + ((r7 + r8) * i), rect.centerY() - (i2 / 4.0f), f2 + rect.left + ((r7 + r8) * i), (i2 / 4.0f) + rect.centerY(), this.d);
            i++;
            canvas2 = canvas;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.c = motionEvent.getX();
            return true;
        }
        if (action == 1) {
            a aVar = this.b;
            if (aVar != null) {
                this.i = false;
                aVar.a();
            }
        } else if (action == 2) {
            float x = motionEvent.getX() - this.c;
            if (x != BitmapDescriptorFactory.HUE_RED) {
                if (!this.i) {
                    this.i = true;
                    a aVar2 = this.b;
                    if (aVar2 != null) {
                        aVar2.b();
                    }
                }
                this.j -= x;
                postInvalidate();
                this.c = motionEvent.getX();
                a aVar3 = this.b;
                if (aVar3 != null) {
                    aVar3.c(-x);
                    return true;
                }
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i) {
        this.k = i;
        this.e.setColor(i);
        invalidate();
    }

    public void setScrollingListener(a aVar) {
        this.b = aVar;
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }
}
