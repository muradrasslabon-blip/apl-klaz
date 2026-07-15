package com.auth0.android.request;

import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorBody {

    @com.google.gson.annotations.b("error_description")
    private final String description;

    @com.google.gson.annotations.b(SMConstants.ERROR)
    private final String errorCode;

    public ErrorBody(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.errorCode = str;
        this.description = str2;
    }

    public final String a() {
        return this.errorCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorBody)) {
            return false;
        }
        ErrorBody errorBody = (ErrorBody) obj;
        return n.d(this.errorCode, errorBody.errorCode) && n.d(this.description, errorBody.description);
    }

    public final int hashCode() {
        return this.description.hashCode() + (this.errorCode.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("ErrorBody(errorCode=", this.errorCode, ", description=", this.description, ")");
    }
}
