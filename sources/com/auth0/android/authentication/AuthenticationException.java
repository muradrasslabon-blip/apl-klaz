package com.auth0.android.authentication;

import android.text.TextUtils;
import com.auth0.android.Auth0Exception;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationException extends Auth0Exception {
    public String a;
    public String b;
    public int c;
    public Map d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationException(String str, String str2) {
        super("An error occurred when trying to authenticate with the server.", null);
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        String str = this.a;
        String str2 = this.b;
        if (!TextUtils.isEmpty(str2)) {
            str2.getClass();
            return str2;
        }
        if ("a0.sdk.internal_error.unknown".equals(str != null ? str : "a0.sdk.internal_error.unknown")) {
            return "Failed with unknown error";
        }
        if (str == null) {
            str = "a0.sdk.internal_error.unknown";
        }
        return String.format("Received error with code %s", Arrays.copyOf(new Object[]{str}, 1));
    }
}
