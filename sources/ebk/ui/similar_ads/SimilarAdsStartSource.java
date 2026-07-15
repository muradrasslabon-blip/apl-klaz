package ebk.ui.similar_ads;

import android.os.Parcel;
import android.os.Parcelable;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class SimilarAdsStartSource implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ SimilarAdsStartSource[] $VALUES;
    public static final Parcelable.Creator<SimilarAdsStartSource> CREATOR;
    private final String rawValue;
    public static final SimilarAdsStartSource VIP = new SimilarAdsStartSource("VIP", 0, "vip");
    public static final SimilarAdsStartSource OTHER = new SimilarAdsStartSource("OTHER", 1, "other");

    private static final /* synthetic */ SimilarAdsStartSource[] $values() {
        return new SimilarAdsStartSource[]{VIP, OTHER};
    }

    static {
        SimilarAdsStartSource[] similarAdsStartSourceArr$values = $values();
        $VALUES = similarAdsStartSourceArr$values;
        $ENTRIES = g0.d(similarAdsStartSourceArr$values);
        CREATOR = new ebk.ui.select_account_type.c(5);
    }

    private SimilarAdsStartSource(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static SimilarAdsStartSource valueOf(String str) {
        return (SimilarAdsStartSource) Enum.valueOf(SimilarAdsStartSource.class, str);
    }

    public static SimilarAdsStartSource[] values() {
        return (SimilarAdsStartSource[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
