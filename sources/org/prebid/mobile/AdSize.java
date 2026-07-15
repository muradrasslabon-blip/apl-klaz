package org.prebid.mobile;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class AdSize {
    public final int a;
    public final int b;

    public AdSize(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AdSize adSize = (AdSize) obj;
            if (this.a == adSize.a && this.b == adSize.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.a + "x" + this.b).hashCode();
    }
}
