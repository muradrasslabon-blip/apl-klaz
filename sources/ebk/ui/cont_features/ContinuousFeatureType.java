package ebk.ui.cont_features;

import android.os.Parcel;
import android.os.Parcelable;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ContinuousFeatureType implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ContinuousFeatureType[] $VALUES;
    public static final Parcelable.Creator<ContinuousFeatureType> CREATOR;
    private final String continuousFeature;
    private final String feature;
    public static final ContinuousFeatureType TOP_AD = new ContinuousFeatureType("TOP_AD", 0, "TOPAD", "CONTINUOUS_TOP_AD");
    public static final ContinuousFeatureType HIGHLIGHT = new ContinuousFeatureType("HIGHLIGHT", 1, "HIGHLIGHT", "CONTINUOUS_HIGHLIGHT");
    public static final ContinuousFeatureType PRIORITY_AD = new ContinuousFeatureType("PRIORITY_AD", 2, "", "PRIORITY_AD");

    private static final /* synthetic */ ContinuousFeatureType[] $values() {
        return new ContinuousFeatureType[]{TOP_AD, HIGHLIGHT, PRIORITY_AD};
    }

    static {
        ContinuousFeatureType[] continuousFeatureTypeArr$values = $values();
        $VALUES = continuousFeatureTypeArr$values;
        $ENTRIES = g0.d(continuousFeatureTypeArr$values);
        CREATOR = new ebk.ui.common.text_input.d(1);
    }

    private ContinuousFeatureType(String str, int i, String str2, String str3) {
        this.feature = str2;
        this.continuousFeature = str3;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ContinuousFeatureType valueOf(String str) {
        return (ContinuousFeatureType) Enum.valueOf(ContinuousFeatureType.class, str);
    }

    public static ContinuousFeatureType[] values() {
        return (ContinuousFeatureType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getContinuousFeature() {
        return this.continuousFeature;
    }

    public final String getFeature() {
        return this.feature;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
