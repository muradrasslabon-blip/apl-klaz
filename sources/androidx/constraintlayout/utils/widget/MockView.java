package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.q;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public boolean d;
    public boolean e;
    public String f;
    public final Rect g;
    public int h;
    public int i;
    public int j;
    public int k;

    public MockView(Context context) {
        super(context);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.h = Color.argb(255, 0, 0, 0);
        this.i = Color.argb(255, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK);
        this.j = Color.argb(255, 50, 50, 50);
        this.k = 4;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.q);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 1) {
                    this.f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                } else if (index == 0) {
                    this.h = typedArrayObtainStyledAttributes.getColor(index, this.h);
                } else if (index == 2) {
                    this.j = typedArrayObtainStyledAttributes.getColor(index, this.j);
                } else if (index == 3) {
                    this.i = typedArrayObtainStyledAttributes.getColor(index, this.i);
                } else if (index == 5) {
                    this.e = typedArrayObtainStyledAttributes.getBoolean(index, this.e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f == null) {
            try {
                this.f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i2 = this.h;
        Paint paint = this.a;
        paint.setColor(i2);
        paint.setAntiAlias(true);
        int i3 = this.i;
        Paint paint2 = this.b;
        paint2.setColor(i3);
        paint2.setAntiAlias(true);
        this.c.setColor(this.j);
        this.k = androidx.compose.material.c.a(getResources().getDisplayMetrics().xdpi, 160.0f, this.k);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.d) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas2 = canvas;
            canvas2.drawLine(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, f2, this.a);
            canvas2.drawLine(BitmapDescriptorFactory.HUE_RED, f2, f, BitmapDescriptorFactory.HUE_RED, this.a);
            canvas2.drawLine(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, BitmapDescriptorFactory.HUE_RED, this.a);
            canvas2.drawLine(f, BitmapDescriptorFactory.HUE_RED, f, f2, this.a);
            canvas2.drawLine(f, f2, BitmapDescriptorFactory.HUE_RED, f2, this.a);
            canvas2.drawLine(BitmapDescriptorFactory.HUE_RED, f2, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, this.a);
        } else {
            canvas2 = canvas;
        }
        String str = this.f;
        if (str == null || !this.e) {
            return;
        }
        int length = str.length();
        Paint paint = this.b;
        Rect rect = this.g;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i = rect.left;
        int i2 = this.k;
        rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
        canvas2.drawRect(rect, this.c);
        canvas2.drawText(this.f, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.h = Color.argb(255, 0, 0, 0);
        this.i = Color.argb(255, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK);
        this.j = Color.argb(255, 50, 50, 50);
        this.k = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.h = Color.argb(255, 0, 0, 0);
        this.i = Color.argb(255, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK);
        this.j = Color.argb(255, 50, 50, 50);
        this.k = 4;
        a(context, attributeSet);
    }
}
