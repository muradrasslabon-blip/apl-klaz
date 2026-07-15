package ebk.ui.post_ad.tracking;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    private final String trackingLabel;
    private final int value;
    public static final b ThumbsUp = new b("ThumbsUp", 0, 1, null);
    public static final b ThumbsDownAdvertising = new b("ThumbsDownAdvertising", 1, 0, "sounds_like_advertising");
    public static final b ThumbsDownTooGeneral = new b("ThumbsDownTooGeneral", 2, 0, "too_general_or_unhelpful");
    public static final b ThumbsDownIncorrect = new b("ThumbsDownIncorrect", 3, 0, "incorrect_or_incomprehensible");
    public static final b ThumbsDownInaccurateDescription = new b("ThumbsDownInaccurateDescription", 4, 0, "inaccurate_description");
    public static final b ThumbsDownInappropriateTone = new b("ThumbsDownInappropriateTone", 5, 0, "inappropriate_tone");
    public static final b ThumbsDownOther = new b("ThumbsDownOther", 6, 0, "other_reason");

    private static final /* synthetic */ b[] $values() {
        return new b[]{ThumbsUp, ThumbsDownAdvertising, ThumbsDownTooGeneral, ThumbsDownIncorrect, ThumbsDownInaccurateDescription, ThumbsDownInappropriateTone, ThumbsDownOther};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = g0.d(bVarArr$values);
    }

    private b(String str, int i, int i2, String str2) {
        this.value = i2;
        this.trackingLabel = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final String getTrackingLabel() {
        return this.trackingLabel;
    }

    public final int getValue() {
        return this.value;
    }
}
