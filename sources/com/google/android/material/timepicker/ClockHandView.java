package com.google.android.material.timepicker;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.room.u;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.b0;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends View {
    public static final /* synthetic */ int q = 0;
    public final int a;
    public final TimeInterpolator b;
    public final ValueAnimator c;
    public boolean d;
    public boolean e;
    public final ArrayList f;
    public final int g;
    public final float h;
    public final Paint i;
    public final RectF j;
    public final int k;
    public float l;
    public boolean m;
    public double n;
    public int o;
    public int p;

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.c = valueAnimator;
        this.f = new ArrayList();
        Paint paint = new Paint();
        this.i = paint;
        this.j = new RectF();
        this.p = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.b.m, i, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.a = androidx.versionedparcelable.a.i0(context, R.attr.motionDurationLong2, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK);
        this.b = androidx.versionedparcelable.a.j0(context, R.attr.motionEasingEmphasizedInterpolator, com.google.android.material.animation.a.b);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.k = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.h = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        setHandRotation(BitmapDescriptorFactory.HUE_RED);
        ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i2 = ClockHandView.q;
                this.a.a(((Float) valueAnimator2.getAnimatedValue()).floatValue());
            }
        });
        valueAnimator.addListener(new e());
    }

    public final void a(float f) {
        float f2 = f % 360.0f;
        this.l = f2;
        this.n = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i = this.p;
        int iRound = this.o;
        if (i == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f3 = width;
        float f4 = iRound;
        float fCos = (((float) Math.cos(this.n)) * f4) + f3;
        float fSin = (f4 * ((float) Math.sin(this.n))) + height;
        float f5 = this.g;
        this.j.set(fCos - f5, fSin - f5, fCos + f5, fSin + f5);
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((g) it.next());
            if (Math.abs(clockFaceView.G - f2) > 0.001f) {
                clockFaceView.G = f2;
                clockFaceView.s();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i = this.p;
        int iRound = this.o;
        if (i == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f = width;
        float f2 = iRound;
        float fCos = (((float) Math.cos(this.n)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.n))) + f3;
        Paint paint = this.i;
        paint.setStrokeWidth(BitmapDescriptorFactory.HUE_RED);
        canvas.drawCircle(fCos, fSin, this.g, paint);
        double dSin = Math.sin(this.n);
        paint.setStrokeWidth(this.k);
        canvas.drawLine(f, f3, width + ((int) (Math.cos(this.n) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f3, this.h, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c.isRunning()) {
            return;
        }
        setHandRotation(this.l);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z4 = false;
        if (actionMasked == 0) {
            this.m = false;
            z = true;
            z2 = false;
            z3 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z3 = this.m;
            z2 = actionMasked == 1;
            if (this.e) {
                this.p = u.A((float) (getWidth() / 2), (float) (getHeight() / 2), x, y) <= ((float) Math.round(((float) this.o) * 0.66f)) + b0.g(getContext(), 12) ? 2 : 1;
            }
            z = false;
        } else {
            z2 = false;
            z3 = false;
            z = false;
        }
        boolean z5 = this.m;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f = i;
        boolean z6 = this.l != f;
        if (z && z6) {
            z4 = true;
        } else if (z6 || z3) {
            if (z2 && this.d) {
                z4 = true;
            }
            setHandRotation(f, z4);
            z4 = true;
        }
        this.m = z5 | z4;
        return true;
    }

    public void setAnimateOnTouchUp(boolean z) {
        this.d = z;
    }

    public void setCircleRadius(int i) {
        this.o = i;
        invalidate();
    }

    public void setHandRotation(float f, boolean z) {
        ValueAnimator valueAnimator = this.c;
        valueAnimator.cancel();
        if (!z) {
            a(f);
            return;
        }
        float f2 = this.l;
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f2 < 180.0f && f > 180.0f) {
                f2 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
        valueAnimator.setFloatValues(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        valueAnimator.setDuration(this.a);
        valueAnimator.setInterpolator(this.b);
        valueAnimator.start();
    }

    public void setOnActionUpListener(f fVar) {
    }

    public void setHandRotation(float f) {
        setHandRotation(f, false);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }
}
