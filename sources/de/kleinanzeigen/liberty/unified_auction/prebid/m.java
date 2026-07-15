package de.kleinanzeigen.liberty.unified_auction.prebid;

import com.google.android.gms.common.ConnectionResult;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.v;
import kotlin.collections.w;
import org.prebid.mobile.Signals$Api;
import org.prebid.mobile.Signals$Placement;
import org.prebid.mobile.Signals$PlaybackMethod;
import org.prebid.mobile.Signals$Protocols;
import org.prebid.mobile.VideoParameters;
import org.prebid.mobile.api.data.AdUnitFormat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public static VideoParameters a(boolean z) {
        List listC = v.c("video/mp4");
        VideoParameters videoParameters = new VideoParameters();
        videoParameters.f = listC;
        videoParameters.i = z ? Signals$Placement.c : Signals$Placement.b;
        videoParameters.a = w.h(Signals$Api.b, Signals$Api.c, Signals$Api.d, Signals$Api.e, Signals$Api.f, Signals$Api.g);
        videoParameters.b = Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        videoParameters.c = 300;
        videoParameters.d = 30;
        videoParameters.e = 5;
        videoParameters.g = v.c(Signals$PlaybackMethod.b);
        videoParameters.h = w.h(Signals$Protocols.b, Signals$Protocols.c, Signals$Protocols.d, Signals$Protocols.e);
        return videoParameters;
    }

    public static EnumSet b(List list) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(AdUnitFormat.class);
        enumSetNoneOf.getClass();
        if (list == null || list.isEmpty()) {
            enumSetNoneOf.add(AdUnitFormat.BANNER);
            return enumSetNoneOf;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            enumSetNoneOf.add((AdUnitFormat) it.next());
        }
        return enumSetNoneOf;
    }
}
