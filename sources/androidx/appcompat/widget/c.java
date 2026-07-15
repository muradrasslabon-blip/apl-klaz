package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.transition.Transition;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 7:
                ((com.google.android.material.floatingactionbutton.a) obj).d();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 1:
                ((Transition) obj).m();
                animator.removeListener(this);
                break;
            case 2:
                androidx.vectordrawable.graphics.drawable.f fVar = (androidx.vectordrawable.graphics.drawable.f) obj;
                ArrayList arrayList = new ArrayList(fVar.e);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((com.google.android.material.progressindicator.c) arrayList.get(i2)).a(fVar);
                }
                break;
            case 3:
                ((Toolbar) obj).setVisibility(8);
                break;
            case 4:
                ((HideBottomViewOnScrollBehavior) obj).l = null;
                break;
            case 5:
                ((HideViewOnScrollBehavior) obj).l = null;
                break;
            case 6:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                bottomSheetBehavior.O(5);
                WeakReference weakReference = bottomSheetBehavior.c1;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.c1.get()).requestLayout();
                    break;
                }
                break;
            case 7:
                ((com.google.android.material.floatingactionbutton.a) obj).e();
                break;
            case 8:
            case 11:
            default:
                super.onAnimationEnd(animator);
                break;
            case 9:
                com.google.android.material.motion.f fVar2 = (com.google.android.material.motion.f) obj;
                fVar2.b.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                fVar2.c(BitmapDescriptorFactory.HUE_RED);
                break;
            case 10:
                View view = (View) obj;
                if (view != null) {
                    view.setVisibility(0);
                }
                break;
            case 12:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.p.get()).requestLayout();
                    break;
                }
                break;
            case 13:
                com.google.android.material.textfield.k kVar = (com.google.android.material.textfield.k) obj;
                kVar.p();
                kVar.r.start();
                break;
            case 14:
                ((ExpandableTransformationBehavior) obj).b = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 8:
                super.onAnimationRepeat(animator);
                com.google.android.material.loadingindicator.a aVar = (com.google.android.material.loadingindicator.a) obj;
                androidx.dynamicanimation.animation.f fVar = aVar.e;
                int i2 = aVar.a + 1;
                aVar.a = i2;
                fVar.a(i2);
                break;
            case 11:
                super.onAnimationRepeat(animator);
                com.google.android.material.progressindicator.s sVar = (com.google.android.material.progressindicator.s) obj;
                sVar.f = (sVar.f + 1) % sVar.e.e.length;
                sVar.g = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 2:
                androidx.vectordrawable.graphics.drawable.f fVar = (androidx.vectordrawable.graphics.drawable.f) obj;
                ArrayList arrayList = new ArrayList(fVar.e);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((com.google.android.material.progressindicator.c) arrayList.get(i2)).b(fVar);
                }
                break;
            case 7:
                ((com.google.android.material.floatingactionbutton.a) obj).f(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
