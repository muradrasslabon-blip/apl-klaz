package com.adyen.checkout.core.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.core.f;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorResponseBody extends ModelObject {
    private static final String ERROR_CODE = "errorCode";
    private static final String ERROR_TYPE = "errorType";
    private static final String MESSAGE = "message";
    private static final String PSP_REFERENCE = "pspReference";
    private static final String STATUS = "status";
    private final String errorCode;
    private final String errorType;
    private final String message;
    private final String pspReference;
    private final Integer status;
    public static final b Companion = new b();
    public static final Parcelable.Creator<ErrorResponseBody> CREATOR = new f(2);
    public static final c SERIALIZER = new com.google.firebase.perf.logging.b(26);

    public ErrorResponseBody(Integer num, String str, String str2, String str3, String str4) {
        this.status = num;
        this.errorCode = str;
        this.message = str2;
        this.errorType = str3;
        this.pspReference = str4;
    }

    public static /* synthetic */ ErrorResponseBody copy$default(ErrorResponseBody errorResponseBody, Integer num, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = errorResponseBody.status;
        }
        if ((i & 2) != 0) {
            str = errorResponseBody.errorCode;
        }
        if ((i & 4) != 0) {
            str2 = errorResponseBody.message;
        }
        if ((i & 8) != 0) {
            str3 = errorResponseBody.errorType;
        }
        if ((i & 16) != 0) {
            str4 = errorResponseBody.pspReference;
        }
        String str5 = str4;
        String str6 = str2;
        return errorResponseBody.copy(num, str, str6, str3, str5);
    }

    public final Integer component1() {
        return this.status;
    }

    public final String component2() {
        return this.errorCode;
    }

    public final String component3() {
        return this.message;
    }

    public final String component4() {
        return this.errorType;
    }

    public final String component5() {
        return this.pspReference;
    }

    public final ErrorResponseBody copy(Integer num, String str, String str2, String str3, String str4) {
        return new ErrorResponseBody(num, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorResponseBody)) {
            return false;
        }
        ErrorResponseBody errorResponseBody = (ErrorResponseBody) obj;
        return n.d(this.status, errorResponseBody.status) && n.d(this.errorCode, errorResponseBody.errorCode) && n.d(this.message, errorResponseBody.message) && n.d(this.errorType, errorResponseBody.errorType) && n.d(this.pspReference, errorResponseBody.pspReference);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPspReference() {
        return this.pspReference;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.errorCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pspReference;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.status;
        String str = this.errorCode;
        String str2 = this.message;
        String str3 = this.errorType;
        String str4 = this.pspReference;
        StringBuilder sb = new StringBuilder("ErrorResponseBody(status=");
        sb.append(num);
        sb.append(", errorCode=");
        sb.append(str);
        sb.append(", message=");
        androidx.compose.material.c.A(sb, str2, ", errorType=", str3, ", pspReference=");
        return b0.d(str4, ")", sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Integer num = this.status;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            androidx.room.coroutines.f.u(parcel, 1, num);
        }
        parcel.writeString(this.errorCode);
        parcel.writeString(this.message);
        parcel.writeString(this.errorType);
        parcel.writeString(this.pspReference);
    }
}
