package ebk.ui.payment.data_objects;

import androidx.camera.camera2.pipe.g1;
import androidx.camera.core.impl.utils.r;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import j$.time.ZoneId;
import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final int $stable = 8;
    private String accountName;
    private String additional;
    private String countryCode;
    private String dateOfBirth;
    private String firstName;
    private String houseCode;
    private String iban;
    private String lastName;
    private String phone;
    private String place;
    private String street;
    private String zipCode;

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "DE" : str8, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "" : str11, (i & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? "" : str12);
    }

    public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aVar.firstName;
        }
        if ((i & 2) != 0) {
            str2 = aVar.lastName;
        }
        if ((i & 4) != 0) {
            str3 = aVar.additional;
        }
        if ((i & 8) != 0) {
            str4 = aVar.street;
        }
        if ((i & 16) != 0) {
            str5 = aVar.houseCode;
        }
        if ((i & 32) != 0) {
            str6 = aVar.zipCode;
        }
        if ((i & 64) != 0) {
            str7 = aVar.place;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            str8 = aVar.countryCode;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
            str9 = aVar.phone;
        }
        if ((i & 512) != 0) {
            str10 = aVar.dateOfBirth;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
            str11 = aVar.accountName;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) != 0) {
            str12 = aVar.iban;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return aVar.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    private final long getDateOfBirthInMillis() {
        String str = this.dateOfBirth;
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        return r.R(str, zoneIdSystemDefault);
    }

    public final String component1() {
        return this.firstName;
    }

    public final String component10() {
        return this.dateOfBirth;
    }

    public final String component11() {
        return this.accountName;
    }

    public final String component12() {
        return this.iban;
    }

    public final String component2() {
        return this.lastName;
    }

    public final String component3() {
        return this.additional;
    }

    public final String component4() {
        return this.street;
    }

    public final String component5() {
        return this.houseCode;
    }

    public final String component6() {
        return this.zipCode;
    }

    public final String component7() {
        return this.place;
    }

    public final String component8() {
        return this.countryCode;
    }

    public final String component9() {
        return this.phone;
    }

    public final a copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        i.u(str, str2, str3, str4, str5);
        i.u(str6, str7, str8, str9, str10);
        str11.getClass();
        str12.getClass();
        return new a(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.firstName, aVar.firstName) && n.d(this.lastName, aVar.lastName) && n.d(this.additional, aVar.additional) && n.d(this.street, aVar.street) && n.d(this.houseCode, aVar.houseCode) && n.d(this.zipCode, aVar.zipCode) && n.d(this.place, aVar.place) && n.d(this.countryCode, aVar.countryCode) && n.d(this.phone, aVar.phone) && n.d(this.dateOfBirth, aVar.dateOfBirth) && n.d(this.accountName, aVar.accountName) && n.d(this.iban, aVar.iban);
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getAdditional() {
        return this.additional;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getDateOfBirthFormattedForApi() {
        Calendar calendar;
        long dateOfBirthInMillis = getDateOfBirthInMillis();
        if (dateOfBirthInMillis != 0) {
            calendar = Calendar.getInstance();
            calendar.setTimeInMillis(dateOfBirthInMillis);
        } else {
            calendar = null;
        }
        String strH = calendar != null ? r.H(calendar, "yyyy-MM-dd") : null;
        return strH == null ? "" : strH;
    }

    public final String getDateOfBirthFormattedForDisplay() {
        Calendar calendar;
        long dateOfBirthInMillis = getDateOfBirthInMillis();
        if (dateOfBirthInMillis != 0) {
            calendar = Calendar.getInstance();
            calendar.setTimeInMillis(dateOfBirthInMillis);
        } else {
            calendar = null;
        }
        if (calendar != null) {
            return r.H(calendar, "dd.MM.yyyy");
        }
        return null;
    }

    public final long getDateOfBirthUtcMillis() {
        String str = this.dateOfBirth;
        ZoneId zoneIdOf = ZoneId.of("UTC");
        zoneIdOf.getClass();
        return r.R(str, zoneIdOf);
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getHouseCode() {
        return this.houseCode;
    }

    public final String getIban() {
        return this.iban;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPlace() {
        return this.place;
    }

    public final String getStreet() {
        return this.street;
    }

    public final String getZipCode() {
        return this.zipCode;
    }

    public int hashCode() {
        return this.iban.hashCode() + g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(this.firstName.hashCode() * 31, 31, this.lastName), 31, this.additional), 31, this.street), 31, this.houseCode), 31, this.zipCode), 31, this.place), 31, this.countryCode), 31, this.phone), 31, this.dateOfBirth), 31, this.accountName);
    }

    public final void setAccountName(String str) {
        str.getClass();
        this.accountName = str;
    }

    public final void setAdditional(String str) {
        str.getClass();
        this.additional = str;
    }

    public final void setCountryCode(String str) {
        str.getClass();
        this.countryCode = str;
    }

    public final void setDateOfBirth(String str) {
        str.getClass();
        this.dateOfBirth = str;
    }

    public final void setFirstName(String str) {
        str.getClass();
        this.firstName = str;
    }

    public final void setHouseCode(String str) {
        str.getClass();
        this.houseCode = str;
    }

    public final void setIban(String str) {
        str.getClass();
        this.iban = str;
    }

    public final void setLastName(String str) {
        str.getClass();
        this.lastName = str;
    }

    public final void setPhone(String str) {
        str.getClass();
        this.phone = str;
    }

    public final void setPlace(String str) {
        str.getClass();
        this.place = str;
    }

    public final void setStreet(String str) {
        str.getClass();
        this.street = str;
    }

    public final void setZipCode(String str) {
        str.getClass();
        this.zipCode = str;
    }

    public String toString() {
        String str = this.firstName;
        String str2 = this.lastName;
        String str3 = this.additional;
        String str4 = this.street;
        String str5 = this.houseCode;
        String str6 = this.zipCode;
        String str7 = this.place;
        String str8 = this.countryCode;
        String str9 = this.phone;
        String str10 = this.dateOfBirth;
        String str11 = this.accountName;
        String str12 = this.iban;
        StringBuilder sbW = g1.w("PaymentAddressDataObject(firstName=", str, ", lastName=", str2, ", additional=");
        androidx.compose.material.c.A(sbW, str3, ", street=", str4, ", houseCode=");
        androidx.compose.material.c.A(sbW, str5, ", zipCode=", str6, ", place=");
        androidx.compose.material.c.A(sbW, str7, ", countryCode=", str8, ", phone=");
        androidx.compose.material.c.A(sbW, str9, ", dateOfBirth=", str10, ", accountName=");
        return androidx.compose.material.c.l(sbW, str11, ", iban=", str12, ")");
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        i.u(str, str2, str3, str4, str5);
        i.u(str6, str7, str8, str9, str10);
        str11.getClass();
        str12.getClass();
        this.firstName = str;
        this.lastName = str2;
        this.additional = str3;
        this.street = str4;
        this.houseCode = str5;
        this.zipCode = str6;
        this.place = str7;
        this.countryCode = str8;
        this.phone = str9;
        this.dateOfBirth = str10;
        this.accountName = str11;
        this.iban = str12;
    }

    public a() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }
}
