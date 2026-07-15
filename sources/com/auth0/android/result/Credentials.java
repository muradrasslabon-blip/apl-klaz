package com.auth0.android.result;

import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import java.util.Date;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class Credentials {

    @com.google.gson.annotations.b("access_token")
    private final String accessToken;

    @com.google.gson.annotations.b("expires_at")
    private final Date expiresAt;

    @com.google.gson.annotations.b("id_token")
    private final String idToken;

    @com.google.gson.annotations.b("recovery_code")
    private String recoveryCode;

    @com.google.gson.annotations.b("refresh_token")
    private final String refreshToken;

    @com.google.gson.annotations.b("scope")
    private final String scope;

    @com.google.gson.annotations.b("token_type")
    private final String type;

    public Credentials(String str, String str2, String str3, String str4, Date date, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        date.getClass();
        this.idToken = str;
        this.accessToken = str2;
        this.type = str3;
        this.refreshToken = str4;
        this.expiresAt = date;
        this.scope = str5;
    }

    public final String a() {
        return this.accessToken;
    }

    public final Date b() {
        return this.expiresAt;
    }

    public final String c() {
        return this.idToken;
    }

    public final String d() {
        return this.refreshToken;
    }

    public final String e() {
        return this.scope;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Credentials)) {
            return false;
        }
        Credentials credentials = (Credentials) obj;
        return n.d(this.idToken, credentials.idToken) && n.d(this.accessToken, credentials.accessToken) && n.d(this.type, credentials.type) && n.d(this.refreshToken, credentials.refreshToken) && n.d(this.expiresAt, credentials.expiresAt) && n.d(this.scope, credentials.scope);
    }

    public final String f() {
        return this.type;
    }

    public final void g(String str) {
        this.recoveryCode = str;
    }

    public final int hashCode() {
        int iC = g1.c(g1.c(this.idToken.hashCode() * 31, 31, this.accessToken), 31, this.type);
        String str = this.refreshToken;
        int iHashCode = (this.expiresAt.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.scope;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        Date date = this.expiresAt;
        String str2 = this.scope;
        StringBuilder sb = new StringBuilder("Credentials(idToken='xxxxx', accessToken='xxxxx', type='");
        sb.append(str);
        sb.append("', refreshToken='xxxxx', expiresAt='");
        sb.append(date);
        sb.append("', scope='");
        return b0.d(str2, "')", sb);
    }
}
