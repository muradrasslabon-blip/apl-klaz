package me.relex.circleindicator;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class BaseCircleIndicator extends LinearLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public Animator f;
    public Animator g;
    public Animator h;
    public Animator i;
    public int j;

    public BaseCircleIndicator(Context context) {
        super(context);
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.j = -1;
        d(context, null);
    }

    public void a(int i) {
        View childAt;
        if (this.j == i) {
            return;
        }
        if (this.g.isRunning()) {
            this.g.end();
            this.g.cancel();
        }
        if (this.f.isRunning()) {
            this.f.end();
            this.f.cancel();
        }
        int i2 = this.j;
        if (i2 >= 0 && (childAt = getChildAt(i2)) != null) {
            childAt.setBackgroundResource(this.e);
            this.g.setTarget(childAt);
            this.g.start();
        }
        View childAt2 = getChildAt(i);
        if (childAt2 != null) {
            childAt2.setBackgroundResource(this.d);
            this.f.setTarget(childAt2);
            this.f.start();
        }
        this.j = i;
    }

    public final Animator b(com.google.android.exoplayer2.text.ssa.b bVar) {
        if (bVar.e != 0) {
            return AnimatorInflater.loadAnimator(getContext(), bVar.e);
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), bVar.d);
        animatorLoadAnimator.setInterpolator(new androidx.customview.widget.c(2));
        return animatorLoadAnimator;
    }

    public void c(int i, int i2) {
        if (this.h.isRunning()) {
            this.h.end();
            this.h.cancel();
        }
        if (this.i.isRunning()) {
            this.i.end();
            this.i.cancel();
        }
        int childCount = getChildCount();
        if (i < childCount) {
            removeViews(i, childCount - i);
        } else if (i > childCount) {
            int i3 = i - childCount;
            int orientation = getOrientation();
            for (int i4 = 0; i4 < i3; i4++) {
                View view = new View(getContext());
                LinearLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.width = this.b;
                layoutParamsGenerateDefaultLayoutParams.height = this.c;
                int i5 = this.a;
                if (orientation == 0) {
                    layoutParamsGenerateDefaultLayoutParams.leftMargin = i5;
                    layoutParamsGenerateDefaultLayoutParams.rightMargin = i5;
                } else {
                    layoutParamsGenerateDefaultLayoutParams.topMargin = i5;
                    layoutParamsGenerateDefaultLayoutParams.bottomMargin = i5;
                }
                addView(view, layoutParamsGenerateDefaultLayoutParams);
            }
        }
        for (int i6 = 0; i6 < i; i6++) {
            View childAt = getChildAt(i6);
            if (i2 == i6) {
                childAt.setBackgroundResource(this.d);
                this.h.setTarget(childAt);
                this.h.start();
                this.h.end();
            } else {
                childAt.setBackgroundResource(this.e);
                this.i.setTarget(childAt);
                this.i.start();
                this.i.end();
            }
        }
        this.j = i2;
    }

    public final void d(Context context, AttributeSet attributeSet) {
        com.google.android.exoplayer2.text.ssa.b bVar = new com.google.android.exoplayer2.text.ssa.b();
        bVar.a = -1;
        bVar.b = -1;
        bVar.c = -1;
        bVar.d = R.animator.scale_with_alpha;
        bVar.e = 0;
        int i = R.drawable.white_radius;
        bVar.f = R.drawable.white_radius;
        bVar.h = 0;
        bVar.i = 17;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.a);
            bVar.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
            bVar.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            bVar.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            bVar.d = typedArrayObtainStyledAttributes.getResourceId(0, R.animator.scale_with_alpha);
            bVar.e = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.white_radius);
            bVar.f = resourceId;
            bVar.g = typedArrayObtainStyledAttributes.getResourceId(3, resourceId);
            bVar.h = typedArrayObtainStyledAttributes.getInt(7, -1);
            bVar.i = typedArrayObtainStyledAttributes.getInt(4, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
        int iApplyDimension = (int) (TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics()) + 0.5f);
        int i2 = bVar.a;
        if (i2 < 0) {
            i2 = iApplyDimension;
        }
        this.b = i2;
        int i3 = bVar.b;
        if (i3 < 0) {
            i3 = iApplyDimension;
        }
        this.c = i3;
        int i4 = bVar.c;
        if (i4 >= 0) {
            iApplyDimension = i4;
        }
        this.a = iApplyDimension;
        this.f = AnimatorInflater.loadAnimator(getContext(), bVar.d);
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), bVar.d);
        this.h = animatorLoadAnimator;
        animatorLoadAnimator.setDuration(0L);
        this.g = b(bVar);
        Animator animatorB = b(bVar);
        this.i = animatorB;
        animatorB.setDuration(0L);
        int i5 = bVar.f;
        if (i5 != 0) {
            i = i5;
        }
        this.d = i;
        int i6 = bVar.g;
        if (i6 != 0) {
            i5 = i6;
        }
        this.e = i5;
        setOrientation(bVar.h == 1 ? 1 : 0);
        int i7 = bVar.i;
        setGravity(i7 >= 0 ? i7 : 17);
        if (isInEditMode()) {
            c(3, 1);
        }
    }

    public BaseCircleIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.j = -1;
        d(context, attributeSet);
    }

    public BaseCircleIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.j = -1;
        d(context, attributeSet);
    }

    public void setIndicatorCreatedListener(a aVar) {
    }
}
