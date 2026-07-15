package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static final n m = new n(0.5f);
    public com.adyen.checkout.components.core.internal.util.a a = new o();
    public com.adyen.checkout.components.core.internal.util.a b = new o();
    public com.adyen.checkout.components.core.internal.util.a c = new o();
    public com.adyen.checkout.components.core.internal.util.a d = new o();
    public d e = new a(BitmapDescriptorFactory.HUE_RED);
    public d f = new a(BitmapDescriptorFactory.HUE_RED);
    public d g = new a(BitmapDescriptorFactory.HUE_RED);
    public d h = new a(BitmapDescriptorFactory.HUE_RED);
    public f i;
    public f j;
    public f k;
    public f l;

    public r() {
        int i = 0;
        this.i = new f(i);
        this.j = new f(i);
        this.k = new f(i);
        this.l = new f(i);
    }

    public static p a(Context context, int i, int i2) {
        return b(context, i, i2, new a(BitmapDescriptorFactory.HUE_RED));
    }

    public static p b(Context context, int i, int i2, d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i2, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(com.google.android.material.b.b0);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            d dVarE = e(typedArrayObtainStyledAttributes, 5, dVar);
            d dVarE2 = e(typedArrayObtainStyledAttributes, 8, dVarE);
            d dVarE3 = e(typedArrayObtainStyledAttributes, 9, dVarE);
            d dVarE4 = e(typedArrayObtainStyledAttributes, 7, dVarE);
            d dVarE5 = e(typedArrayObtainStyledAttributes, 6, dVarE);
            p pVar = new p();
            pVar.a = com.adyen.checkout.sessions.core.internal.ui.model.a.u(i4);
            pVar.e = dVarE2;
            pVar.b = com.adyen.checkout.sessions.core.internal.ui.model.a.u(i5);
            pVar.f = dVarE3;
            pVar.c = com.adyen.checkout.sessions.core.internal.ui.model.a.u(i6);
            pVar.g = dVarE4;
            pVar.d = com.adyen.checkout.sessions.core.internal.ui.model.a.u(i7);
            pVar.h = dVarE5;
            return pVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static p c(Context context, AttributeSet attributeSet, int i, int i2, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.b.L, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, dVar);
    }

    public static p d(Context context, AttributeSet attributeSet, int i, int i2) {
        return c(context, attributeSet, i, i2, new a(BitmapDescriptorFactory.HUE_RED));
    }

    public static d e(TypedArray typedArray, int i, d dVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new n(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return dVar;
    }

    public final boolean f() {
        return (this.b instanceof o) && (this.a instanceof o) && (this.c instanceof o) && (this.d instanceof o);
    }

    public final boolean g(RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && f();
    }

    public final p h() {
        p pVar = new p();
        pVar.a = this.a;
        pVar.b = this.b;
        pVar.c = this.c;
        pVar.d = this.d;
        pVar.e = this.e;
        pVar.f = this.f;
        pVar.g = this.g;
        pVar.h = this.h;
        pVar.i = this.i;
        pVar.j = this.j;
        pVar.k = this.k;
        pVar.l = this.l;
        return pVar;
    }

    public final r i(q qVar) {
        p pVarH = h();
        pVarH.e = qVar.a(this.e);
        pVarH.f = qVar.a(this.f);
        pVarH.h = qVar.a(this.h);
        pVarH.g = qVar.a(this.g);
        return pVarH.a();
    }

    public final String toString() {
        return "[" + this.e + ", " + this.f + ", " + this.g + ", " + this.h + "]";
    }
}
