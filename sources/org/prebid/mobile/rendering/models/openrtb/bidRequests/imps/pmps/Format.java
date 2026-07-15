package org.prebid.mobile.rendering.models.openrtb.bidRequests.imps.pmps;

import org.prebid.mobile.rendering.models.openrtb.bidRequests.BaseBid;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class Format extends BaseBid {
    public Integer a;
    public Integer b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Format format = (Format) obj;
            Integer num = this.a;
            Integer num2 = format.a;
            if (num == null ? num2 != null : !num.equals(num2)) {
                return false;
            }
            Integer num3 = this.b;
            Integer num4 = format.b;
            if (num3 != null) {
                return num3.equals(num4);
            }
            if (num4 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }
}
