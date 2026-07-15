package androidx.appcompat.view.menu;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends FrameLayout implements androidx.appcompat.view.a {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public t(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // androidx.appcompat.view.a
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // androidx.appcompat.view.a
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
