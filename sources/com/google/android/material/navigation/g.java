package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.BaselineLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends FrameLayout implements j {
    public static final int[] p1 = {R.attr.state_checked};
    public static final e q1 = new e();
    public static final f r1 = new f();
    public BaselineLayout A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public ColorStateList G;
    public boolean H;
    public androidx.appcompat.view.menu.r I;
    public ColorStateList J;
    public Drawable K;
    public Drawable L;
    public ValueAnimator N;
    public e V;
    public float W;
    public boolean Y0;
    public int Z0;
    public boolean a;
    public int a1;
    public ColorStateList b;
    public int b1;
    public Drawable c;
    public int c1;
    public int d;
    public boolean d1;
    public int e;
    public int e1;
    public int f;
    public int f1;
    public int g;
    public com.google.android.material.badge.a g1;
    public float h;
    public int h1;
    public float i;
    public int i1;
    public float j;
    public int j1;
    public float k;
    public boolean k1;
    public float l;
    public boolean l1;
    public float m;
    public boolean m1;
    public int n;
    public boolean n1;
    public boolean o;
    public Rect o1;
    public final LinearLayout p;
    public final LinearLayout q;
    public final View r;
    public final FrameLayout s;
    public final ImageView t;
    public final BaselineLayout u;
    public final TextView v;
    public final TextView w;
    public final BaselineLayout x;
    public final TextView y;
    public final TextView z;

    public g(Context context) {
        super(context);
        this.a = false;
        this.B = -1;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.H = false;
        this.V = q1;
        this.W = BitmapDescriptorFactory.HUE_RED;
        this.Y0 = false;
        this.Z0 = 0;
        this.a1 = 0;
        this.b1 = -2;
        this.c1 = 0;
        this.d1 = false;
        this.e1 = 0;
        this.f1 = 0;
        this.i1 = 0;
        this.j1 = 49;
        this.k1 = false;
        this.l1 = false;
        this.m1 = false;
        this.n1 = false;
        this.o1 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.p = (LinearLayout) findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_content_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_inner_content_container);
        this.q = linearLayout;
        this.r = findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_active_indicator_view);
        this.s = (FrameLayout) findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_icon_container);
        this.t = (ImageView) findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_icon_view);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_labels_group);
        this.u = baselineLayout;
        TextView textView = (TextView) findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_small_label_view);
        this.v = textView;
        TextView textView2 = (TextView) findViewById(com.ebay.kleinanzeigen.R.id.navigation_bar_item_large_label_view);
        this.w = textView2;
        float dimension = getResources().getDimension(com.ebay.kleinanzeigen.R.dimen.default_navigation_text_size);
        float dimension2 = getResources().getDimension(com.ebay.kleinanzeigen.R.dimen.default_navigation_active_text_size);
        BaselineLayout baselineLayout2 = new BaselineLayout(getContext());
        this.x = baselineLayout2;
        baselineLayout2.setVisibility(8);
        this.x.setDuplicateParentStateEnabled(true);
        this.x.setMeasurePaddingFromBaseline(this.m1);
        TextView textView3 = new TextView(getContext());
        this.y = textView3;
        textView3.setMaxLines(1);
        TextView textView4 = this.y;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.y.setDuplicateParentStateEnabled(true);
        this.y.setIncludeFontPadding(false);
        this.y.setGravity(16);
        this.y.setTextSize(dimension);
        TextView textView5 = new TextView(getContext());
        this.z = textView5;
        textView5.setMaxLines(1);
        this.z.setEllipsize(truncateAt);
        this.z.setDuplicateParentStateEnabled(true);
        this.z.setVisibility(4);
        this.z.setIncludeFontPadding(false);
        this.z.setGravity(16);
        this.z.setTextSize(dimension2);
        this.x.addView(this.y);
        this.x.addView(this.z);
        this.A = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.e = baselineLayout.getPaddingBottom();
        this.f = 0;
        this.g = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.y.setImportantForAccessibility(2);
        this.z.setImportantForAccessibility(2);
        setFocusable(true);
        a();
        this.c1 = getResources().getDimensionPixelSize(com.ebay.kleinanzeigen.R.dimen.m3_navigation_item_expanded_active_indicator_height_default);
        linearLayout.addOnLayoutChangeListener(new androidx.camera.view.k(this, 4));
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof g) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconWidth() {
        com.google.android.material.badge.a aVar = this.g1;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.g1.e.b.w.intValue();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.s.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.t.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void i(int i, int i2, int i3, View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
        layoutParams.gravity = i3;
        view.setLayoutParams(layoutParams);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    public final void a() {
        float textSize = this.v.getTextSize();
        float textSize2 = this.w.getTextSize();
        this.h = textSize - textSize2;
        this.i = (textSize2 * 1.0f) / textSize;
        this.j = (textSize * 1.0f) / textSize2;
        float textSize3 = this.y.getTextSize();
        float textSize4 = this.z.getTextSize();
        this.k = textSize3 - textSize4;
        this.l = (textSize4 * 1.0f) / textSize3;
        this.m = (textSize3 * 1.0f) / textSize4;
    }

    public final void b() {
        Drawable rippleDrawable = this.c;
        RippleDrawable rippleDrawable2 = null;
        boolean z = true;
        if (this.b != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.Y0 && getActiveIndicatorDrawable() != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(com.google.android.material.ripple.a.c(this.b), null, activeIndicatorDrawable);
                z = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(com.google.android.material.ripple.a.a(this.b), null, null);
            }
        }
        FrameLayout frameLayout = this.s;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setForeground(rippleDrawable2);
        setBackground(rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    @Override // androidx.appcompat.view.menu.c0
    public final void c(androidx.appcompat.view.menu.r rVar) {
        this.I = rVar;
        setCheckable(rVar.isCheckable());
        setChecked(rVar.isChecked());
        setEnabled(rVar.isEnabled());
        setIcon(rVar.getIcon());
        setTitle(rVar.e);
        setId(rVar.a);
        if (!TextUtils.isEmpty(rVar.q)) {
            setContentDescription(rVar.q);
        }
        androidx.camera.core.impl.utils.executor.g.r0(this, !TextUtils.isEmpty(rVar.r) ? rVar.r : rVar.e);
        l();
        this.a = true;
    }

    public final void d(float f, float f2) {
        e eVar = this.V;
        eVar.getClass();
        float fA = com.google.android.material.animation.a.a(0.4f, 1.0f, f);
        View view = this.r;
        view.setScaleX(fA);
        view.setScaleY(eVar.a(f));
        view.setAlpha(com.google.android.material.animation.a.b(BitmapDescriptorFactory.HUE_RED, 1.0f, f2 == BitmapDescriptorFactory.HUE_RED ? 0.8f : 0.0f, f2 == BitmapDescriptorFactory.HUE_RED ? 1.0f : 0.2f, f));
        this.W = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Y0) {
            this.s.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        int i = this.t.getLayoutParams().width > 0 ? this.g : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.x.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i : 0;
        }
    }

    public final void f(TextView textView, TextView textView2, float f, float f2) {
        i(this.h1 == 0 ? (int) (this.d + f2) : 0, 0, this.j1, this.p);
        int i = this.h1;
        i(i == 0 ? 0 : this.o1.top, i == 0 ? 0 : this.o1.bottom, i == 0 ? 17 : 8388627, this.q);
        int i2 = this.e;
        BaselineLayout baselineLayout = this.u;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), i2);
        this.A.setVisibility(0);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        textView.setVisibility(0);
        textView2.setScaleX(f);
        textView2.setScaleY(f);
        textView2.setVisibility(4);
    }

    public final void g() {
        int i = this.d;
        i(i, i, this.h1 == 0 ? 17 : this.j1, this.p);
        i(0, 0, 17, this.q);
        BaselineLayout baselineLayout = this.u;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), 0);
        this.A.setVisibility(8);
    }

    public Drawable getActiveIndicatorDrawable() {
        return this.r.getBackground();
    }

    public com.google.android.material.badge.a getBadge() {
        return this.g1;
    }

    public BaselineLayout getExpandedLabelGroup() {
        return this.x;
    }

    public int getItemBackgroundResId() {
        return com.ebay.kleinanzeigen.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.c0
    public androidx.appcompat.view.menu.r getItemData() {
        return this.I;
    }

    public int getItemDefaultMarginResId() {
        return com.ebay.kleinanzeigen.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.B;
    }

    public BaselineLayout getLabelGroup() {
        return this.u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        LinearLayout linearLayout = this.p;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        return linearLayout.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        if (this.h1 == 1) {
            LinearLayout linearLayout = this.q;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            return linearLayout.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        BaselineLayout baselineLayout = this.u;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), baselineLayout.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.widget.TextView r4, int r5) {
        /*
            r3 = this;
            boolean r3 = r3.n1
            if (r3 == 0) goto L8
            r4.setTextAppearance(r5)
            return
        L8:
            r4.setTextAppearance(r5)
            android.content.Context r3 = r4.getContext()
            r0 = 0
            if (r5 != 0) goto L13
            goto L27
        L13:
            int[] r1 = androidx.appcompat.a.z
            android.content.res.TypedArray r5 = r3.obtainStyledAttributes(r5, r1)
            android.util.TypedValue r1 = new android.util.TypedValue
            r1.<init>()
            boolean r2 = r5.getValue(r0, r1)
            r5.recycle()
            if (r2 != 0) goto L29
        L27:
            r3 = r0
            goto L52
        L29:
            int r5 = r1.getComplexUnit()
            int r1 = r1.data
            r2 = 2
            if (r5 != r2) goto L46
            float r5 = android.util.TypedValue.complexToFloat(r1)
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r5 = r5 * r3
            int r3 = java.lang.Math.round(r5)
            goto L52
        L46:
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = android.util.TypedValue.complexToDimensionPixelSize(r1, r3)
        L52:
            if (r3 == 0) goto L58
            float r3 = (float) r3
            r4.setTextSize(r0, r3)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.g.h(android.widget.TextView, int):void");
    }

    public final void j(int i) {
        if (i > 0 || getVisibility() != 0) {
            int iMin = Math.min(this.Z0, i - (this.e1 * 2));
            int iMax = this.a1;
            if (this.h1 == 1) {
                int measuredWidth = i - (this.f1 * 2);
                int i2 = this.b1;
                if (i2 != -1) {
                    measuredWidth = i2 == -2 ? this.p.getMeasuredWidth() : Math.min(i2, measuredWidth);
                }
                iMin = measuredWidth;
                iMax = Math.max(this.c1, this.q.getMeasuredHeight());
            }
            View view = this.r;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (this.d1 && this.n == 2) {
                iMax = iMin;
            }
            layoutParams.height = iMax;
            layoutParams.width = Math.max(0, iMin);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void k(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(coil3.network.g.M(textView.getContext(), i));
        ColorStateList colorStateList = this.G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.w;
        textView2.setTypeface(textView2.getTypeface(), this.H ? 1 : 0);
        TextView textView3 = this.z;
        textView3.setTypeface(textView3.getTypeface(), this.H ? 1 : 0);
    }

    public final void l() {
        androidx.appcompat.view.menu.r rVar = this.I;
        if (rVar != null) {
            setVisibility((!rVar.isVisible() || (!this.k1 && this.l1)) ? 8 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        androidx.appcompat.view.menu.r rVar = this.I;
        if (rVar != null && rVar.isCheckable() && this.I.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, p1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.badge.a aVar = this.g1;
        if (aVar != null && aVar.isVisible()) {
            androidx.appcompat.view.menu.r rVar = this.I;
            CharSequence charSequence = rVar.e;
            if (!TextUtils.isEmpty(rVar.q)) {
                charSequence = this.I.q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.g1.d()));
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatC1 = AccessibilityNodeInfoCompat.c1(accessibilityNodeInfo);
        accessibilityNodeInfoCompatC1.m0(androidx.core.view.accessibility.e.a(0, 1, getItemVisiblePosition(), false, isSelected(), 1));
        if (isSelected()) {
            accessibilityNodeInfoCompatC1.k0(false);
            accessibilityNodeInfoCompatC1.Z(AccessibilityNodeInfoCompat.AccessibilityActionCompat.i);
        }
        accessibilityNodeInfoCompatC1.L0(getResources().getString(com.ebay.kleinanzeigen.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new androidx.core.provider.a(this, i, 4));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        this.r.setBackground(drawable);
        b();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.Y0 = z;
        b();
        this.r.setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i) {
        this.c1 = i;
        j(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(int i) {
        this.f1 = i;
        if (this.h1 == 1) {
            setPadding(i, 0, i, 0);
        }
        j(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(Rect rect) {
        this.o1 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i) {
        this.b1 = i;
        j(getWidth());
    }

    public void setActiveIndicatorHeight(int i) {
        this.a1 = i;
        j(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.f != i) {
            this.f = i;
            ((LinearLayout.LayoutParams) this.u.getLayoutParams()).topMargin = i;
            BaselineLayout baselineLayout = this.x;
            if (baselineLayout.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
                if (getLayoutDirection() == 1) {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.e1 = i;
        j(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.d1 = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.Z0 = i;
        j(getWidth());
    }

    public void setBadge(com.google.android.material.badge.a aVar) {
        com.google.android.material.badge.a aVar2 = this.g1;
        if (aVar2 == aVar) {
            return;
        }
        ImageView imageView = this.t;
        if (aVar2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            if (this.g1 != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.a aVar3 = this.g1;
                if (aVar3 != null) {
                    if (aVar3.e() != null) {
                        aVar3.e().setForeground(null);
                    } else {
                        imageView.getOverlay().remove(aVar3);
                    }
                }
                this.g1 = null;
            }
        }
        this.g1 = aVar;
        int i = this.i1;
        com.google.android.material.badge.b bVar = aVar.e;
        if (bVar.l != i) {
            bVar.l = i;
            aVar.l();
        }
        if (imageView == null || this.g1 == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        com.google.android.material.badge.a aVar4 = this.g1;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar4.setBounds(rect);
        aVar4.k(imageView, null);
        if (aVar4.e() != null) {
            aVar4.e().setForeground(aVar4);
        } else {
            imageView.getOverlay().add(aVar4);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.w;
        setLabelPivots(textView);
        TextView textView2 = this.v;
        setLabelPivots(textView2);
        TextView textView3 = this.z;
        setLabelPivots(textView3);
        TextView textView4 = this.y;
        setLabelPivots(textView4);
        float f = z ? 1.0f : 0.0f;
        if (this.Y0 && this.a && isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.W, f);
            this.N = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new d(this, f));
            this.N.setInterpolator(androidx.versionedparcelable.a.j0(getContext(), com.ebay.kleinanzeigen.R.attr.motionEasingEmphasizedInterpolator, com.google.android.material.animation.a.b));
            this.N.setDuration(androidx.versionedparcelable.a.i0(getContext(), com.ebay.kleinanzeigen.R.attr.motionDurationLong2, getResources().getInteger(com.ebay.kleinanzeigen.R.integer.material_motion_duration_long_1)));
            this.N.start();
        } else {
            d(f, f);
        }
        float f2 = this.h;
        float f3 = this.i;
        float f4 = this.j;
        if (this.h1 == 1) {
            f2 = this.k;
            f3 = this.l;
            f4 = this.m;
            textView = textView3;
            textView2 = textView4;
        }
        int i = this.n;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        g();
                    }
                } else if (z) {
                    f(textView, textView2, f3, f2);
                } else {
                    f(textView2, textView, f4, BitmapDescriptorFactory.HUE_RED);
                }
            } else if (z) {
                f(textView, textView2, f3, BitmapDescriptorFactory.HUE_RED);
            } else {
                g();
            }
        } else if (this.o) {
            if (z) {
                f(textView, textView2, f3, BitmapDescriptorFactory.HUE_RED);
            } else {
                g();
            }
        } else if (z) {
            f(textView, textView2, f3, f2);
        } else {
            f(textView2, textView, f4, BitmapDescriptorFactory.HUE_RED);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.v.setEnabled(z);
        this.w.setEnabled(z);
        this.y.setEnabled(z);
        this.z.setEnabled(z);
        this.t.setEnabled(z);
    }

    @Override // com.google.android.material.navigation.j
    public void setExpanded(boolean z) {
        this.k1 = z;
        l();
    }

    public void setHorizontalTextAppearanceActive(int i) {
        this.E = i;
        if (i == 0) {
            i = this.C;
        }
        k(this.z, i);
    }

    public void setHorizontalTextAppearanceInactive(int i) {
        this.F = i;
        if (i == 0) {
            i = this.D;
        }
        TextView textView = this.y;
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(coil3.network.g.M(textView.getContext(), i));
        ColorStateList colorStateList = this.G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.K) {
            return;
        }
        this.K = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.L = drawable;
            ColorStateList colorStateList = this.J;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.t.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        if (this.g != i) {
            this.g = i;
            e();
            requestLayout();
        }
    }

    public void setIconSize(int i) {
        ImageView imageView = this.t;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
        e();
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.J = colorStateList;
        if (this.I == null || (drawable = this.L) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.L.invalidateSelf();
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.c = drawable;
        b();
    }

    public void setItemGravity(int i) {
        this.j1 = i;
        requestLayout();
    }

    public void setItemIconGravity(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.h1 != i) {
            this.h1 = i;
            this.i1 = 0;
            BaselineLayout baselineLayout = this.u;
            this.A = baselineLayout;
            BaselineLayout baselineLayout2 = this.x;
            LinearLayout linearLayout = this.q;
            int i8 = 8;
            if (i == 1) {
                if (baselineLayout2.getParent() == null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    linearLayout.addView(baselineLayout2, layoutParams);
                    e();
                }
                Rect rect = this.o1;
                int i9 = rect.left;
                int i10 = rect.right;
                int i11 = rect.top;
                i2 = rect.bottom;
                this.i1 = 1;
                int i12 = this.f1;
                this.A = baselineLayout2;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i12;
                i7 = 0;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 8;
                i8 = 0;
            }
            baselineLayout.setVisibility(i8);
            baselineLayout2.setVisibility(i7);
            ((FrameLayout.LayoutParams) this.p.getLayoutParams()).gravity = this.j1;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.leftMargin = i4;
            layoutParams2.rightMargin = i5;
            layoutParams2.topMargin = i6;
            layoutParams2.bottomMargin = i2;
            setPadding(i3, 0, i3, 0);
            j(getWidth());
            b();
        }
    }

    public void setItemPaddingBottom(int i) {
        if (this.e != i) {
            this.e = i;
            androidx.appcompat.view.menu.r rVar = this.I;
            if (rVar != null) {
                setChecked(rVar.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.d != i) {
            this.d = i;
            androidx.appcompat.view.menu.r rVar = this.I;
            if (rVar != null) {
                setChecked(rVar.isChecked());
            }
        }
    }

    public void setItemPosition(int i) {
        this.B = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.b = colorStateList;
        b();
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.n1 = z;
        setTextAppearanceActive(this.C);
        setTextAppearanceInactive(this.D);
        setHorizontalTextAppearanceActive(this.E);
        setHorizontalTextAppearanceInactive(this.F);
    }

    public void setLabelMaxLines(int i) {
        TextView textView = this.v;
        textView.setMaxLines(i);
        TextView textView2 = this.w;
        textView2.setMaxLines(i);
        this.y.setMaxLines(i);
        this.z.setMaxLines(i);
        if (Build.VERSION.SDK_INT > 34) {
            textView.setGravity(17);
            textView2.setGravity(17);
        } else if (i > 1) {
            textView.setEllipsize(null);
            textView2.setEllipsize(null);
            textView.setGravity(17);
            textView2.setGravity(17);
        } else {
            textView.setGravity(16);
            textView2.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.n != i) {
            this.n = i;
            if (this.d1 && i == 2) {
                this.V = r1;
            } else {
                this.V = q1;
            }
            j(getWidth());
            androidx.appcompat.view.menu.r rVar = this.I;
            if (rVar != null) {
                setChecked(rVar.isChecked());
            }
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.m1 = z;
        this.u.setMeasurePaddingFromBaseline(z);
        this.v.setIncludeFontPadding(z);
        this.w.setIncludeFontPadding(z);
        this.x.setMeasurePaddingFromBaseline(z);
        this.y.setIncludeFontPadding(z);
        this.z.setIncludeFontPadding(z);
        requestLayout();
    }

    @Override // com.google.android.material.navigation.j
    public void setOnlyShowWhenExpanded(boolean z) {
        this.l1 = z;
        l();
    }

    public void setShifting(boolean z) {
        if (this.o != z) {
            this.o = z;
            androidx.appcompat.view.menu.r rVar = this.I;
            if (rVar != null) {
                setChecked(rVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        this.C = i;
        k(this.w, i);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        this.H = z;
        setTextAppearanceActive(this.C);
        setHorizontalTextAppearanceActive(this.E);
        TextView textView = this.w;
        textView.setTypeface(textView.getTypeface(), this.H ? 1 : 0);
        TextView textView2 = this.z;
        textView2.setTypeface(textView2.getTypeface(), this.H ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        this.D = i;
        TextView textView = this.v;
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(coil3.network.g.M(textView.getContext(), i));
        ColorStateList colorStateList = this.G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.G = colorStateList;
        if (colorStateList != null) {
            this.v.setTextColor(colorStateList);
            this.w.setTextColor(colorStateList);
            this.y.setTextColor(colorStateList);
            this.z.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.v.setText(charSequence);
        this.w.setText(charSequence);
        this.y.setText(charSequence);
        this.z.setText(charSequence);
        androidx.appcompat.view.menu.r rVar = this.I;
        if (rVar == null || TextUtils.isEmpty(rVar.q)) {
            setContentDescription(charSequence);
        }
        androidx.appcompat.view.menu.r rVar2 = this.I;
        if (rVar2 != null && !TextUtils.isEmpty(rVar2.r)) {
            charSequence = this.I.r;
        }
        androidx.camera.core.impl.utils.executor.g.r0(this, charSequence);
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }

    public void setShortcut(boolean z, char c) {
    }
}
