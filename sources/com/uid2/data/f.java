package com.uid2.data;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import kotlin.collections.p0;
import kotlin.m;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final String f;

    public f(String str, String str2, long j, long j2, long j3, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = str3;
    }

    public final JSONObject a() {
        return new JSONObject(p0.d(new m("advertising_token", this.a), new m("refresh_token", this.b), new m("identity_expires", Long.valueOf(this.c)), new m("refresh_from", Long.valueOf(this.d)), new m("refresh_expires", Long.valueOf(this.e)), new m("refresh_response_key", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a) && this.b.equals(fVar.b) && this.c == fVar.c && this.d == fVar.d && this.e == fVar.e && this.f.equals(fVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + g1.a(g1.a(g1.a(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UID2Identity(advertisingToken=");
        sb.append(this.a);
        sb.append(", refreshToken=");
        sb.append(this.b);
        sb.append(", identityExpires=");
        sb.append(this.c);
        sb.append(", refreshFrom=");
        sb.append(this.d);
        sb.append(", refreshExpires=");
        sb.append(this.e);
        sb.append(", refreshResponseKey=");
        return s.v(sb, this.f, ')');
    }
}
