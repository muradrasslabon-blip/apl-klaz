package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.adapter.a0;
import androidx.compose.ui.platform.v2;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final d a;
    public final ArrayList b = new ArrayList();
    public androidx.core.graphics.d c;
    public androidx.core.graphics.d d;
    public int e;

    public f(ViewGroup viewGroup) {
        View childAt;
        androidx.core.graphics.d dVar = androidx.core.graphics.d.e;
        this.c = dVar;
        this.d = dVar;
        Drawable background = viewGroup.getBackground();
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        d dVar2 = new d(this, viewGroup.getContext(), viewGroup);
        this.a = dVar2;
        dVar2.setVisibility(8);
        dVar2.setWillNotDraw(true);
        ViewCompat.n0(dVar2, new a0(this, 20));
        ViewCompat.u0(dVar2, new e(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(dVar2, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new v2(viewGroup, dVar2, 2));
        }
    }
}
