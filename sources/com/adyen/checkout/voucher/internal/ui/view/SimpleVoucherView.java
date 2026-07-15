package com.adyen.checkout.voucher.internal.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.camera2.adapter.n0;
import androidx.lifecycle.x;
import com.adyen.checkout.ui.core.internal.ui.k;
import com.braze.models.r;
import com.ebay.kleinanzeigen.R;
import com.google.common.util.concurrent.f0;
import kotlinx.coroutines.flow.o;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class SimpleVoucherView extends LinearLayout implements k {
    public static final /* synthetic */ int d = 0;
    public final com.adyen.checkout.voucher.databinding.b a;
    public Context b;
    public com.adyen.checkout.voucher.internal.ui.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVoucherView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.simple_voucher_view, this);
        int i2 = R.id.imageView_logo;
        ImageView imageView = (ImageView) ebk.ui.base.compose.e.v(R.id.imageView_logo, this);
        if (imageView != null) {
            i2 = R.id.textView_description;
            TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.textView_description, this);
            if (textView != null) {
                i2 = R.id.textView_download;
                TextView textView2 = (TextView) ebk.ui.base.compose.e.v(R.id.textView_download, this);
                if (textView2 != null) {
                    this.a = new com.adyen.checkout.voucher.databinding.b(this, imageView, textView, textView2);
                    setOrientation(1);
                    int dimension = (int) getResources().getDimension(R.dimen.standard_margin);
                    setPadding(dimension, dimension, dimension, dimension);
                    return;
                }
            }
        }
        r.c("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.k
    public final void a(com.adyen.checkout.components.core.internal.ui.b bVar, x xVar, Context context) {
        if (!(bVar instanceof com.adyen.checkout.voucher.internal.ui.a)) {
            com.google.gson.internal.b.n("Unsupported delegate type");
            return;
        }
        com.adyen.checkout.voucher.internal.ui.a aVar = (com.adyen.checkout.voucher.internal.ui.a) bVar;
        this.c = aVar;
        this.b = context;
        com.adyen.checkout.voucher.databinding.b bVar2 = this.a;
        f0.K(bVar2.d, R.style.AdyenCheckout_Voucher_DownloadTextAppearance, context, false);
        o.y(new kotlinx.coroutines.flow.x(aVar.g, new n0(this, null, 29), 3), xVar);
        bVar2.d.setOnClickListener(new com.adyen.checkout.card.internal.ui.view.c(5, bVar, this));
    }

    public final com.adyen.checkout.voucher.databinding.b getBinding() {
        return this.a;
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.k
    public final void e() {
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.k
    public View getView() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleVoucherView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ SimpleVoucherView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleVoucherView(Context context) {
        this(context, null, 6, 0);
        context.getClass();
    }
}
