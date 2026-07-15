package com.microsoft.clarity.models.telemetry;

import androidx.appcompat.app.s;
import java.util.Objects;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final d a;
    public final String b;
    public final String c;
    public final String d;

    public b(d dVar, String str, String str2, String str3) {
        dVar.getClass();
        str.getClass();
        this.a = dVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && n.d(this.b, bVar.b) && n.d(this.c, bVar.c) && this.d.equals(bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ErrorDetails(errorType=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", stackTrace=");
        return s.v(sb, this.d, ')');
    }
}
