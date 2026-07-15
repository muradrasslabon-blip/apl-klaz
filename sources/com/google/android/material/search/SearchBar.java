package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.b0;
import com.google.android.material.shape.r;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends Toolbar {
    public final TextView d1;
    public final TextView e1;
    public final FrameLayout f1;
    public final int g1;
    public boolean h1;
    public final ColorStateList i1;
    public final boolean j1;
    public final boolean k1;
    public final com.adyen.checkout.sessions.core.internal.data.model.j l1;
    public final Drawable m1;
    public final boolean n1;
    public final boolean o1;
    public View p1;
    public final Integer q1;
    public Drawable r1;
    public int s1;
    public boolean t1;
    public final com.google.android.material.shape.j u1;
    public boolean v1;
    public int w1;
    public ActionMenuView x1;
    public ImageButton y1;
    public final a z1;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();
        public String c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readString();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.c);
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet, int i) {
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i, R.style.Widget_Material3_SearchBar), attributeSet, i);
        this.s1 = -1;
        this.z1 = new a(this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
                UjDApXYJO.a.i("SearchBar does not support title. Use hint or text instead.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                UjDApXYJO.a.i("SearchBar does not support subtitle. Use hint or text instead.");
                throw null;
            }
        }
        Drawable drawableZ = androidx.camera.core.c.z(context2, getDefaultNavigationIconResource());
        this.m1 = drawableZ;
        com.adyen.checkout.sessions.core.internal.data.model.j jVar = new com.adyen.checkout.sessions.core.internal.data.model.j(7);
        new LinkedHashSet();
        new LinkedHashSet();
        new LinkedHashSet();
        this.l1 = jVar;
        TypedArray typedArrayO = b0.o(context2, attributeSet, com.google.android.material.b.Z, i, R.style.Widget_Material3_SearchBar, new int[0]);
        r rVarA = r.d(context2, attributeSet, i, R.style.Widget_Material3_SearchBar).a();
        int color = typedArrayO.getColor(4, 0);
        this.g1 = color;
        this.i1 = coil3.network.g.C(context2, typedArrayO, 11);
        float dimension = typedArrayO.getDimension(7, BitmapDescriptorFactory.HUE_RED);
        this.k1 = typedArrayO.getBoolean(5, true);
        this.t1 = typedArrayO.getBoolean(6, true);
        boolean z = typedArrayO.getBoolean(9, false);
        this.o1 = typedArrayO.getBoolean(8, false);
        this.n1 = typedArrayO.getBoolean(16, true);
        if (typedArrayO.hasValue(12)) {
            this.q1 = Integer.valueOf(typedArrayO.getColor(12, -1));
        }
        int resourceId = typedArrayO.getResourceId(0, -1);
        String string = typedArrayO.getString(2);
        String string2 = typedArrayO.getString(3);
        float dimension2 = typedArrayO.getDimension(14, -1.0f);
        int color2 = typedArrayO.getColor(13, 0);
        this.v1 = typedArrayO.getBoolean(15, false);
        this.h1 = typedArrayO.getBoolean(10, false);
        this.w1 = typedArrayO.getDimensionPixelSize(1, -1);
        typedArrayO.recycle();
        if (!z) {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawableZ);
            setNavigationIconDecorative(true);
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.j1 = true;
        TextView textView = (TextView) findViewById(R.id.open_search_bar_text_view);
        this.d1 = textView;
        TextView textView2 = (TextView) findViewById(R.id.open_search_bar_placeholder_text_view);
        this.e1 = textView2;
        this.f1 = (FrameLayout) findViewById(R.id.open_search_bar_text_view_container);
        setElevation(dimension);
        if (resourceId != -1) {
            textView.setTextAppearance(resourceId);
            textView2.setTextAppearance(resourceId);
        }
        setText(string);
        setHint(string2);
        setTextCentered(this.v1);
        com.google.android.material.shape.j jVar2 = new com.google.android.material.shape.j(rVarA);
        this.u1 = jVar2;
        jVar2.o(getContext());
        this.u1.r(dimension);
        if (dimension2 >= BitmapDescriptorFactory.HUE_RED) {
            com.google.android.material.shape.j jVar3 = this.u1;
            jVar3.z(dimension2);
            jVar3.y(ColorStateList.valueOf(color2));
        }
        int iN = androidx.camera.core.impl.utils.r.N(R.attr.colorControlHighlight, this);
        this.u1.s(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iN);
        com.google.android.material.shape.j jVar4 = this.u1;
        setBackground(new RippleDrawable(colorStateListValueOf, jVar4, jVar4));
    }

    private AppBarLayout getAppBarLayoutParentIfExists() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof AppBarLayout) {
                return (AppBarLayout) parent;
            }
        }
        return null;
    }

    private void setNavigationIconDecorative(boolean z) {
        ImageButton imageButtonK = b0.k(this);
        if (imageButtonK == null) {
            return;
        }
        imageButtonK.setClickable(!z);
        imageButtonK.setFocusable(!z);
        Drawable background = imageButtonK.getBackground();
        if (background != null) {
            this.r1 = background;
        }
        imageButtonK.setBackgroundDrawable(z ? null : this.r1);
        y();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.j1 && this.p1 == null && !(view instanceof ActionMenuView)) {
            this.p1 = view;
            view.setAlpha(BitmapDescriptorFactory.HUE_RED);
        }
        super.addView(view, i, layoutParams);
    }

    public View getCenterView() {
        return this.p1;
    }

    public float getCompatElevation() {
        com.google.android.material.shape.j jVar = this.u1;
        return jVar != null ? jVar.b.n : getElevation();
    }

    public float getCornerSize() {
        return this.u1.l();
    }

    public int getDefaultMarginVerticalResource() {
        return R.dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.d1.getHint();
    }

    public int getMaxWidth() {
        return this.w1;
    }

    public int getMenuResId() {
        return this.s1;
    }

    public TextView getPlaceholderTextView() {
        return this.e1;
    }

    public int getStrokeColor() {
        return this.u1.b.e.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.u1.b.k;
    }

    public CharSequence getText() {
        return this.d1.getText();
    }

    public boolean getTextCentered() {
        return this.v1;
    }

    public TextView getTextView() {
        return this.d1;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i) {
        super.m(i);
        this.s1 = i;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.adyen.checkout.sessions.core.internal.ui.model.a.S(this, this.u1);
        if (this.k1 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i = marginLayoutParams.leftMargin;
            if (i == 0) {
                i = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i;
            int i2 = marginLayoutParams.topMargin;
            if (i2 == 0) {
                i2 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i2;
            int i3 = marginLayoutParams.rightMargin;
            if (i3 != 0) {
                dimensionPixelSize = i3;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i4 = marginLayoutParams.bottomMargin;
            if (i4 != 0) {
                dimensionPixelSize2 = i4;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        z();
        if (this.h1) {
            x();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists != null) {
            appBarLayoutParentIfExists.s.remove(this.z1);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.p1;
        if (view != null && view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
            int i5 = measuredWidth + measuredWidth2;
            int measuredHeight = view.getMeasuredHeight();
            int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
            int i6 = measuredHeight + measuredHeight2;
            if (getLayoutDirection() == 1) {
                view.layout(getMeasuredWidth() - i5, measuredHeight2, getMeasuredWidth() - measuredWidth2, i6);
            } else {
                view.layout(measuredWidth2, measuredHeight2, i5, i6);
            }
        }
        y();
        TextView textView = this.d1;
        if (textView == null || !this.v1) {
            return;
        }
        int measuredWidth3 = getMeasuredWidth() / 2;
        FrameLayout frameLayout = this.f1;
        int measuredWidth4 = measuredWidth3 - (frameLayout.getMeasuredWidth() / 2);
        int measuredWidth5 = frameLayout.getMeasuredWidth() + measuredWidth4;
        int measuredHeight3 = (getMeasuredHeight() / 2) - (frameLayout.getMeasuredHeight() / 2);
        int measuredHeight4 = frameLayout.getMeasuredHeight() + measuredHeight3;
        boolean z2 = getLayoutDirection() == 1;
        if (this.x1 == null) {
            this.x1 = b0.h(this);
        }
        View view2 = this.x1;
        if (this.y1 == null) {
            this.y1 = b0.k(this);
        }
        ImageButton imageButton = this.y1;
        int measuredWidth6 = (frameLayout.getMeasuredWidth() / 2) - (textView.getMeasuredWidth() / 2);
        int measuredWidth7 = textView.getMeasuredWidth() + measuredWidth6;
        int i7 = measuredWidth6 + measuredWidth4;
        int i8 = measuredWidth7 + measuredWidth4;
        View view3 = z2 ? view2 : imageButton;
        if (z2) {
            view2 = imageButton;
        }
        int iMax = view3 != null ? Math.max(view3.getRight() - i7, 0) : 0;
        int i9 = i7 + iMax;
        int i10 = i8 + iMax;
        int iMax2 = view2 != null ? Math.max(i10 - view2.getLeft(), 0) : 0;
        int i11 = i9 - iMax2;
        int i12 = i10 - iMax2;
        int iMax3 = ((iMax - iMax2) + Math.max(Math.max(getPaddingLeft() - i11, getContentInsetLeft() - i11), 0)) - Math.max(Math.max(i12 - (getMeasuredWidth() - getPaddingRight()), i12 - (getMeasuredWidth() - getContentInsetRight())), 0);
        frameLayout.layout(measuredWidth4 + iMax3, measuredHeight3, measuredWidth5 + iMax3, measuredHeight4);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.w1;
        if (i3 >= 0 && i3 < View.MeasureSpec.getSize(i)) {
            i = View.MeasureSpec.makeMeasureSpec(this.w1, View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
        View view = this.p1;
        if (view != null) {
            view.measure(i, i2);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a);
        setText(savedState.c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.c = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(View view) {
        View view2 = this.p1;
        if (view2 != null) {
            removeView(view2);
            this.p1 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.t1 = z;
        z();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        com.google.android.material.shape.j jVar = this.u1;
        if (jVar != null) {
            jVar.r(f);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.d1.setHint(charSequence);
    }

    public void setLiftOnScroll(boolean z) {
        this.h1 = z;
        if (z) {
            x();
            return;
        }
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists != null) {
            appBarLayoutParentIfExists.s.remove(this.z1);
        }
    }

    public void setMaxWidth(int i) {
        if (this.w1 != i) {
            this.w1 = i;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        int iN;
        if (this.n1 && drawable != null) {
            Integer num = this.q1;
            if (num != null) {
                iN = num.intValue();
            } else {
                iN = androidx.camera.core.impl.utils.r.N(drawable == this.m1 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface, this);
            }
            drawable = drawable.mutate();
            drawable.setTint(iN);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.o1) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        this.l1.getClass();
    }

    public void setPlaceholderText(String str) {
        this.e1.setText(str);
    }

    public void setStrokeColor(int i) {
        if (getStrokeColor() != i) {
            this.u1.y(ColorStateList.valueOf(i));
        }
    }

    public void setStrokeWidth(float f) {
        if (getStrokeWidth() != f) {
            this.u1.z(f);
        }
    }

    public void setText(CharSequence charSequence) {
        this.d1.setText(charSequence);
        this.e1.setText(charSequence);
    }

    public void setTextCentered(boolean z) {
        this.v1 = z;
        TextView textView = this.d1;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (z) {
            layoutParams.gravity = 1;
            textView.setGravity(1);
        } else {
            layoutParams.gravity = 0;
            textView.setGravity(0);
        }
        textView.setLayoutParams(layoutParams);
        this.e1.setLayoutParams(layoutParams);
    }

    public final void x() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists == null || this.i1 == null) {
            return;
        }
        appBarLayoutParentIfExists.s.add(this.z1);
    }

    public final void y() {
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        boolean z = getLayoutDirection() == 1;
        ImageButton imageButtonK = b0.k(this);
        int width = (imageButtonK == null || !imageButtonK.isClickable()) ? 0 : z ? getWidth() - imageButtonK.getLeft() : imageButtonK.getRight();
        ActionMenuView actionMenuViewH = b0.h(this);
        int right = actionMenuViewH != null ? z ? actionMenuViewH.getRight() : getWidth() - actionMenuViewH.getLeft() : 0;
        float f = -(z ? right : width);
        if (!z) {
            width = right;
        }
        setHandwritingBoundsOffsets(f, BitmapDescriptorFactory.HUE_RED, -width, BitmapDescriptorFactory.HUE_RED);
    }

    public final void z() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.t1) {
                if (layoutParams.a == 0) {
                    layoutParams.a = 53;
                }
            } else if (layoutParams.a == 53) {
                layoutParams.a = 0;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        public boolean g;

        public ScrollingViewBehavior() {
            this.g = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.h(coordinatorLayout, view, view2);
            if (!this.g && (view2 instanceof AppBarLayout)) {
                this.g = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(BitmapDescriptorFactory.HUE_RED);
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.g = false;
        }
    }

    public void setHint(int i) {
        this.d1.setHint(i);
    }

    public void setText(int i) {
        this.d1.setText(i);
        this.e1.setText(i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    public SearchBar(Context context) {
        this(context, null);
    }
}
