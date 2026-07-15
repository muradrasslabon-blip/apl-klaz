package org.prebid.mobile.rendering.utils.exposure;

import android.graphics.Rect;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class ViewExposure {
    public float a;
    public Rect b;
    public ArrayList c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ViewExposure viewExposure = (ViewExposure) obj;
        if (Float.compare(viewExposure.a, this.a) != 0) {
            return false;
        }
        Rect rect = this.b;
        Rect rect2 = viewExposure.b;
        if (rect != null) {
            if (!rect.equals(rect2)) {
                return false;
            }
        } else if (rect2 != null) {
            return false;
        }
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = viewExposure.c;
        return arrayList != null ? arrayList.equals(arrayList2) : arrayList2 == null;
    }

    public final int hashCode() {
        float f = this.a;
        int iFloatToIntBits = (f != BitmapDescriptorFactory.HUE_RED ? Float.floatToIntBits(f) : 0) * 31;
        Rect rect = this.b;
        int iHashCode = (iFloatToIntBits + (rect != null ? rect.hashCode() : 0)) * 31;
        ArrayList arrayList = this.c;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{\"exposedPercentage\":");
        sb.append(this.a * 100.0f);
        sb.append(",\"visibleRectangle\":{\"x\":");
        Rect rect = this.b;
        sb.append(rect.left);
        sb.append(",\"y\":");
        sb.append(rect.top);
        sb.append(",\"width\":");
        sb.append(rect.width());
        sb.append(",\"height\":");
        sb.append(rect.height());
        sb.append("}");
        ArrayList arrayList = this.c;
        if (arrayList != null && !arrayList.isEmpty()) {
            sb.append(", \"occlusionRectangles\":[");
            for (int i = 0; i < arrayList.size(); i++) {
                Rect rect2 = (Rect) arrayList.get(i);
                sb.append("{\"x\":");
                sb.append(rect2.left);
                sb.append(",\"y\":");
                sb.append(rect2.top);
                sb.append(",\"width\":");
                sb.append(rect2.width());
                sb.append(",\"height\":");
                sb.append(rect2.height());
                sb.append("}");
                if (i < arrayList.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
        }
        sb.append("}");
        return sb.toString();
    }
}
