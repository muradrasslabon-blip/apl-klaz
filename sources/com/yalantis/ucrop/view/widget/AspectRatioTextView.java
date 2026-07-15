package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class AspectRatioTextView extends AppCompatTextView {
    public final Rect h;
    public final Paint i;
    public final int j;
    public float k;
    public String l;
    public float m;
    public float n;

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.yalantis.ucrop.a.a);
        setGravity(1);
        this.l = typedArrayObtainStyledAttributes.getString(0);
        this.m = typedArrayObtainStyledAttributes.getFloat(1, BitmapDescriptorFactory.HUE_RED);
        float f = typedArrayObtainStyledAttributes.getFloat(2, BitmapDescriptorFactory.HUE_RED);
        this.n = f;
        float f2 = this.m;
        if (f2 == BitmapDescriptorFactory.HUE_RED || f == BitmapDescriptorFactory.HUE_RED) {
            this.k = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.k = f2 / f;
        }
        this.j = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.FILL);
        h();
        g(getResources().getColor(R.color.ucrop_color_widget_active));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void g(int i) {
        Paint paint = this.i;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[]{0}}, new int[]{i, getContext().getColor(R.color.ucrop_color_widget)}));
    }

    public final void h() {
        if (!TextUtils.isEmpty(this.l)) {
            setText(this.l);
            return;
        }
        Locale locale = Locale.US;
        setText(((int) this.m) + ":" + ((int) this.n));
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.h);
            float f = (r0.right - r0.left) / 2.0f;
            float f2 = r0.bottom - (r0.top / 2.0f);
            int i = this.j;
            canvas.drawCircle(f, f2 - (i * 1.5f), i / 2.0f, this.i);
        }
    }

    public void setActiveColor(int i) {
        g(i);
        invalidate();
    }

    public void setAspectRatio(AspectRatio aspectRatio) {
        this.l = aspectRatio.a;
        float f = aspectRatio.b;
        this.m = f;
        float f2 = aspectRatio.c;
        this.n = f2;
        if (f == BitmapDescriptorFactory.HUE_RED || f2 == BitmapDescriptorFactory.HUE_RED) {
            this.k = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.k = f / f2;
        }
        h();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context) {
        this(context, null);
    }
}
