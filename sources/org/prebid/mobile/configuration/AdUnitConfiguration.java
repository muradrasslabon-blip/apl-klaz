package org.prebid.mobile.configuration;

import androidx.room.coroutines.f;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.api.Api;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.UUID;
import org.prebid.mobile.AdSize;
import org.prebid.mobile.BannerParameters;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.VideoParameters;
import org.prebid.mobile.api.data.AdFormat;
import org.prebid.mobile.api.data.Position;
import org.prebid.mobile.rendering.interstitial.rewarded.RewardManager;
import org.prebid.mobile.rendering.interstitial.rewarded.RewardedExt;
import org.prebid.mobile.rendering.models.AdPosition;
import org.prebid.mobile.rendering.models.PlacementType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class AdUnitConfiguration {
    public final EnumSet A;
    public final HashSet B;
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;
    public int d = 0;
    public int e = 10;
    public final int f = f.b(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    public float g = 1.0f;
    public double h = 0.0d;
    public double i = 0.0d;
    public int j = 3600;
    public String k;
    public String l;
    public String m;
    public final String n;
    public String o;
    public String p;
    public String q;
    public Position r;
    public Position s;
    public AdSize t;
    public PlacementType u;
    public AdPosition v;
    public BannerParameters w;
    public VideoParameters x;
    public NativeAdUnitConfiguration y;
    public RewardManager z;

    public AdUnitConfiguration() {
        UUID uuidRandomUUID = UUID.randomUUID();
        this.n = new UUID(uuidRandomUUID.getMostSignificantBits(), System.currentTimeMillis()).toString();
        Position position = Position.TOP_RIGHT;
        this.r = position;
        this.s = position;
        this.v = AdPosition.UNDEFINED;
        RewardManager rewardManager = new RewardManager();
        rewardManager.a = RewardedExt.a();
        this.z = rewardManager;
        this.A = EnumSet.noneOf(AdFormat.class);
        this.B = new HashSet();
    }

    public final int a() {
        PlacementType placementType = this.u;
        return placementType != null ? placementType.a() : PlacementType.UNDEFINED.a();
    }

    public final void b(AdFormat adFormat) {
        if (adFormat == null) {
            return;
        }
        if (adFormat == AdFormat.NATIVE) {
            this.y = new NativeAdUnitConfiguration();
        }
        EnumSet enumSet = this.A;
        enumSet.clear();
        enumSet.add(adFormat);
    }

    public final void c(int i) {
        if (i < 0) {
            LogUtil.c("AdUnitConfiguration", "Auto refresh delay can't be less then 0.");
            return;
        }
        if (i == 0) {
            LogUtil.e(3, "AdUnitConfiguration", "Only one request, without auto refresh.");
            this.d = 0;
            return;
        }
        int i2 = (int) (((long) i) * 1000);
        int iMin = Math.min(Math.max(i2, Constants.CONNECTION_TIMEOUT_VERIFY), 120000);
        if (i2 < 30000 || i2 > 120000) {
            LogUtil.c("Utils", "Refresh interval is out of range. Value which will be used for refresh: " + iMin + ". Make sure that the refresh interval is in the following range: [30000, 120000]");
        }
        this.d = iMin;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            String str = this.k;
            String str2 = ((AdUnitConfiguration) obj).k;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.k;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
