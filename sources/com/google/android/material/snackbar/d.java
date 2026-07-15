package com.google.android.material.snackbar;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.Log;
import android.view.ViewGroup;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ d(g gVar, int i) {
        this.a = i;
        this.b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        g gVar = this.b;
        int i2 = 2;
        int i3 = 1;
        switch (i) {
            case 0:
                f fVar = gVar.i;
                if (fVar != null) {
                    int iHeight = b0.j(gVar.h).height();
                    int[] iArr = new int[2];
                    fVar.getLocationInWindow(iArr);
                    int height = (iHeight - (fVar.getHeight() + iArr[1])) + ((int) fVar.getTranslationY());
                    int i4 = gVar.p;
                    if (height < i4) {
                        ViewGroup.LayoutParams layoutParams = fVar.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(g.z, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        } else {
                            int i5 = gVar.p;
                            gVar.q = i5;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i5 - height) + marginLayoutParams.bottomMargin;
                            fVar.requestLayout();
                        }
                    } else {
                        gVar.q = i4;
                    }
                }
                break;
            case 1:
                gVar.c();
                break;
            default:
                f fVar2 = gVar.i;
                if (fVar2 != null) {
                    int i6 = 0;
                    if (fVar2.getParent() != null) {
                        fVar2.setVisibility(0);
                    }
                    if (fVar2.getAnimationMode() != 1) {
                        int height2 = fVar2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = fVar2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        fVar2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(gVar.e);
                        valueAnimator.setDuration(gVar.c);
                        valueAnimator.addListener(new a(gVar, i3));
                        valueAnimator.addUpdateListener(new b(gVar, i2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(gVar.d);
                        valueAnimatorOfFloat.addUpdateListener(new b(gVar, i6));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(gVar.f);
                        valueAnimatorOfFloat2.addUpdateListener(new b(gVar, i3));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(gVar.a);
                        animatorSet.addListener(new a(gVar, 3));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
