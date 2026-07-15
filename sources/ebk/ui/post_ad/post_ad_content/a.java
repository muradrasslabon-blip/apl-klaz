package ebk.ui.post_ad.post_ad_content;

import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.List;
import kotlin.collections.w;
import kotlin.text.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final m a = new m("userName|location|phoneNumber|imprint");
    public static final m b = new m("attributeMap\\[(.*?)]");
    public static final List c = w.h("title", AdjustSociomantic.SCMDescription, AdjustSociomantic.SCMCategory, "media", AdjustSociomantic.SCMSalePrice, "shippingOptions", "userName", "userAddress", "location", "phoneNumber", "imprint", "leadGenerationPhoneNumber");
}
