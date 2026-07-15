package com.google.android.ads.mediationtestsuite.dataobjects;

import com.ebay.kleinanzeigen.R;
import com.google.android.ads.mediationtestsuite.viewmodels.TestState;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class Caption {
    private final Component component;
    private final TestState testState;
    private final String version = null;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum Component {
        SDK(R.string.gmts_sdk),
        ADAPTER(R.string.gmts_adapter),
        MANIFEST(R.string.gmts_manifest),
        AD_LOAD(R.string.gmts_ad_load);

        private final int stringResId;

        Component(int i) {
            this.stringResId = i;
        }

        public int getStringResId() {
            return this.stringResId;
        }
    }

    public Caption(TestState testState, Component component) {
        this.testState = testState;
        this.component = component;
    }

    public final Component a() {
        return this.component;
    }

    public final TestState b() {
        return this.testState;
    }

    public final String c() {
        return this.version;
    }
}
