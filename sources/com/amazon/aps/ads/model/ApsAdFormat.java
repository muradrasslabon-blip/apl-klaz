package com.amazon.aps.ads.model;

import io.ktor.http.g0;
import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsAdFormat {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ApsAdFormat[] $VALUES;
    public static final ApsAdFormat BANNER = new ApsAdFormat("BANNER", 0);
    public static final ApsAdFormat MREC = new ApsAdFormat("MREC", 1);
    public static final ApsAdFormat LEADERBOARD = new ApsAdFormat("LEADERBOARD", 2);
    public static final ApsAdFormat BANNER_SMART = new ApsAdFormat("BANNER_SMART", 3);
    public static final ApsAdFormat INTERSTITIAL = new ApsAdFormat("INTERSTITIAL", 4);
    public static final ApsAdFormat REWARDED_VIDEO = new ApsAdFormat("REWARDED_VIDEO", 5);
    public static final ApsAdFormat INSTREAM_VIDEO = new ApsAdFormat("INSTREAM_VIDEO", 6);

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApsAdFormat.values().length];
            try {
                iArr[ApsAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApsAdFormat.BANNER_SMART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApsAdFormat.MREC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ApsAdFormat.LEADERBOARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ ApsAdFormat[] $values() {
        return new ApsAdFormat[]{BANNER, MREC, LEADERBOARD, BANNER_SMART, INTERSTITIAL, REWARDED_VIDEO, INSTREAM_VIDEO};
    }

    static {
        ApsAdFormat[] apsAdFormatArr$values = $values();
        $VALUES = apsAdFormatArr$values;
        $ENTRIES = g0.d(apsAdFormatArr$values);
    }

    private ApsAdFormat(String str, int i) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static ApsAdFormat valueOf(String str) {
        return (ApsAdFormat) Enum.valueOf(ApsAdFormat.class, str);
    }

    public static ApsAdFormat[] values() {
        return (ApsAdFormat[]) $VALUES.clone();
    }

    public final boolean isBanner() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4;
    }
}
