package ebk.data.entities.models.user_profile;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GaUserAccountType implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ GaUserAccountType[] $VALUES;
    public static final Parcelable.Creator<GaUserAccountType> CREATOR;
    public static final t Companion;
    public static final GaUserAccountType UNKNOWN = new GaUserAccountType("UNKNOWN", 0);
    public static final GaUserAccountType PRO = new GaUserAccountType("PRO", 1);
    public static final GaUserAccountType PRIVATE = new GaUserAccountType("PRIVATE", 2);
    public static final GaUserAccountType COMMERCIAL = new GaUserAccountType("COMMERCIAL", 3);
    public static final GaUserAccountType COMMERCIAL_PRO = new GaUserAccountType("COMMERCIAL_PRO", 4);
    public static final GaUserAccountType COMMERCIAL_PRO_BASIC = new GaUserAccountType("COMMERCIAL_PRO_BASIC", 5);
    public static final GaUserAccountType COMMERCIAL_PRO_POWER = new GaUserAccountType("COMMERCIAL_PRO_POWER", 6);
    public static final GaUserAccountType COMMERCIAL_PRO_PREMIUM = new GaUserAccountType("COMMERCIAL_PRO_PREMIUM", 7);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_BASIS = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_BASIS", 8);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_PRO = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_PRO", 9);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_PREMIUM = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_PREMIUM", 10);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_START = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_START", 11);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_PLUS = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_PLUS", 12);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_OPTIMUM = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_OPTIMUM", 13);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_SMART_2026 = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_SMART_2026", 14);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_PROFI_2026 = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_PROFI_2026", 15);
    public static final GaUserAccountType COMMERCIAL_REAL_ESTATE_PREMIUM_2026 = new GaUserAccountType("COMMERCIAL_REAL_ESTATE_PREMIUM_2026", 16);

    private static final /* synthetic */ GaUserAccountType[] $values() {
        return new GaUserAccountType[]{UNKNOWN, PRO, PRIVATE, COMMERCIAL, COMMERCIAL_PRO, COMMERCIAL_PRO_BASIC, COMMERCIAL_PRO_POWER, COMMERCIAL_PRO_PREMIUM, COMMERCIAL_REAL_ESTATE_BASIS, COMMERCIAL_REAL_ESTATE_PRO, COMMERCIAL_REAL_ESTATE_PREMIUM, COMMERCIAL_REAL_ESTATE_START, COMMERCIAL_REAL_ESTATE_PLUS, COMMERCIAL_REAL_ESTATE_OPTIMUM, COMMERCIAL_REAL_ESTATE_SMART_2026, COMMERCIAL_REAL_ESTATE_PROFI_2026, COMMERCIAL_REAL_ESTATE_PREMIUM_2026};
    }

    static {
        GaUserAccountType[] gaUserAccountTypeArr$values = $values();
        $VALUES = gaUserAccountTypeArr$values;
        $ENTRIES = io.ktor.http.g0.d(gaUserAccountTypeArr$values);
        Companion = new t();
        CREATOR = new ebk.data.entities.models.contact.v(29);
    }

    private GaUserAccountType(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static GaUserAccountType valueOf(String str) {
        return (GaUserAccountType) Enum.valueOf(GaUserAccountType.class, str);
    }

    public static GaUserAccountType[] values() {
        return (GaUserAccountType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean isCommercial() {
        return kotlin.collections.w.d(COMMERCIAL, COMMERCIAL_PRO, COMMERCIAL_PRO_BASIC, COMMERCIAL_PRO_POWER, COMMERCIAL_PRO_PREMIUM, COMMERCIAL_REAL_ESTATE_BASIS, COMMERCIAL_REAL_ESTATE_PRO, COMMERCIAL_REAL_ESTATE_PREMIUM, COMMERCIAL_REAL_ESTATE_START, COMMERCIAL_REAL_ESTATE_PLUS, COMMERCIAL_REAL_ESTATE_OPTIMUM, COMMERCIAL_REAL_ESTATE_SMART_2026, COMMERCIAL_REAL_ESTATE_PROFI_2026, COMMERCIAL_REAL_ESTATE_PREMIUM_2026).contains(this);
    }

    public final boolean isCommercialWithProPackage() {
        return kotlin.collections.w.d(COMMERCIAL_PRO, COMMERCIAL_PRO_BASIC, COMMERCIAL_PRO_POWER, COMMERCIAL_PRO_PREMIUM).contains(this);
    }

    public final boolean isPrivate() {
        return this == PRIVATE;
    }

    public final boolean isUnknown() {
        return UNKNOWN == this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
