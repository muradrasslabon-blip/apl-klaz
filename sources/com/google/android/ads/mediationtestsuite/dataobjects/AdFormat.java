package com.google.android.ads.mediationtestsuite.dataobjects;

import android.content.Context;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DtbDeviceDataRetriever;
import com.ebay.kleinanzeigen.R;
import com.google.android.ads.mediationtestsuite.a;
import com.google.android.ads.mediationtestsuite.utils.b;
import com.google.android.ads.mediationtestsuite.utils.g;
import com.google.android.ads.mediationtestsuite.utils.i;
import com.google.android.ads.mediationtestsuite.utils.k;
import com.google.android.ads.mediationtestsuite.utils.o;
import okhttp3.internal.f;
import org.jspecify.nullness.Nullable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public enum AdFormat {
    BANNER("banner", R.string.gmts_format_banner) { // from class: com.google.android.ads.mediationtestsuite.dataobjects.AdFormat.1
        @Override // com.google.android.ads.mediationtestsuite.dataobjects.AdFormat
        public b createAdLoader(NetworkConfig networkConfig, a aVar) {
            return new g(networkConfig, aVar);
        }
    },
    INTERSTITIAL(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, R.string.gmts_format_interstitial) { // from class: com.google.android.ads.mediationtestsuite.dataobjects.AdFormat.2
        @Override // com.google.android.ads.mediationtestsuite.dataobjects.AdFormat
        public b createAdLoader(NetworkConfig networkConfig, a aVar) {
            return new k(networkConfig, aVar, 0);
        }
    },
    NATIVE("native", R.string.gmts_format_native) { // from class: com.google.android.ads.mediationtestsuite.dataobjects.AdFormat.3
        @Override // com.google.android.ads.mediationtestsuite.dataobjects.AdFormat
        public b createAdLoader(NetworkConfig networkConfig, a aVar) {
            return new o(networkConfig, aVar);
        }
    },
    REWARDED("rewarded", R.string.gmts_format_rewarded) { // from class: com.google.android.ads.mediationtestsuite.dataobjects.AdFormat.4
        @Override // com.google.android.ads.mediationtestsuite.dataobjects.AdFormat
        public b createAdLoader(NetworkConfig networkConfig, a aVar) {
            return new k(networkConfig, aVar, 1);
        }
    },
    BANNER_INTERSTITIAL("banner,interstitial", R.string.gmts_format_banner_interstitial) { // from class: com.google.android.ads.mediationtestsuite.dataobjects.AdFormat.5
        @Override // com.google.android.ads.mediationtestsuite.dataobjects.AdFormat
        public b createAdLoader(NetworkConfig networkConfig, a aVar) {
            int i = AnonymousClass7.$SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$AdFormat[networkConfig.f().e().ordinal()];
            if (i == 1) {
                return AdFormat.BANNER.createAdLoader(networkConfig, aVar);
            }
            if (i == 2) {
                return AdFormat.INTERSTITIAL.createAdLoader(networkConfig, aVar);
            }
            String string = i.a().getString(R.string.gmts_error_unsupported_ad_load_format, networkConfig.f().e().getFormatString());
            Context contextA = i.a();
            if (contextA.getApplicationInfo() == null || (2 & contextA.getApplicationInfo().flags) == 0) {
                return AdFormat.BANNER.createAdLoader(networkConfig, aVar);
            }
            f.f(string);
            return null;
        }
    },
    UNKNOWN(DtbDeviceDataRetriever.ORIENTATION_UNKNOWN, -1) { // from class: com.google.android.ads.mediationtestsuite.dataobjects.AdFormat.6
        @Override // com.google.android.ads.mediationtestsuite.dataobjects.AdFormat
        @Nullable
        public b createAdLoader(NetworkConfig networkConfig, a aVar) {
            return null;
        }
    };

    private final int displayResId;
    private final String formatString;

    /* JADX INFO: renamed from: com.google.android.ads.mediationtestsuite.dataobjects.AdFormat$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$AdFormat;

        static {
            int[] iArr = new int[AdFormat.values().length];
            $SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$AdFormat = iArr;
            try {
                iArr[AdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$AdFormat[AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    AdFormat(String str, int i) {
        this.formatString = str;
        this.displayResId = i;
    }

    public static AdFormat from(String str) {
        for (AdFormat adFormat : values()) {
            if (str.equals(adFormat.getFormatString())) {
                return adFormat;
            }
        }
        return UNKNOWN;
    }

    public abstract b createAdLoader(NetworkConfig networkConfig, a aVar);

    public String getDisplayString() {
        return i.a().getString(this.displayResId);
    }

    public String getFormatString() {
        return this.formatString;
    }
}
