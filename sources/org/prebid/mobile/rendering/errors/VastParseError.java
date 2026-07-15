package org.prebid.mobile.rendering.errors;

import androidx.appcompat.app.s;
import org.prebid.mobile.api.exceptions.AdException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class VastParseError extends AdException {
    public VastParseError(String str) {
        super("SDK internal error", s.r("Failed to parse VAST. ", str));
    }
}
