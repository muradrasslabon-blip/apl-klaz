package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.braze.l1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class PhotoView extends AppCompatImageView {
    public final m d;
    public ImageView.ScaleType e;

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new m(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.e;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.e = null;
        }
    }

    public m getAttacher() {
        return this.d;
    }

    public RectF getDisplayRect() {
        m mVar = this.d;
        mVar.b();
        Matrix matrixC = mVar.c();
        RectF rectF = mVar.n;
        if (mVar.h.getDrawable() == null) {
            return null;
        }
        rectF.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, r4.getIntrinsicWidth(), r4.getIntrinsicHeight());
        matrixC.mapRect(rectF);
        return rectF;
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.d.l;
    }

    public float getMaximumScale() {
        return this.d.e;
    }

    public float getMediumScale() {
        return this.d.d;
    }

    public float getMinimumScale() {
        return this.d.c;
    }

    public float getScale() {
        return this.d.d();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.d.v;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.d.f = z;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.d.f();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m mVar = this.d;
        if (mVar != null) {
            mVar.f();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        m mVar = this.d;
        if (mVar != null) {
            mVar.f();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m mVar = this.d;
        if (mVar != null) {
            mVar.f();
        }
    }

    public void setMaximumScale(float f) {
        m mVar = this.d;
        coil3.svg.internal.a.w(mVar.c, mVar.d, f);
        mVar.e = f;
    }

    public void setMediumScale(float f) {
        m mVar = this.d;
        coil3.svg.internal.a.w(mVar.c, f, mVar.e);
        mVar.d = f;
    }

    public void setMinimumScale(float f) {
        m mVar = this.d;
        coil3.svg.internal.a.w(f, mVar.d, mVar.e);
        mVar.c = f;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.d.p = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.d.i.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.d.q = onLongClickListener;
    }

    public void setOnMatrixChangeListener(c cVar) {
        this.d.getClass();
    }

    public void setOnOutsidePhotoTapListener(d dVar) {
        this.d.getClass();
    }

    public void setOnPhotoTapListener(e eVar) {
        this.d.getClass();
    }

    public void setOnScaleChangeListener(f fVar) {
        this.d.getClass();
    }

    public void setOnSingleFlingListener(g gVar) {
        this.d.getClass();
    }

    public void setOnViewDragListener(h hVar) {
        this.d.getClass();
    }

    public void setOnViewTapListener(i iVar) {
        this.d.getClass();
    }

    public void setRotationBy(float f) {
        m mVar = this.d;
        mVar.m.postRotate(f % 360.0f);
        mVar.a();
    }

    public void setRotationTo(float f) {
        m mVar = this.d;
        mVar.m.setRotate(f % 360.0f);
        mVar.a();
    }

    public void setScale(float f) {
        m mVar = this.d;
        PhotoView photoView = mVar.h;
        mVar.e(f, photoView.getRight() / 2, photoView.getBottom() / 2, false);
    }

    public void setScaleLevels(float f, float f2, float f3) {
        m mVar = this.d;
        mVar.getClass();
        coil3.svg.internal.a.w(f, f2, f3);
        mVar.c = f;
        mVar.d = f2;
        mVar.e = f3;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        m mVar = this.d;
        if (mVar == null) {
            this.e = scaleType;
            return;
        }
        mVar.getClass();
        if (scaleType == null) {
            return;
        }
        if (n.a[scaleType.ordinal()] == 1) {
            l1.a("Matrix scale type is not supported");
        } else if (scaleType != mVar.v) {
            mVar.v = scaleType;
            mVar.f();
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.d.b = i;
    }

    public void setZoomable(boolean z) {
        m mVar = this.d;
        mVar.u = z;
        mVar.f();
    }

    public void setScale(float f, float f2, float f3, boolean z) {
        this.d.e(f, f2, f3, z);
    }

    public void setScale(float f, boolean z) {
        m mVar = this.d;
        PhotoView photoView = mVar.h;
        mVar.e(f, photoView.getRight() / 2, photoView.getBottom() / 2, z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context) {
        this(context, null);
    }
}
