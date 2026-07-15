package org.prebid.mobile;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class ExternalUserId {
    public final String a;
    public final List b;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class UniqueId {
        public final String a;
        public final Integer b;

        public UniqueId(String str, Integer num) {
            this.a = str;
            this.b = num;
        }
    }

    public ExternalUserId(String str, List list) {
        this.a = str;
        this.b = list;
    }
}
