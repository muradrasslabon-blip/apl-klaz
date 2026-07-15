package androidx.viewpager2.widget;

import android.R;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends kotlin.math.a {
    public final com.adyen.checkout.components.core.internal.data.api.b b = new com.adyen.checkout.components.core.internal.data.api.b(this, false);
    public final com.adyen.checkout.components.core.internal.provider.b c = new com.adyen.checkout.components.core.internal.provider.b(this);
    public e d;
    public final /* synthetic */ ViewPager2 e;

    public j(ViewPager2 viewPager2) {
        this.e = viewPager2;
    }

    public final void l0() {
        int itemCount;
        ViewPager2 viewPager2 = this.e;
        int i = R.id.accessibilityActionPageLeft;
        ViewCompat.Y(viewPager2, R.id.accessibilityActionPageLeft);
        ViewCompat.Y(viewPager2, R.id.accessibilityActionPageRight);
        ViewCompat.Y(viewPager2, R.id.accessibilityActionPageUp);
        ViewCompat.Y(viewPager2, R.id.accessibilityActionPageDown);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.r) {
            return;
        }
        int orientation = viewPager2.getOrientation();
        com.adyen.checkout.components.core.internal.provider.b bVar = this.c;
        com.adyen.checkout.components.core.internal.data.api.b bVar2 = this.b;
        if (orientation != 0) {
            if (viewPager2.d < itemCount - 1) {
                ViewCompat.a0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, (CharSequence) null), null, bVar2);
            }
            if (viewPager2.d > 0) {
                ViewCompat.a0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, (CharSequence) null), null, bVar);
                return;
            }
            return;
        }
        boolean z = viewPager2.g.b.getLayoutDirection() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.d < itemCount - 1) {
            ViewCompat.a0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, (CharSequence) null), null, bVar2);
        }
        if (viewPager2.d > 0) {
            ViewCompat.a0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, (CharSequence) null), null, bVar);
        }
    }
}
