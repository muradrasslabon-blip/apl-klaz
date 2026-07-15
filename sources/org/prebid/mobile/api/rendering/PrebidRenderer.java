package org.prebid.mobile.api.rendering;

import java.util.EnumSet;
import org.prebid.mobile.api.data.AdFormat;
import org.prebid.mobile.api.rendering.pluginrenderer.PrebidMobilePluginRenderer;
import org.prebid.mobile.configuration.AdUnitConfiguration;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class PrebidRenderer implements PrebidMobilePluginRenderer {
    public final boolean a(AdUnitConfiguration adUnitConfiguration) {
        AdFormat adFormat = AdFormat.BANNER;
        EnumSet enumSet = adUnitConfiguration.A;
        EnumSet enumSet2 = adUnitConfiguration.A;
        return enumSet.contains(adFormat) || enumSet2.contains(AdFormat.INTERSTITIAL) || enumSet2.contains(AdFormat.NATIVE) || enumSet2.contains(AdFormat.VAST);
    }
}
