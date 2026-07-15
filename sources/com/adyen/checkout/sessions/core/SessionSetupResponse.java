package com.adyen.checkout.sessions.core;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.checkout.core.internal.data.model.ModelObject;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class SessionSetupResponse extends ModelObject {
    private static final String AMOUNT = "amount";
    private static final String CONFIGURATION = "configuration";
    private static final String EXPIRES_AT = "expiresAt";
    private static final String ID = "id";
    private static final String PAYMENT_METHODS = "paymentMethods";
    private static final String RETURN_URL = "returnUrl";
    private static final String SESSION_DATA = "sessionData";
    private static final String SHOPPER_LOCALE = "shopperLocale";
    private final Amount amount;
    private final SessionSetupConfiguration configuration;
    private final String expiresAt;
    private final String id;
    private final PaymentMethodsApiResponse paymentMethodsApiResponse;
    private final String returnUrl;
    private final String sessionData;
    private final String shopperLocale;
    public static final i Companion = new i();
    public static final Parcelable.Creator<SessionSetupResponse> CREATOR = new com.adyen.checkout.core.f(26);
    public static final com.adyen.checkout.core.internal.data.model.c SERIALIZER = new retrofit2.adapter.rxjava3.c(29);

    public SessionSetupResponse(String str, String str2, Amount amount, String str3, PaymentMethodsApiResponse paymentMethodsApiResponse, String str4, SessionSetupConfiguration sessionSetupConfiguration, String str5) {
        androidx.room.coroutines.f.x(str, str2, str3);
        this.id = str;
        this.sessionData = str2;
        this.amount = amount;
        this.expiresAt = str3;
        this.paymentMethodsApiResponse = paymentMethodsApiResponse;
        this.returnUrl = str4;
        this.configuration = sessionSetupConfiguration;
        this.shopperLocale = str5;
    }

    public static /* synthetic */ SessionSetupResponse copy$default(SessionSetupResponse sessionSetupResponse, String str, String str2, Amount amount, String str3, PaymentMethodsApiResponse paymentMethodsApiResponse, String str4, SessionSetupConfiguration sessionSetupConfiguration, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sessionSetupResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = sessionSetupResponse.sessionData;
        }
        if ((i & 4) != 0) {
            amount = sessionSetupResponse.amount;
        }
        if ((i & 8) != 0) {
            str3 = sessionSetupResponse.expiresAt;
        }
        if ((i & 16) != 0) {
            paymentMethodsApiResponse = sessionSetupResponse.paymentMethodsApiResponse;
        }
        if ((i & 32) != 0) {
            str4 = sessionSetupResponse.returnUrl;
        }
        if ((i & 64) != 0) {
            sessionSetupConfiguration = sessionSetupResponse.configuration;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            str5 = sessionSetupResponse.shopperLocale;
        }
        SessionSetupConfiguration sessionSetupConfiguration2 = sessionSetupConfiguration;
        String str6 = str5;
        PaymentMethodsApiResponse paymentMethodsApiResponse2 = paymentMethodsApiResponse;
        String str7 = str4;
        return sessionSetupResponse.copy(str, str2, amount, str3, paymentMethodsApiResponse2, str7, sessionSetupConfiguration2, str6);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.sessionData;
    }

    public final Amount component3() {
        return this.amount;
    }

    public final String component4() {
        return this.expiresAt;
    }

    public final PaymentMethodsApiResponse component5() {
        return this.paymentMethodsApiResponse;
    }

    public final String component6() {
        return this.returnUrl;
    }

    public final SessionSetupConfiguration component7() {
        return this.configuration;
    }

    public final String component8() {
        return this.shopperLocale;
    }

    public final SessionSetupResponse copy(String str, String str2, Amount amount, String str3, PaymentMethodsApiResponse paymentMethodsApiResponse, String str4, SessionSetupConfiguration sessionSetupConfiguration, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new SessionSetupResponse(str, str2, amount, str3, paymentMethodsApiResponse, str4, sessionSetupConfiguration, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionSetupResponse)) {
            return false;
        }
        SessionSetupResponse sessionSetupResponse = (SessionSetupResponse) obj;
        return n.d(this.id, sessionSetupResponse.id) && n.d(this.sessionData, sessionSetupResponse.sessionData) && n.d(this.amount, sessionSetupResponse.amount) && n.d(this.expiresAt, sessionSetupResponse.expiresAt) && n.d(this.paymentMethodsApiResponse, sessionSetupResponse.paymentMethodsApiResponse) && n.d(this.returnUrl, sessionSetupResponse.returnUrl) && n.d(this.configuration, sessionSetupResponse.configuration) && n.d(this.shopperLocale, sessionSetupResponse.shopperLocale);
    }

    public final Amount getAmount() {
        return this.amount;
    }

    public final SessionSetupConfiguration getConfiguration() {
        return this.configuration;
    }

    public final String getExpiresAt() {
        return this.expiresAt;
    }

    public final String getId() {
        return this.id;
    }

    public final PaymentMethodsApiResponse getPaymentMethodsApiResponse() {
        return this.paymentMethodsApiResponse;
    }

    public final String getReturnUrl() {
        return this.returnUrl;
    }

    public final String getSessionData() {
        return this.sessionData;
    }

    public final String getShopperLocale() {
        return this.shopperLocale;
    }

    public int hashCode() {
        int iC = g1.c(this.id.hashCode() * 31, 31, this.sessionData);
        Amount amount = this.amount;
        int iC2 = g1.c((iC + (amount == null ? 0 : amount.hashCode())) * 31, 31, this.expiresAt);
        PaymentMethodsApiResponse paymentMethodsApiResponse = this.paymentMethodsApiResponse;
        int iHashCode = (iC2 + (paymentMethodsApiResponse == null ? 0 : paymentMethodsApiResponse.hashCode())) * 31;
        String str = this.returnUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SessionSetupConfiguration sessionSetupConfiguration = this.configuration;
        int iHashCode3 = (iHashCode2 + (sessionSetupConfiguration == null ? 0 : sessionSetupConfiguration.hashCode())) * 31;
        String str2 = this.shopperLocale;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.sessionData;
        Amount amount = this.amount;
        String str3 = this.expiresAt;
        PaymentMethodsApiResponse paymentMethodsApiResponse = this.paymentMethodsApiResponse;
        String str4 = this.returnUrl;
        SessionSetupConfiguration sessionSetupConfiguration = this.configuration;
        String str5 = this.shopperLocale;
        StringBuilder sbW = g1.w("SessionSetupResponse(id=", str, ", sessionData=", str2, ", amount=");
        sbW.append(amount);
        sbW.append(", expiresAt=");
        sbW.append(str3);
        sbW.append(", paymentMethodsApiResponse=");
        sbW.append(paymentMethodsApiResponse);
        sbW.append(", returnUrl=");
        sbW.append(str4);
        sbW.append(", configuration=");
        sbW.append(sessionSetupConfiguration);
        sbW.append(", shopperLocale=");
        sbW.append(str5);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.sessionData);
        parcel.writeParcelable(this.amount, i);
        parcel.writeString(this.expiresAt);
        parcel.writeParcelable(this.paymentMethodsApiResponse, i);
        parcel.writeString(this.returnUrl);
        SessionSetupConfiguration sessionSetupConfiguration = this.configuration;
        if (sessionSetupConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sessionSetupConfiguration.writeToParcel(parcel, i);
        }
        parcel.writeString(this.shopperLocale);
    }
}
