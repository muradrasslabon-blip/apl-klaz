package org.prebid.mobile;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class NativeAsset {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class REQUEST_ASSET {
        private static final /* synthetic */ REQUEST_ASSET[] $VALUES;
        public static final REQUEST_ASSET DATA;
        public static final REQUEST_ASSET IMAGE;
        public static final REQUEST_ASSET TITLE;

        static {
            REQUEST_ASSET request_asset = new REQUEST_ASSET("TITLE", 0);
            TITLE = request_asset;
            REQUEST_ASSET request_asset2 = new REQUEST_ASSET("IMAGE", 1);
            IMAGE = request_asset2;
            REQUEST_ASSET request_asset3 = new REQUEST_ASSET("DATA", 2);
            DATA = request_asset3;
            $VALUES = new REQUEST_ASSET[]{request_asset, request_asset2, request_asset3};
        }

        public static REQUEST_ASSET valueOf(String str) {
            return (REQUEST_ASSET) Enum.valueOf(REQUEST_ASSET.class, str);
        }

        public static REQUEST_ASSET[] values() {
            return (REQUEST_ASSET[]) $VALUES.clone();
        }
    }

    public abstract JSONObject a(int i);
}
