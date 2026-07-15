package org.prebid.mobile.rendering.models.ntv;

import com.google.android.gms.identity.intents.AddressConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public enum NativeEventTracker$EventType {
    IMPRESSION(1),
    VIEWABLE_MRC50(2),
    VIEWABLE_MRC100(3),
    VIEWABLE_VIDEO50(4),
    CUSTOM(500),
    OMID(AddressConstants.ErrorCodes.ERROR_CODE_NO_APPLICABLE_ADDRESSES);

    private int id;

    NativeEventTracker$EventType(int i) {
        this.id = i;
    }
}
