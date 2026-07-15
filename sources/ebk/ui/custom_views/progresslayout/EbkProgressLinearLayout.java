package ebk.ui.custom_views.progresslayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ebay.kleinanzeigen.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EbkProgressLinearLayout extends LinearLayout {
    public final ArrayList a;
    public final b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EbkProgressLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).getClass();
        this.a = new ArrayList();
        this.b = b.CONTENT;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.ebay.kleinanzeigen.b.a);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(3, typedArrayObtainStyledAttributes.getResources().getDimensionPixelSize(R.dimen.ka_ebk_progress_layout_progress_bar_width));
        typedArrayObtainStyledAttributes.getDimensionPixelSize(2, typedArrayObtainStyledAttributes.getResources().getDimensionPixelSize(R.dimen.ka_ebk_progress_layout_progress_bar_height));
        Context context2 = getContext();
        context2.getClass();
        typedArrayObtainStyledAttributes.getColor(1, context2.getColor(R.color.kds_sema_color_primary));
        typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        getBackground();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view != null) {
            if (view.getTag() == null || view.getTag() != b.LOADING) {
                this.a.add(view);
            }
        }
    }

    public b getCurrentState() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EbkProgressLinearLayout(Context context) {
        this(context, null);
        context.getClass();
    }
}
