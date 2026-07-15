package com.google.android.material.shape;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import com.braze.l1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class j extends Drawable implements c0 {
    public static final Paint F;
    public static final i[] G;
    public androidx.dynamicanimation.animation.g A;
    public final androidx.dynamicanimation.animation.f[] B;
    public float[] C;
    public float[] D;
    public com.amazon.aps.ads.activity.a E;
    public final com.adyen.checkout.components.core.internal.data.api.b a;
    public h b;
    public final a0[] c;
    public final a0[] d;
    public final BitSet e;
    public boolean f;
    public boolean g;
    public final Matrix h;
    public final Path i;
    public final Path j;
    public final RectF k;
    public final RectF l;
    public final Region m;
    public final Region n;
    public final Paint o;
    public final Paint p;
    public final com.google.android.material.shadow.a q;
    public final com.adyen.checkout.components.core.internal.provider.b r;
    public final t s;
    public PorterDuffColorFilter t;
    public PorterDuffColorFilter u;
    public int v;
    public final RectF w;
    public boolean x;
    public boolean y;
    public r z;

    static {
        Paint paint = new Paint(1);
        F = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        G = new i[4];
        int i = 0;
        while (true) {
            i[] iVarArr = G;
            if (i >= iVarArr.length) {
                return;
            }
            iVarArr[i] = new i(i);
            i++;
        }
    }

    public j(h hVar) {
        this.a = new com.adyen.checkout.components.core.internal.data.api.b(this, false);
        this.c = new a0[4];
        this.d = new a0[4];
        this.e = new BitSet(8);
        this.h = new Matrix();
        this.i = new Path();
        this.j = new Path();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new Region();
        this.n = new Region();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.p = paint2;
        this.q = new com.google.android.material.shadow.a();
        this.s = Looper.getMainLooper().getThread() == Thread.currentThread() ? s.a : new t();
        this.w = new RectF();
        this.x = true;
        this.y = true;
        this.B = new androidx.dynamicanimation.animation.f[4];
        this.b = hVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        C();
        A(getState());
        this.r = new com.adyen.checkout.components.core.internal.provider.b(this);
    }

    public static float c(RectF rectF, r rVar, float[] fArr) {
        if (fArr == null) {
            if (rVar.g(rectF)) {
                return rVar.e.a(rectF);
            }
            return -1.0f;
        }
        if (fArr.length > 1) {
            float f = fArr[0];
            for (int i = 1; i < fArr.length; i++) {
                if (fArr[i] != f) {
                    return -1.0f;
                }
            }
        }
        if (rVar.f()) {
            return fArr[0];
        }
        return -1.0f;
    }

    public final boolean A(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.b.d == null || color2 == (colorForState2 = this.b.d.getColorForState(iArr, (color2 = (paint2 = this.o).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.b.e == null || color == (colorForState = this.b.e.getColorForState(iArr, (color = (paint = this.p).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final void B(int[] iArr, boolean z) {
        r rVarA;
        int i;
        RectF rectFH = h();
        if (this.b.b == null || rectFH.isEmpty()) {
            return;
        }
        boolean z2 = z | (this.A == null);
        if (this.C == null) {
            this.C = new float[4];
        }
        i0 i0Var = this.b.b;
        r[] rVarArr = i0Var.d;
        int i2 = i0Var.a;
        int[][] iArr2 = i0Var.c;
        h0 h0Var = i0Var.h;
        h0 h0Var2 = i0Var.g;
        h0 h0Var3 = i0Var.f;
        h0 h0Var4 = i0Var.e;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            } else if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    i = -1;
                    break;
                } else {
                    if (StateSet.stateSetMatches(iArr2[i4], iArr3)) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
            }
            i3 = i;
        }
        if (h0Var4 == null && h0Var3 == null && h0Var2 == null && h0Var == null) {
            rVarA = rVarArr[i3];
        } else {
            p pVarH = rVarArr[i3].h();
            if (h0Var4 != null) {
                pVarH.e = h0Var4.c(iArr);
            }
            if (h0Var3 != null) {
                pVarH.f = h0Var3.c(iArr);
            }
            if (h0Var2 != null) {
                pVarH.h = h0Var2.c(iArr);
            }
            if (h0Var != null) {
                pVarH.g = h0Var.c(iArr);
            }
            rVarA = pVarH.a();
        }
        int i5 = 0;
        while (i5 < 4) {
            this.s.getClass();
            float fA = (i5 != 1 ? i5 != 2 ? i5 != 3 ? rVarA.f : rVarA.e : rVarA.h : rVarA.g).a(rectFH);
            if (z2) {
                this.C[i5] = fA;
            }
            androidx.dynamicanimation.animation.f[] fVarArr = this.B;
            androidx.dynamicanimation.animation.f fVar = fVarArr[i5];
            if (fVar != null) {
                fVar.a(fA);
                if (z2) {
                    fVarArr[i5].d();
                }
            }
            i5++;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    public final boolean C() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        PorterDuffColorFilter porterDuffColorFilter3 = this.u;
        h hVar = this.b;
        ColorStateList colorStateList = hVar.f;
        PorterDuff.Mode mode = hVar.g;
        if (colorStateList == null || mode == null) {
            int color = this.o.getColor();
            int iD = d(color);
            this.v = iD;
            porterDuffColorFilter = iD != color ? new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iD2 = d(colorStateList.getColorForState(getState(), 0));
            this.v = iD2;
            porterDuffColorFilter = new PorterDuffColorFilter(iD2, mode);
        }
        this.t = porterDuffColorFilter;
        this.b.getClass();
        this.u = null;
        this.b.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.t) && Objects.equals(porterDuffColorFilter3, this.u)) ? false : true;
    }

    public final void D() {
        h hVar = this.b;
        float f = hVar.n + BitmapDescriptorFactory.HUE_RED;
        hVar.p = (int) Math.ceil(0.75f * f);
        this.b.q = (int) Math.ceil(f * 0.25f);
        C();
        super.invalidateSelf();
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        h hVar = this.b;
        this.s.a(hVar.a, this.C, hVar.j, rectF, this.r, path);
        if (this.b.i != 1.0f) {
            Matrix matrix = this.h;
            matrix.reset();
            float f = this.b.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.w, true);
    }

    public final int d(int i) {
        h hVar = this.b;
        float f = hVar.n + BitmapDescriptorFactory.HUE_RED + hVar.m;
        com.google.android.material.elevation.a aVar = hVar.c;
        return aVar != null ? aVar.a(f, i) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        Paint paint2 = this.o;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i = this.b.l;
        paint2.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        Paint paint3 = this.p;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.b.k);
        int alpha2 = paint3.getAlpha();
        int i2 = this.b.l;
        paint3.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        Paint.Style style = this.b.r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z = this.f;
            paint = paint2;
            Path path = this.i;
            if (z) {
                b(h(), path);
                this.f = false;
            }
            h hVar = this.b;
            int i3 = hVar.o;
            if (i3 != 1 && hVar.p > 0 && (i3 == 2 || (!p() && !path.isConvex() && Build.VERSION.SDK_INT < 29))) {
                canvas.save();
                canvas.translate((int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.b.q)), j());
                if (this.x) {
                    RectF rectF = this.w;
                    int iWidth = (int) (rectF.width() - getBounds().width());
                    int iHeight = (int) (rectF.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        l1.a("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        return;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(androidx.camera.camera2.adapter.b0.k(this.b.p, 2, (int) rectF.width(), iWidth), androidx.camera.camera2.adapter.b0.k(this.b.p, 2, (int) rectF.height(), iHeight), Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f = (getBounds().left - this.b.p) - iWidth;
                    float f2 = (getBounds().top - this.b.p) - iHeight;
                    canvas2.translate(-f, -f2);
                    e(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    e(canvas);
                    canvas.restore();
                }
            }
            f(canvas, paint, path, this.b.a, this.C, h());
        } else {
            paint = paint2;
        }
        if (n()) {
            if (this.g) {
                this.z = this.b.a.i(this.a);
                float[] fArr = this.C;
                if (fArr != null) {
                    if (this.D == null) {
                        this.D = new float[fArr.length];
                    }
                    float fK = k();
                    int i4 = 0;
                    while (true) {
                        float[] fArr2 = this.C;
                        if (i4 >= fArr2.length) {
                            break;
                        }
                        this.D[i4] = Math.max(BitmapDescriptorFactory.HUE_RED, fArr2[i4] - fK);
                        i4++;
                    }
                } else {
                    this.D = null;
                }
                r rVar = this.z;
                float[] fArr3 = this.D;
                float f3 = this.b.j;
                RectF rectFH = h();
                RectF rectF2 = this.l;
                rectF2.set(rectFH);
                float fK2 = k();
                rectF2.inset(fK2, fK2);
                this.s.a(rVar, fArr3, f3, rectF2, null, this.j);
                this.g = false;
            }
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        if (this.e.cardinality() > 0) {
            Log.w("j", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.b.q;
        Path path = this.i;
        com.google.android.material.shadow.a aVar = this.q;
        if (i != 0) {
            canvas.drawPath(path, aVar.a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            a0 a0Var = this.c[i2];
            int i3 = this.b.p;
            Matrix matrix = a0.b;
            a0Var.a(matrix, aVar, i3, canvas);
            this.d[i2].a(matrix, aVar, this.b.p, canvas);
        }
        if (this.x) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.b.q));
            int iJ = j();
            canvas.translate(-iSin, -iJ);
            canvas.drawPath(path, F);
            canvas.translate(iSin, iJ);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, r rVar, float[] fArr, RectF rectF) {
        float fC = c(rectF, rVar, fArr);
        if (fC < BitmapDescriptorFactory.HUE_RED) {
            canvas.drawPath(path, paint);
        } else {
            float f = fC * this.b.j;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    public void g(Canvas canvas) {
        r rVar = this.z;
        float[] fArr = this.D;
        RectF rectFH = h();
        RectF rectF = this.l;
        rectF.set(rectFH);
        float fK = k();
        rectF.inset(fK, fK);
        f(canvas, this.p, this.j, rVar, fArr, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.b.o == 2) {
            return;
        }
        RectF rectFH = h();
        if (rectFH.isEmpty()) {
            return;
        }
        float fC = c(rectFH, this.b.a, this.C);
        if (fC >= BitmapDescriptorFactory.HUE_RED) {
            outline.setRoundRect(getBounds(), fC * this.b.j);
            return;
        }
        boolean z = this.f;
        Path path = this.i;
        if (z) {
            b(rectFH, path);
            this.f = false;
        }
        androidx.compose.ui.platform.coreshims.b.G(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.b.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.m;
        region.set(bounds);
        RectF rectFH = h();
        Path path = this.i;
        b(rectFH, path);
        Region region2 = this.n;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        Rect bounds = getBounds();
        RectF rectF = this.k;
        rectF.set(bounds);
        return rectF;
    }

    public final float i() {
        float[] fArr = this.C;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFH = h();
        r rVar = this.b.a;
        t tVar = this.s;
        tVar.getClass();
        float fA = rVar.e.a(rectFH);
        r rVar2 = this.b.a;
        tVar.getClass();
        float fA2 = rVar2.h.a(rectFH) + fA;
        r rVar3 = this.b.a;
        tVar.getClass();
        float fA3 = fA2 - rVar3.g.a(rectFH);
        r rVar4 = this.b.a;
        tVar.getClass();
        return (fA3 - rVar4.f.a(rectFH)) / 2.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f = true;
        this.g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.b.f;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.b.getClass();
        ColorStateList colorStateList2 = this.b.e;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.b.d;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        i0 i0Var = this.b.b;
        return i0Var != null && i0Var.d();
    }

    public final int j() {
        return (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.b.q));
    }

    public final float k() {
        return n() ? this.p.getStrokeWidth() / 2.0f : BitmapDescriptorFactory.HUE_RED;
    }

    public final float l() {
        float[] fArr = this.C;
        return fArr != null ? fArr[3] : this.b.a.e.a(h());
    }

    public final float m() {
        float[] fArr = this.C;
        return fArr != null ? fArr[0] : this.b.a.f.a(h());
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.b = new h(this.b);
        return this;
    }

    public final boolean n() {
        Paint.Style style = this.b.r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.p.getStrokeWidth() > BitmapDescriptorFactory.HUE_RED;
    }

    public final void o(Context context) {
        this.b.c = new com.google.android.material.elevation.a(context);
        D();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f = true;
        this.g = true;
        super.onBoundsChange(rect);
        if (this.b.b != null && !rect.isEmpty()) {
            B(getState(), this.y);
        }
        this.y = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.x
    public boolean onStateChange(int[] iArr) {
        if (this.b.b != null) {
            B(iArr, false);
        }
        boolean z = A(iArr) || C();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final boolean p() {
        if (!this.b.a.g(h())) {
            float[] fArr = this.C;
            if (fArr != null) {
                if (fArr.length > 1) {
                    float f = fArr[0];
                    for (int i = 1; i < fArr.length; i++) {
                        if (fArr[i] != f) {
                            break;
                        }
                    }
                }
                if (this.b.a.f()) {
                }
            }
            return false;
        }
        return true;
    }

    public final void q(androidx.dynamicanimation.animation.g gVar) {
        if (this.A == gVar) {
            return;
        }
        this.A = gVar;
        int i = 0;
        while (true) {
            androidx.dynamicanimation.animation.f[] fVarArr = this.B;
            if (i >= fVarArr.length) {
                B(getState(), true);
                invalidateSelf();
                return;
            }
            if (fVarArr[i] == null) {
                fVarArr[i] = new androidx.dynamicanimation.animation.f(this, G[i]);
            }
            androidx.dynamicanimation.animation.f fVar = fVarArr[i];
            androidx.dynamicanimation.animation.g gVar2 = new androidx.dynamicanimation.animation.g();
            gVar2.a((float) gVar.b);
            double d = gVar.a;
            gVar2.b((float) (d * d));
            fVar.m = gVar2;
            i++;
        }
    }

    public final void r(float f) {
        h hVar = this.b;
        if (hVar.n != f) {
            hVar.n = f;
            D();
        }
    }

    public final void s(ColorStateList colorStateList) {
        h hVar = this.b;
        if (hVar.d != colorStateList) {
            hVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        h hVar = this.b;
        if (hVar.l != i) {
            hVar.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.getClass();
        super.invalidateSelf();
    }

    @Override // com.google.android.material.shape.c0
    public final void setShapeAppearanceModel(r rVar) {
        h hVar = this.b;
        hVar.a = rVar;
        hVar.b = null;
        this.C = null;
        this.D = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.b.f = colorStateList;
        C();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        h hVar = this.b;
        if (hVar.g != mode) {
            hVar.g = mode;
            C();
            super.invalidateSelf();
        }
    }

    public final void t(float f) {
        h hVar = this.b;
        if (hVar.j != f) {
            hVar.j = f;
            this.f = true;
            this.g = true;
            invalidateSelf();
        }
    }

    public final void u() {
        this.b.r = Paint.Style.FILL;
        super.invalidateSelf();
    }

    public final void v() {
        this.q.a(-12303292);
        this.b.getClass();
        super.invalidateSelf();
    }

    public final void w(int i) {
        h hVar = this.b;
        if (hVar.o != i) {
            hVar.o = i;
            super.invalidateSelf();
        }
    }

    public final void x(i0 i0Var) {
        h hVar = this.b;
        if (hVar.b != i0Var) {
            hVar.b = i0Var;
            B(getState(), true);
            invalidateSelf();
        }
    }

    public final void y(ColorStateList colorStateList) {
        h hVar = this.b;
        if (hVar.e != colorStateList) {
            hVar.e = colorStateList;
            onStateChange(getState());
        }
    }

    public final void z(float f) {
        this.b.k = f;
        invalidateSelf();
    }

    public j(r rVar) {
        this(new h(rVar));
    }

    public j() {
        this(new r());
    }

    public j(Context context, AttributeSet attributeSet, int i, int i2) {
        this(r.d(context, attributeSet, i, i2).a());
    }
}
