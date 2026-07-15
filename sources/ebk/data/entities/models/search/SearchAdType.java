package ebk.data.entities.models.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.ebay.kleinanzeigen.R;
import ebk.data.entities.models.contact.v;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class SearchAdType implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ SearchAdType[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final Parcelable.Creator<SearchAdType> CREATOR;
    public static final g Companion;
    private final int position;
    private final int stringResource;
    private final String trackingString;
    private final String value;
    public static final SearchAdType ALL = new SearchAdType("ALL", 0, "", "AD_TYPE_ALL (DEFAULT)", R.string.ka_refine_search_option_all, 0);
    public static final SearchAdType OFFERED = new SearchAdType("OFFERED", 1, "OFFERED", "OFFERED", R.string.ka_post_ad_ad_type_offered, 1);
    public static final SearchAdType WANTED = new SearchAdType("WANTED", 2, "WANTED", "WANTED", R.string.ka_post_ad_ad_type_wanted, 2);

    private static final /* synthetic */ SearchAdType[] $values() {
        return new SearchAdType[]{ALL, OFFERED, WANTED};
    }

    static {
        SearchAdType[] searchAdTypeArr$values = $values();
        $VALUES = searchAdTypeArr$values;
        $ENTRIES = g0.d(searchAdTypeArr$values);
        Companion = new g();
        CREATOR = new v(15);
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.returns_warranty.g(5));
    }

    private SearchAdType(String str, int i, String str2, String str3, int i2, int i3) {
        this.value = str2;
        this.trackingString = str3;
        this.stringResource = i2;
        this.position = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        SearchAdType[] searchAdTypeArrValues = values();
        searchAdTypeArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.search.SearchAdType", (Enum[]) searchAdTypeArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static SearchAdType valueOf(String str) {
        return (SearchAdType) Enum.valueOf(SearchAdType.class, str);
    }

    public static SearchAdType[] values() {
        return (SearchAdType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getStringResource() {
        return this.stringResource;
    }

    public final String getTrackingString() {
        return this.trackingString;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
