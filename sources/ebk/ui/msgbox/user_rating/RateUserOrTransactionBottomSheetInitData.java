package ebk.ui.msgbox.user_rating;

import android.os.Parcel;
import android.os.Parcelable;
import com.adjust.sdk.Constants;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.core.navigator.DialogInitData;
import ebk.ui.msgbox.user_rating.bottom_sheet.d;
import io.ktor.http.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class RateUserOrTransactionBottomSheetInitData implements DialogInitData<d> {
    public static final Parcelable.Creator<RateUserOrTransactionBottomSheetInitData> CREATOR = new ebk.ui.msgbox.user_rating.a();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final String k;
    public final boolean l;
    public final String m;
    public final a n;
    public final boolean o;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final String analyticsEntryPoint;
        public static final a MessageCenter = new a("MessageCenter", 0, "button");
        public static final a Conversation = new a("Conversation", 1, "sticky");
        public static final a Push = new a("Push", 2, Constants.PUSH);
        public static final a InAppNotification = new a("InAppNotification", 3, "inAppNotification");
        public static final a StarInline = new a("StarInline", 4, "star-inline");
        public static final a ScrollBanner = new a("ScrollBanner", 5, "scroll-banner");
        public static final a ButtonInline = new a("ButtonInline", 6, "button-inline");
        public static final a FallbackBanner = new a("FallbackBanner", 7, "fallback-banner");
        public static final a TimeoutBanner = new a("TimeoutBanner", 8, "timeout-banner");

        private static final /* synthetic */ a[] $values() {
            return new a[]{MessageCenter, Conversation, Push, InAppNotification, StarInline, ScrollBanner, ButtonInline, FallbackBanner, TimeoutBanner};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = g0.d(aVarArr$values);
        }

        private a(String str, int i, String str2) {
            this.analyticsEntryPoint = str2;
        }

        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String getAnalyticsEntryPoint() {
            return this.analyticsEntryPoint;
        }
    }

    public RateUserOrTransactionBottomSheetInitData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, boolean z2, String str11, a aVar, boolean z3) {
        i.u(str, str2, str3, str4, str5);
        i.u(str6, str7, str8, str9, str11);
        aVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = z;
        this.k = str10;
        this.l = z2;
        this.m = str11;
        this.n = aVar;
        this.o = z3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeString(this.k);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeString(this.m);
        parcel.writeString(this.n.name());
        parcel.writeInt(this.o ? 1 : 0);
    }
}
