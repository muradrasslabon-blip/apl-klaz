package org.prebid.mobile.api.exceptions;

import androidx.camera.camera2.pipe.g1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class AdException extends Exception {
    public final String a;

    public AdException(String str, String str2) {
        this.a = g1.q(str, ": ", str2);
    }

    public final boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((AdException) obj).a);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.a;
    }

    public final int hashCode() {
        return Objects.hashCode(this.a);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "PrebidException: " + this.a;
    }
}
