package com.adyen.checkout.components.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.internal.data.model.ModelObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ActionComponentData extends ModelObject {
    private static final String DETAILS = "details";
    private static final String PAYMENT_DATA = "paymentData";
    private JSONObject details;
    private String paymentData;
    public static final a Companion = new a();
    public static final Parcelable.Creator<ActionComponentData> CREATOR = new android.support.v4.media.e(21);
    public static final com.adyen.checkout.core.internal.data.model.c SERIALIZER = new retrofit2.adapter.rxjava3.c(14);

    public /* synthetic */ ActionComponentData(String str, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : jSONObject);
    }

    public static /* synthetic */ ActionComponentData copy$default(ActionComponentData actionComponentData, String str, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = actionComponentData.paymentData;
        }
        if ((i & 2) != 0) {
            jSONObject = actionComponentData.details;
        }
        return actionComponentData.copy(str, jSONObject);
    }

    public final String component1() {
        return this.paymentData;
    }

    public final JSONObject component2() {
        return this.details;
    }

    public final ActionComponentData copy(String str, JSONObject jSONObject) {
        return new ActionComponentData(str, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionComponentData)) {
            return false;
        }
        ActionComponentData actionComponentData = (ActionComponentData) obj;
        return kotlin.jvm.internal.n.d(this.paymentData, actionComponentData.paymentData) && kotlin.jvm.internal.n.d(this.details, actionComponentData.details);
    }

    public final JSONObject getDetails() {
        return this.details;
    }

    public final String getPaymentData() {
        return this.paymentData;
    }

    public int hashCode() {
        String str = this.paymentData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.details;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final void setDetails(JSONObject jSONObject) {
        this.details = jSONObject;
    }

    public final void setPaymentData(String str) {
        this.paymentData = str;
    }

    public String toString() {
        return "ActionComponentData(paymentData=" + this.paymentData + ", details=" + this.details + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.paymentData);
        JSONObject jSONObject = this.details;
        if (jSONObject == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(jSONObject.toString());
        }
    }

    public ActionComponentData(String str, JSONObject jSONObject) {
        this.paymentData = str;
        this.details = jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionComponentData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
