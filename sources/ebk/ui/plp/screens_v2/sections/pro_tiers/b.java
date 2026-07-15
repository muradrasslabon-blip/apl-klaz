package ebk.ui.plp.screens_v2.sections.pro_tiers;

import com.ebay.kleinanzeigen.R;
import ebk.data.entities.models.user_profile.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends d {
    @Override // ebk.ui.plp.screens_v2.sections.pro_tiers.d
    public final int titleRes(i iVar) {
        iVar.getClass();
        return iVar == i.PRO_TRIAL ? R.string.ka_plp_v2_pro_package_basic_desc_2_label : getTitleResId();
    }
}
