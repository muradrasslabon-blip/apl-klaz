package com.adyen.checkout.components.core.action;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class RedirectAction extends Action {
    public static final String ACTION_TYPE = "redirect";
    private static final String METHOD = "method";
    private static final String NATIVE_REDIRECT_DATA = "nativeRedirectData";
    private static final String URL = "url";
    private String method;
    private String nativeRedirectData;
    private String paymentData;
    private String paymentMethodType;
    private String type;
    private String url;
    public static final d Companion = new d();
    public static final Parcelable.Creator<RedirectAction> CREATOR = new q(11);
    public static final com.adyen.checkout.core.internal.data.model.c SERIALIZER = new com.adyen.checkout.ui.core.internal.util.k(18);

    public /* synthetic */ RedirectAction(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public static /* synthetic */ RedirectAction copy$default(RedirectAction redirectAction, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = redirectAction.type;
        }
        if ((i & 2) != 0) {
            str2 = redirectAction.paymentData;
        }
        if ((i & 4) != 0) {
            str3 = redirectAction.paymentMethodType;
        }
        if ((i & 8) != 0) {
            str4 = redirectAction.method;
        }
        if ((i & 16) != 0) {
            str5 = redirectAction.url;
        }
        if ((i & 32) != 0) {
            str6 = redirectAction.nativeRedirectData;
        }
        String str7 = str5;
        String str8 = str6;
        return redirectAction.copy(str, str2, str3, str4, str7, str8);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.paymentData;
    }

    public final String component3() {
        return this.paymentMethodType;
    }

    public final String component4() {
        return this.method;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.nativeRedirectData;
    }

    public final RedirectAction copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new RedirectAction(str, str2, str3, str4, str5, str6);
    }

    @Override // com.adyen.checkout.core.internal.data.model.ModelObject, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedirectAction)) {
            return false;
        }
        RedirectAction redirectAction = (RedirectAction) obj;
        return n.d(this.type, redirectAction.type) && n.d(this.paymentData, redirectAction.paymentData) && n.d(this.paymentMethodType, redirectAction.paymentMethodType) && n.d(this.method, redirectAction.method) && n.d(this.url, redirectAction.url) && n.d(this.nativeRedirectData, redirectAction.nativeRedirectData);
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getNativeRedirectData() {
        return this.nativeRedirectData;
    }

    @Override // com.adyen.checkout.components.core.action.Action
    public String getPaymentData() {
        return this.paymentData;
    }

    @Override // com.adyen.checkout.components.core.action.Action
    public String getPaymentMethodType() {
        return this.paymentMethodType;
    }

    @Override // com.adyen.checkout.components.core.action.Action
    public String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paymentData;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMethodType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.method;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.url;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.nativeRedirectData;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setNativeRedirectData(String str) {
        this.nativeRedirectData = str;
    }

    @Override // com.adyen.checkout.components.core.action.Action
    public void setPaymentData(String str) {
        this.paymentData = str;
    }

    @Override // com.adyen.checkout.components.core.action.Action
    public void setPaymentMethodType(String str) {
        this.paymentMethodType = str;
    }

    @Override // com.adyen.checkout.components.core.action.Action
    public void setType(String str) {
        this.type = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.type;
        String str2 = this.paymentData;
        String str3 = this.paymentMethodType;
        String str4 = this.method;
        String str5 = this.url;
        String str6 = this.nativeRedirectData;
        StringBuilder sbW = g1.w("RedirectAction(type=", str, ", paymentData=", str2, ", paymentMethodType=");
        androidx.compose.material.c.A(sbW, str3, ", method=", str4, ", url=");
        return androidx.compose.material.c.l(sbW, str5, ", nativeRedirectData=", str6, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.type);
        parcel.writeString(this.paymentData);
        parcel.writeString(this.paymentMethodType);
        parcel.writeString(this.method);
        parcel.writeString(this.url);
        parcel.writeString(this.nativeRedirectData);
    }

    public RedirectAction() {
        this(null, null, null, null, null, null, 63, null);
    }

    public RedirectAction(String str, String str2, String str3, String str4, String str5, String str6) {
        this.type = str;
        this.paymentData = str2;
        this.paymentMethodType = str3;
        this.method = str4;
        this.url = str5;
        this.nativeRedirectData = str6;
    }
}
