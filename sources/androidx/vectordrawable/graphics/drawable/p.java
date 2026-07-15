package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends g {
    public static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;
    public n b;
    public PorterDuffColorFilter c;
    public ColorFilter d;
    public boolean e;
    public boolean f;
    public final float[] g;
    public final Matrix h;
    public final Rect i;

    public p() {
        this.f = true;
        this.g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        n nVar = new n();
        nVar.c = null;
        nVar.d = j;
        nVar.b = new m();
        this.b = nVar;
    }

    public static p a(Resources resources, int i, Resources.Theme theme) {
        p pVar = new p();
        ThreadLocal threadLocal = androidx.core.content.res.j.a;
        pVar.a = resources.getDrawable(i, theme);
        new o(pVar.a.getConstantState());
        return pVar;
    }

    public final PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.c;
        }
        Matrix matrix = this.h;
        canvas.getMatrix(matrix);
        float[] fArr = this.g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != BitmapDescriptorFactory.HUE_RED || fAbs4 != BitmapDescriptorFactory.HUE_RED) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(APSEvent.EXCEPTION_LOG_SIZE, iWidth);
        int iMin2 = Math.min(APSEvent.EXCEPTION_LOG_SIZE, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), BitmapDescriptorFactory.HUE_RED);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        n nVar = this.b;
        Bitmap bitmap = nVar.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != nVar.f.getHeight()) {
            nVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            nVar.k = true;
        }
        boolean z = this.f;
        n nVar2 = this.b;
        if (!z) {
            nVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(nVar2.f);
            m mVar = nVar2.b;
            mVar.a(mVar.g, m.p, canvas2, iMin, iMin2);
        } else if (nVar2.k || nVar2.g != nVar2.c || nVar2.h != nVar2.d || nVar2.j != nVar2.e || nVar2.i != nVar2.b.getRootAlpha()) {
            n nVar3 = this.b;
            nVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(nVar3.f);
            m mVar2 = nVar3.b;
            mVar2.a(mVar2.g, m.p, canvas3, iMin, iMin2);
            n nVar4 = this.b;
            nVar4.g = nVar4.c;
            nVar4.h = nVar4.d;
            nVar4.i = nVar4.b.getRootAlpha();
            nVar4.j = nVar4.e;
            nVar4.k = false;
        }
        n nVar5 = this.b;
        if (nVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (nVar5.l == null) {
                Paint paint2 = new Paint();
                nVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            nVar5.l.setAlpha(nVar5.b.getRootAlpha());
            nVar5.l.setColorFilter(colorFilter);
            paint = nVar5.l;
        }
        canvas.drawBitmap(nVar5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getAlpha() : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getColorFilter() : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a != null) {
            return new o(this.a.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        n nVar = this.b;
        nVar.b = new m();
        TypedArray typedArrayJ = androidx.core.content.res.a.j(resources, theme, attributeSet, a.a);
        n nVar2 = this.b;
        m mVar = nVar2.b;
        int iF = androidx.core.content.res.a.f(typedArrayJ, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i5 = 3;
        if (iF == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (iF != 5) {
            if (iF != 9) {
                switch (iF) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        nVar2.d = mode;
        ColorStateList colorStateListD = androidx.core.content.res.a.d(typedArrayJ, xmlPullParser, theme);
        if (colorStateListD != null) {
            nVar2.c = colorStateListD;
        }
        boolean z = nVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayJ.getBoolean(5, z);
        }
        nVar2.e = z;
        float f = mVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayJ.getFloat(7, f);
        }
        mVar.j = f;
        float f2 = mVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayJ.getFloat(8, f2);
        }
        mVar.k = f2;
        if (mVar.j <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArrayJ.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArrayJ.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        mVar.h = typedArrayJ.getDimension(3, mVar.h);
        int i6 = 2;
        float dimension = typedArrayJ.getDimension(2, mVar.i);
        mVar.i = dimension;
        if (mVar.h <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArrayJ.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArrayJ.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = mVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayJ.getFloat(4, alpha);
        }
        mVar.setAlpha(alpha);
        String string = typedArrayJ.getString(0);
        if (string != null) {
            mVar.m = string;
            mVar.o.put(string, mVar);
        }
        typedArrayJ.recycle();
        nVar.a = getChangingConfigurations();
        int i7 = 1;
        nVar.k = true;
        n nVar3 = this.b;
        m mVar2 = nVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        j jVar = mVar2.g;
        androidx.collection.f fVar = mVar2.o;
        arrayDeque.push(jVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != i5)) {
            if (eventType == i6) {
                String name = xmlPullParser.getName();
                j jVar2 = (j) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    i iVar = new i();
                    iVar.e = BitmapDescriptorFactory.HUE_RED;
                    iVar.g = 1.0f;
                    iVar.h = 1.0f;
                    iVar.i = BitmapDescriptorFactory.HUE_RED;
                    iVar.j = 1.0f;
                    iVar.k = BitmapDescriptorFactory.HUE_RED;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    iVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    iVar.m = join;
                    iVar.n = 4.0f;
                    TypedArray typedArrayJ2 = androidx.core.content.res.a.j(resources, theme, attributeSet, a.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayJ2.getString(0);
                        if (string2 != null) {
                            iVar.b = string2;
                        }
                        String string3 = typedArrayJ2.getString(2);
                        if (string3 != null) {
                            iVar.a = com.microsoft.clarity.models.display.common.b.v(string3);
                        }
                        iVar.f = androidx.core.content.res.a.e(typedArrayJ2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = iVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayJ2.getFloat(12, f3);
                        }
                        iVar.h = f3;
                        int i8 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayJ2.getInt(8, -1) : -1;
                        iVar.l = i8 != 0 ? i8 != 1 ? i8 != 2 ? iVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i9 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayJ2.getInt(9, -1) : -1;
                        iVar.m = i9 != 0 ? i9 != 1 ? i9 != 2 ? iVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = iVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayJ2.getFloat(10, f4);
                        }
                        iVar.n = f4;
                        iVar.d = androidx.core.content.res.a.e(typedArrayJ2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = iVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayJ2.getFloat(11, f5);
                        }
                        iVar.g = f5;
                        float f6 = iVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayJ2.getFloat(4, f6);
                        }
                        iVar.e = f6;
                        float f7 = iVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayJ2.getFloat(6, f7);
                        }
                        iVar.j = f7;
                        float f8 = iVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayJ2.getFloat(7, f8);
                        }
                        iVar.k = f8;
                        float f9 = iVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayJ2.getFloat(5, f9);
                        }
                        iVar.i = f9;
                        int i10 = iVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i10 = typedArrayJ2.getInt(13, i10);
                        }
                        iVar.c = i10;
                    }
                    typedArrayJ2.recycle();
                    jVar2.b.add(iVar);
                    if (iVar.getPathName() != null) {
                        fVar.put(iVar.getPathName(), iVar);
                    }
                    nVar3.a = nVar3.a;
                    i4 = 1;
                    z2 = false;
                } else {
                    if ("clip-path".equals(name)) {
                        h hVar = new h();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayJ3 = androidx.core.content.res.a.j(resources, theme, attributeSet, a.d);
                            String string4 = typedArrayJ3.getString(0);
                            if (string4 != null) {
                                hVar.b = string4;
                            }
                            String string5 = typedArrayJ3.getString(1);
                            if (string5 != null) {
                                hVar.a = com.microsoft.clarity.models.display.common.b.v(string5);
                            }
                            hVar.c = !androidx.core.content.res.a.g(xmlPullParser, "fillType") ? 0 : typedArrayJ3.getInt(2, 0);
                            typedArrayJ3.recycle();
                        }
                        jVar2.b.add(hVar);
                        if (hVar.getPathName() != null) {
                            fVar.put(hVar.getPathName(), hVar);
                        }
                        nVar3.a = nVar3.a;
                    } else if ("group".equals(name)) {
                        j jVar3 = new j();
                        TypedArray typedArrayJ4 = androidx.core.content.res.a.j(resources, theme, attributeSet, a.b);
                        float f10 = jVar3.c;
                        if (androidx.core.content.res.a.g(xmlPullParser, "rotation")) {
                            f10 = typedArrayJ4.getFloat(5, f10);
                        }
                        jVar3.c = f10;
                        i4 = 1;
                        jVar3.d = typedArrayJ4.getFloat(1, jVar3.d);
                        jVar3.e = typedArrayJ4.getFloat(2, jVar3.e);
                        float f11 = jVar3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayJ4.getFloat(3, f11);
                        }
                        jVar3.f = f11;
                        float f12 = jVar3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayJ4.getFloat(4, f12);
                        }
                        jVar3.g = f12;
                        float f13 = jVar3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayJ4.getFloat(6, f13);
                        }
                        jVar3.h = f13;
                        float f14 = jVar3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayJ4.getFloat(7, f14);
                        }
                        jVar3.i = f14;
                        String string6 = typedArrayJ4.getString(0);
                        if (string6 != null) {
                            jVar3.k = string6;
                        }
                        jVar3.c();
                        typedArrayJ4.recycle();
                        jVar2.b.add(jVar3);
                        arrayDeque.push(jVar3);
                        if (jVar3.getGroupName() != null) {
                            fVar.put(jVar3.getGroupName(), jVar3);
                        }
                        nVar3.a = nVar3.a;
                    }
                    i4 = 1;
                }
                i3 = i4;
                i2 = 3;
            } else {
                i = depth;
                i2 = i5;
                i3 = 1;
                if (eventType == i2 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i5 = i2;
            i7 = i3;
            depth = i;
            i6 = 2;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.c = b(nVar.c, nVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.isAutoMirrored() : this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        n nVar = this.b;
        if (nVar == null) {
            return false;
        }
        m mVar = nVar.b;
        if (mVar.n == null) {
            mVar.n = Boolean.valueOf(mVar.g.a());
        }
        if (mVar.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.b.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.e && super.mutate() == this) {
            n nVar = this.b;
            n nVar2 = new n();
            nVar2.c = null;
            nVar2.d = j;
            if (nVar != null) {
                nVar2.a = nVar.a;
                m mVar = new m(nVar.b);
                nVar2.b = mVar;
                if (nVar.b.e != null) {
                    mVar.e = new Paint(nVar.b.e);
                }
                if (nVar.b.d != null) {
                    nVar2.b.d = new Paint(nVar.b.d);
                }
                nVar2.c = nVar.c;
                nVar2.d = nVar.d;
                nVar2.e = nVar.e;
            }
            this.b = nVar2;
            this.e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        n nVar = this.b;
        ColorStateList colorStateList = nVar.c;
        if (colorStateList == null || (mode = nVar.d) == null) {
            z = false;
        } else {
            this.c = b(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        m mVar = nVar.b;
        if (mVar.n == null) {
            mVar.n = Boolean.valueOf(mVar.g.a());
        }
        if (mVar.n.booleanValue()) {
            boolean zB = nVar.b.g.b(iArr);
            nVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.b.getRootAlpha() != i) {
            this.b.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        n nVar = this.b;
        if (nVar.c != colorStateList) {
            nVar.c = colorStateList;
            this.c = b(colorStateList, nVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        n nVar = this.b;
        if (nVar.d != mode) {
            nVar.d = mode;
            this.c = b(nVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public p(n nVar) {
        this.f = true;
        this.g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        this.b = nVar;
        this.c = b(nVar.c, nVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
