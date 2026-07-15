package org.prebid.mobile;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class NativeEventTracker {
    public EVENT_TYPE a;
    public ArrayList b;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum EVENT_TRACKING_METHOD {
        IMAGE(1),
        JS(2),
        CUSTOM(500);

        private int id;

        EVENT_TRACKING_METHOD(int i) {
            this.id = i;
        }

        public final int a() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum EVENT_TYPE {
        IMPRESSION(1),
        VIEWABLE_MRC50(2),
        VIEWABLE_MRC100(3),
        VIEWABLE_VIDEO50(4),
        CUSTOM(500);

        private int id;

        EVENT_TYPE(int i) {
            this.id = i;
        }

        public final int a() {
            return this.id;
        }
    }
}
