package org.prebid.mobile.addendum;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class PBCreativeScanResult {
    public final int a;
    public final String b;
    public final int c;

    public PBCreativeScanResult(int i, String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PBCreativeScanResult) && this.a == ((PBCreativeScanResult) obj).a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PbError{domain='com.prebidmobile.android', code=");
        sb.append(this.a);
        sb.append(", description='");
        return b0.d(this.b, "'}", sb);
    }
}
