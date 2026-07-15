package com.google.android.material.navigationrail;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.braze.models.r;
import ebk.design.android.bottom_sheet.transition.BottomSheetResizeTransition;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ a(int i, View view) {
        this.a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        View view = this.b;
        switch (i) {
            case 0:
                view.setTranslationX((1.0f - valueAnimator.getAnimatedFraction()) * (-30.0f));
                break;
            default:
                int i2 = BottomSheetResizeTransition.c;
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            r.c("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        } else {
                            layoutParams.height = iIntValue;
                            view.setLayoutParams(layoutParams);
                        }
                    }
                }
                break;
        }
    }
}
