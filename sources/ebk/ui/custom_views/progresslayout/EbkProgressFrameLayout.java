package ebk.ui.custom_views.progresslayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.transition.l0;
import com.ebay.kleinanzeigen.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.c0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EbkProgressFrameLayout extends FrameLayout {
    public final LayoutInflater a;
    public final Drawable b;
    public final ArrayList c;
    public RelativeLayout d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public b i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EbkProgressFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.getClass();
        this.a = layoutInflaterFrom;
        this.c = new ArrayList();
        this.i = b.CONTENT;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.ebay.kleinanzeigen.b.a);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, typedArrayObtainStyledAttributes.getResources().getDimensionPixelSize(R.dimen.ka_ebk_progress_layout_progress_bar_width));
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, typedArrayObtainStyledAttributes.getResources().getDimensionPixelSize(R.dimen.ka_ebk_progress_layout_progress_bar_height));
        Context context2 = getContext();
        context2.getClass();
        this.g = typedArrayObtainStyledAttributes.getColor(1, context2.getColor(R.color.kds_sema_color_primary));
        this.h = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.b = getBackground();
    }

    public final void a(boolean z) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            ((View) obj).getId();
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view != null) {
            if (view.getTag() == null || view.getTag() != b.LOADING) {
                this.c.add(view);
            }
        }
    }

    public final void b(b bVar) {
        c0 c0Var;
        this.i = bVar;
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        setBackground(this.b);
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            a(true);
            return;
        }
        if (i != 2) {
            l0.r();
            return;
        }
        a(false);
        RelativeLayout relativeLayout2 = this.d;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
            c0Var = c0.a;
        } else {
            c0Var = null;
        }
        if (c0Var == null) {
            com.adyen.checkout.card.databinding.a aVarA = com.adyen.checkout.card.databinding.a.a(this.a.inflate(R.layout.ka_layout_loading, (ViewGroup) null, false));
            RelativeLayout relativeLayout3 = (RelativeLayout) aVarA.b;
            relativeLayout3.setTag(b.LOADING);
            ProgressBar progressBar = (ProgressBar) aVarA.c;
            progressBar.getLayoutParams().width = this.e;
            progressBar.getLayoutParams().height = this.f;
            int i2 = Build.VERSION.SDK_INT;
            int i3 = this.g;
            if (i2 >= 29) {
                progressBar.getIndeterminateDrawable().setColorFilter(new BlendModeColorFilter(i3, BlendMode.SRC_IN));
            } else {
                progressBar.getIndeterminateDrawable().setColorFilter(i3, PorterDuff.Mode.SRC_IN);
            }
            progressBar.requestLayout();
            this.d = relativeLayout3;
            int i4 = this.h;
            if (i4 != 0) {
                setBackgroundColor(i4);
            }
            View view = this.d;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            addView(view, layoutParams);
        }
    }

    public b getCurrentState() {
        return this.i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EbkProgressFrameLayout(Context context) {
        this(context, null);
        context.getClass();
    }
}
