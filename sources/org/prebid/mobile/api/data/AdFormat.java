package org.prebid.mobile.api.data;

import com.braze.models.r;
import java.util.EnumSet;
import java.util.Iterator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class AdFormat {
    private static final /* synthetic */ AdFormat[] $VALUES;
    public static final AdFormat BANNER;
    public static final AdFormat INTERSTITIAL;
    public static final AdFormat NATIVE;
    public static final AdFormat VAST;

    static {
        AdFormat adFormat = new AdFormat("BANNER", 0);
        BANNER = adFormat;
        AdFormat adFormat2 = new AdFormat("INTERSTITIAL", 1);
        INTERSTITIAL = adFormat2;
        AdFormat adFormat3 = new AdFormat("NATIVE", 2);
        NATIVE = adFormat3;
        AdFormat adFormat4 = new AdFormat("VAST", 3);
        VAST = adFormat4;
        $VALUES = new AdFormat[]{adFormat, adFormat2, adFormat3, adFormat4};
    }

    public static EnumSet a(EnumSet enumSet, boolean z) {
        if (enumSet.isEmpty()) {
            r.c("List of ad unit formats must contain at least one item.");
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(AdFormat.class);
        Iterator it = enumSet.iterator();
        while (it.hasNext()) {
            AdUnitFormat adUnitFormat = (AdUnitFormat) it.next();
            if (adUnitFormat == AdUnitFormat.BANNER) {
                if (z) {
                    enumSetNoneOf.add(INTERSTITIAL);
                } else {
                    enumSetNoneOf.add(BANNER);
                }
            }
            if (adUnitFormat == AdUnitFormat.VIDEO) {
                enumSetNoneOf.add(VAST);
            }
        }
        return enumSetNoneOf;
    }

    public static AdFormat valueOf(String str) {
        return (AdFormat) Enum.valueOf(AdFormat.class, str);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) $VALUES.clone();
    }
}
