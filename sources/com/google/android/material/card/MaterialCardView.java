package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.camera.core.impl.utils.r;
import androidx.cardview.widget.CardView;
import coil3.network.g;
import com.google.android.material.internal.b0;
import com.google.android.material.shape.c0;
import com.google.android.material.shape.j;
import com.google.android.material.shape.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends CardView implements Checkable, c0 {
    public static final int[] k = {R.attr.state_checkable};
    public static final int[] l = {R.attr.state_checked};
    public static final int[] m = {com.ebay.kleinanzeigen.R.attr.state_dragged};
    public final c g;
    public final boolean h;
    public boolean i;
    public boolean j;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i, com.ebay.kleinanzeigen.R.style.Widget_MaterialComponents_CardView), attributeSet, i);
        this.i = false;
        this.j = false;
        this.h = true;
        TypedArray typedArrayO = b0.o(getContext(), attributeSet, com.google.android.material.b.H, i, com.ebay.kleinanzeigen.R.style.Widget_MaterialComponents_CardView, new int[0]);
        c cVar = new c(this, attributeSet, i);
        this.g = cVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        j jVar = cVar.c;
        jVar.s(cardBackgroundColor);
        cVar.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.l();
        MaterialCardView materialCardView = cVar.a;
        ColorStateList colorStateListC = g.C(materialCardView.getContext(), typedArrayO, 11);
        cVar.n = colorStateListC;
        if (colorStateListC == null) {
            cVar.n = ColorStateList.valueOf(-1);
        }
        cVar.h = typedArrayO.getDimensionPixelSize(12, 0);
        boolean z = typedArrayO.getBoolean(0, false);
        cVar.s = z;
        materialCardView.setLongClickable(z);
        cVar.l = g.C(materialCardView.getContext(), typedArrayO, 6);
        cVar.g(g.F(materialCardView.getContext(), typedArrayO, 2));
        cVar.f = typedArrayO.getDimensionPixelSize(5, 0);
        cVar.e = typedArrayO.getDimensionPixelSize(4, 0);
        cVar.g = typedArrayO.getInteger(3, 8388661);
        ColorStateList colorStateListC2 = g.C(materialCardView.getContext(), typedArrayO, 7);
        cVar.k = colorStateListC2;
        if (colorStateListC2 == null) {
            cVar.k = ColorStateList.valueOf(r.N(com.ebay.kleinanzeigen.R.attr.colorControlHighlight, materialCardView));
        }
        ColorStateList colorStateListC3 = g.C(materialCardView.getContext(), typedArrayO, 1);
        colorStateListC3 = colorStateListC3 == null ? ColorStateList.valueOf(0) : colorStateListC3;
        j jVar2 = cVar.d;
        jVar2.s(colorStateListC3);
        RippleDrawable rippleDrawable = cVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(cVar.k);
        }
        jVar.r(materialCardView.getCardElevation());
        float f = cVar.h;
        ColorStateList colorStateList = cVar.n;
        jVar2.z(f);
        jVar2.y(colorStateList);
        materialCardView.setBackgroundInternal(cVar.d(jVar));
        Drawable drawableC = cVar.j() ? cVar.c() : jVar2;
        cVar.i = drawableC;
        materialCardView.setForeground(cVar.d(drawableC));
        typedArrayO.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.g.c.getBounds());
        return rectF;
    }

    public final void c() {
        c cVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (cVar = this.g).o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i = bounds.bottom;
        cVar.o.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
        cVar.o.setBounds(bounds.left, bounds.top, bounds.right, i);
    }

    public final void d(int i, int i2, int i3, int i4) {
        super.setContentPadding(i, i2, i3, i4);
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.g.c.b.d;
    }

    public ColorStateList getCardForegroundColor() {
        return this.g.d.b.d;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.g.j;
    }

    public int getCheckedIconGravity() {
        return this.g.g;
    }

    public int getCheckedIconMargin() {
        return this.g.e;
    }

    public int getCheckedIconSize() {
        return this.g.f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.g.l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.g.b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.g.b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.g.b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.g.b.top;
    }

    public float getProgress() {
        return this.g.c.b.j;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.g.c.l();
    }

    public ColorStateList getRippleColor() {
        return this.g.k;
    }

    public com.google.android.material.shape.r getShapeAppearanceModel() {
        return this.g.m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.g.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.g.n;
    }

    public int getStrokeWidth() {
        return this.g.h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c cVar = this.g;
        cVar.k();
        com.adyen.checkout.sessions.core.internal.ui.model.a.S(this, cVar.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        c cVar = this.g;
        if (cVar != null && cVar.s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, k);
        }
        if (this.i) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        if (this.j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, m);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.i);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        c cVar = this.g;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.i);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.g.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.h) {
            c cVar = this.g;
            if (!cVar.r) {
                cVar.r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.g.c.s(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        c cVar = this.g;
        cVar.c.r(cVar.a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        j jVar = this.g.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        jVar.s(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.g.s = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.i != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.g.g(drawable);
    }

    public void setCheckedIconGravity(int i) {
        c cVar = this.g;
        if (cVar.g != i) {
            cVar.g = i;
            MaterialCardView materialCardView = cVar.a;
            cVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i) {
        this.g.e = i;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.g.e = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(int i) {
        this.g.g(androidx.camera.core.c.z(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.g.f = i;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.g.f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c cVar = this.g;
        cVar.l = colorStateList;
        Drawable drawable = cVar.j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        c cVar = this.g;
        if (cVar != null) {
            cVar.k();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i, int i2, int i3, int i4) {
        c cVar = this.g;
        cVar.b.set(i, i2, i3, i4);
        cVar.l();
    }

    public void setDragged(boolean z) {
        if (this.j != z) {
            this.j = z;
            refreshDrawableState();
            c();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.g.m();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        c cVar = this.g;
        cVar.m();
        cVar.l();
    }

    public void setProgress(float f) {
        c cVar = this.g;
        cVar.c.t(f);
        j jVar = cVar.d;
        if (jVar != null) {
            jVar.t(f);
        }
        j jVar2 = cVar.q;
        if (jVar2 != null) {
            jVar2.t(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        c cVar = this.g;
        p pVarH = cVar.m.h();
        pVarH.c(f);
        cVar.h(pVarH.a());
        cVar.i.invalidateSelf();
        if (cVar.i() || (cVar.a.getPreventCornerOverlap() && !cVar.c.p())) {
            cVar.l();
        }
        if (cVar.i()) {
            cVar.m();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c cVar = this.g;
        cVar.k = colorStateList;
        RippleDrawable rippleDrawable = cVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        ColorStateList colorStateListQ = androidx.compose.ui.platform.coreshims.b.q(getContext(), i);
        c cVar = this.g;
        cVar.k = colorStateListQ;
        RippleDrawable rippleDrawable = cVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListQ);
        }
    }

    @Override // com.google.android.material.shape.c0
    public void setShapeAppearanceModel(com.google.android.material.shape.r rVar) {
        setClipToOutline(rVar.g(getBoundsAsRectF()));
        this.g.h(rVar);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c cVar = this.g;
        if (cVar.n != colorStateList) {
            cVar.n = colorStateList;
            j jVar = cVar.d;
            jVar.z(cVar.h);
            jVar.y(colorStateList);
        }
        invalidate();
    }

    public void setStrokeWidth(int i) {
        c cVar = this.g;
        if (i != cVar.h) {
            cVar.h = i;
            j jVar = cVar.d;
            ColorStateList colorStateList = cVar.n;
            jVar.z(i);
            jVar.y(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        c cVar = this.g;
        cVar.m();
        cVar.l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        c cVar = this.g;
        if (cVar != null && cVar.s && isEnabled()) {
            this.i = !this.i;
            refreshDrawableState();
            c();
            cVar.f(this.i, true);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.g.c.s(colorStateList);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setOnCheckedChangeListener(a aVar) {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.ebay.kleinanzeigen.R.attr.materialCardViewStyle);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }
}
