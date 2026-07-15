package ebk.ui.post_ad.custom_views.date_picker.mapper;

import com.ebay.kleinanzeigen.R;
import ebk.ui.post_ad.custom_views.date_picker.state.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final ebk.util.resource.a a;

    public a(ebk.util.resource.a aVar) {
        this.a = aVar;
    }

    public final b a(ebk.ui.post_ad.custom_views.date_picker.state.a aVar) {
        aVar.getClass();
        String str = aVar.a;
        ebk.util.resource.a aVar2 = this.a;
        return new b(str, aVar2.f(R.string.ka_gbl_cancel), aVar2.f(R.string.ka_gbl_done), aVar.b, aVar.c, aVar.d, aVar.e, aVar.f);
    }
}
