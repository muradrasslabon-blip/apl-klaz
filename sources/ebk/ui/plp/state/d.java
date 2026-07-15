package ebk.ui.plp.state;

import com.ebay.kleinanzeigen.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    private final Integer errorStringRes;
    public static final d CompanyName = new d("CompanyName", 0, Integer.valueOf(R.string.ka_pro_booking_validation_company_name));
    public static final d Street = new d("Street", 1, Integer.valueOf(R.string.ka_pro_booking_validation_street));
    public static final d ZipCode = new d("ZipCode", 2, Integer.valueOf(R.string.ka_pro_booking_validation_zipcode));
    public static final d City = new d("City", 3, Integer.valueOf(R.string.ka_pro_booking_validation_city));
    public static final d Salutation = new d("Salutation", 4, Integer.valueOf(R.string.ka_pro_booking_validation_salutation));
    public static final d FirstName = new d("FirstName", 5, Integer.valueOf(R.string.ka_pro_booking_validation_first_name));
    public static final d LastName = new d("LastName", 6, Integer.valueOf(R.string.ka_pro_booking_validation_last_name));
    public static final d PhoneNumber = new d("PhoneNumber", 7, Integer.valueOf(R.string.ka_pro_booking_validation_phone_number));
    public static final d AccountHolder = new d("AccountHolder", 8, Integer.valueOf(R.string.ka_pro_booking_validation_account_holder));
    public static final d IBAN = new d("IBAN", 9, Integer.valueOf(R.string.ka_pro_booking_validation_iban));
    public static final d ConsentSepa = new d("ConsentSepa", 10, null);
    public static final d Consent = new d("Consent", 11, null);

    private static final /* synthetic */ d[] $values() {
        return new d[]{CompanyName, Street, ZipCode, City, Salutation, FirstName, LastName, PhoneNumber, AccountHolder, IBAN, ConsentSepa, Consent};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(dVarArr$values);
    }

    private d(String str, int i, Integer num) {
        this.errorStringRes = num;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final Integer getErrorStringRes() {
        return this.errorStringRes;
    }
}
