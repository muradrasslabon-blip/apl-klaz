package ebk.ui.payment.dispute.timeline.contact_customer_service.state;

import android.os.Parcel;
import android.os.Parcelable;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ContactCustomerServiceStep implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ContactCustomerServiceStep[] $VALUES;
    public static final Parcelable.Creator<ContactCustomerServiceStep> CREATOR;
    public static final ContactCustomerServiceStep REVIEW = new ContactCustomerServiceStep("REVIEW", 0);
    public static final ContactCustomerServiceStep ADDITIONAL_INFO = new ContactCustomerServiceStep("ADDITIONAL_INFO", 1);
    public static final ContactCustomerServiceStep SUCCESS = new ContactCustomerServiceStep("SUCCESS", 2);

    private static final /* synthetic */ ContactCustomerServiceStep[] $values() {
        return new ContactCustomerServiceStep[]{REVIEW, ADDITIONAL_INFO, SUCCESS};
    }

    static {
        ContactCustomerServiceStep[] contactCustomerServiceStepArr$values = $values();
        $VALUES = contactCustomerServiceStepArr$values;
        $ENTRIES = g0.d(contactCustomerServiceStepArr$values);
        CREATOR = new ebk.ui.payment.cancel_reasons_bottom_sheet.state.b(16);
    }

    private ContactCustomerServiceStep(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ContactCustomerServiceStep valueOf(String str) {
        return (ContactCustomerServiceStep) Enum.valueOf(ContactCustomerServiceStep.class, str);
    }

    public static ContactCustomerServiceStep[] values() {
        return (ContactCustomerServiceStep[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
