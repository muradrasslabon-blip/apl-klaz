package ebk.ui.custom_views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.adjust.sdk.e0;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class EbkSwipeRefreshLayout extends SwipeRefreshLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EbkSwipeRefreshLayout(Context context) {
        super(context);
        context.getClass();
        setColorSchemeResources(R.color.kds_sema_color_secondary, R.color.kds_sema_color_critical, R.color.kds_sema_color_accent);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout
    public void setRefreshing(boolean z) {
        post(new e0(this, z, 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EbkSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setColorSchemeResources(R.color.kds_sema_color_secondary, R.color.kds_sema_color_critical, R.color.kds_sema_color_accent);
    }
}
