package org.prebid.mobile.api.data;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AdUnitFormat {
    private static final /* synthetic */ AdUnitFormat[] $VALUES;
    public static final AdUnitFormat BANNER;
    public static final AdUnitFormat VIDEO;

    static {
        AdUnitFormat adUnitFormat = new AdUnitFormat("BANNER", 0);
        BANNER = adUnitFormat;
        AdUnitFormat adUnitFormat2 = new AdUnitFormat("VIDEO", 1);
        VIDEO = adUnitFormat2;
        $VALUES = new AdUnitFormat[]{adUnitFormat, adUnitFormat2};
    }

    public static AdUnitFormat valueOf(String str) {
        return (AdUnitFormat) Enum.valueOf(AdUnitFormat.class, str);
    }

    public static AdUnitFormat[] values() {
        return (AdUnitFormat[]) $VALUES.clone();
    }
}
