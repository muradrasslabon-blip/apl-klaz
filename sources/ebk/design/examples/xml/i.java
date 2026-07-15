package ebk.design.examples.xml;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ebay.kleinanzeigen.R;
import ebk.ui.buy_now.education.BuyNowEducationActivity;
import java.util.List;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends androidx.viewpager2.adapter.f {
    public final /* synthetic */ int j = 0;
    public final Object k;

    public i(BuyNowEducationActivity buyNowEducationActivity) {
        super(buyNowEducationActivity);
        this.k = w.h(new ebk.ui.buy_now.education.adapter.d(R.drawable.ka_buy_now_illustration_shipping, R.string.ka_buy_now_education_detail_1_title, R.string.ka_buy_now_education_detail_1_content), new ebk.ui.buy_now.education.adapter.d(R.drawable.ka_buy_now_illustration_payment, R.string.ka_buy_now_education_detail_2_title, R.string.ka_buy_now_education_detail_2_content), new ebk.ui.buy_now.education.adapter.d(R.drawable.ka_buy_now_illustration_tipp, R.string.ka_buy_now_education_detail_3_title, R.string.ka_buy_now_education_detail_3_content));
    }

    @Override // androidx.viewpager2.adapter.f
    public final Fragment c(int i) {
        switch (this.j) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putInt("numberOfItems", i + 1);
                m mVar = new m();
                mVar.setArguments(bundle);
                return mVar;
            default:
                if (i == 0) {
                    return new ebk.ui.buy_now.education.adapter.c();
                }
                ebk.ui.buy_now.education.adapter.d dVar = (ebk.ui.buy_now.education.adapter.d) ((List) this.k).get(i - 1);
                com.adyen.checkout.sessions.core.internal.data.model.j jVar = ebk.ui.buy_now.education.adapter.b.b;
                int i2 = dVar.a;
                int i3 = dVar.b;
                int i4 = dVar.c;
                jVar.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("illustrationResId", i2);
                bundle2.putInt("titleStringResId", i3);
                bundle2.putInt("contentStringResId", i4);
                ebk.ui.buy_now.education.adapter.b bVar = new ebk.ui.buy_now.education.adapter.b();
                bVar.setArguments(bundle2);
                return bVar;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final int getItemCount() {
        switch (this.j) {
            case 0:
                return 5;
            default:
                return 4;
        }
    }

    public i(h hVar) {
        super(hVar);
        FragmentManager childFragmentManager = hVar.getChildFragmentManager();
        childFragmentManager.getClass();
        this.k = childFragmentManager;
    }
}
