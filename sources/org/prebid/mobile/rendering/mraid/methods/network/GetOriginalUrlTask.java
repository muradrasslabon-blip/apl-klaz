package org.prebid.mobile.rendering.mraid.methods.network;

import android.text.TextUtils;
import java.net.URLConnection;
import java.util.Arrays;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class GetOriginalUrlTask extends BaseNetworkTask {
    public String e;

    @Override // org.prebid.mobile.rendering.networking.BaseNetworkTask
    public final BaseNetworkTask.GetUrlResult a(int i, URLConnection uRLConnection) {
        String[] strArr = new String[3];
        if (Arrays.binarySearch(new int[]{301, 302, 303, 307, 308}, i) >= 0) {
            String headerField = uRLConnection.getHeaderField("Location");
            if (headerField == null) {
                headerField = uRLConnection.getRequestProperty("Location");
            }
            if (TextUtils.isEmpty(headerField)) {
                headerField = this.e;
            }
            strArr[0] = headerField;
        } else {
            strArr[0] = this.e;
            strArr[2] = "quit";
        }
        String headerField2 = uRLConnection.getHeaderField("Content-Type");
        strArr[1] = headerField2;
        if (headerField2 == null) {
            strArr[1] = uRLConnection.getRequestProperty("Content-Type");
        }
        BaseNetworkTask.GetUrlResult getUrlResult = this.a;
        getUrlResult.g = strArr;
        return getUrlResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0042 A[EDGE_INSN: B:49:0x0042->B:26:0x0042 BREAK  A[LOOP:1: B:18:0x0029->B:23:0x0037]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085 A[EDGE_INSN: B:46:0x0085->B:39:0x0085 BREAK  A[LOOP:0: B:13:0x001b->B:38:0x0082], SYNTHETIC] */
    @Override // org.prebid.mobile.rendering.networking.BaseNetworkTask, android.os.AsyncTask
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlResult doInBackground(org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlParams... r8) {
        /*
            r7 = this;
            boolean r0 = r7.isCancelled()
            if (r0 != 0) goto L93
            if (r8 == 0) goto L88
            r0 = 0
            r8 = r8[r0]
            if (r8 != 0) goto Lf
            goto L88
        Lf:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r1 = r7.a
            r2 = 0
            if (r8 == 0) goto L17
            java.lang.String r3 = r8.a
            goto L18
        L17:
            r3 = r2
        L18:
            r1.e = r3
            r1 = r0
        L1b:
            r3 = 3
            if (r1 >= r3) goto L85
            java.lang.String r3 = r8.a
            r7.e = r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L3a
            r4 = r0
        L29:
            r5 = 7
            if (r4 >= r5) goto L3a
            java.lang.String[] r5 = org.prebid.mobile.rendering.utils.helpers.Utils.b
            r5 = r5[r4]
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L37
            goto L42
        L37:
            int r4 = r4 + 1
            goto L29
        L3a:
            java.lang.String r3 = r8.a
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L49
        L42:
            java.lang.String r3 = r8.a
            java.lang.String[] r3 = new java.lang.String[]{r3, r2, r2}
            goto L55
        L49:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlParams[] r3 = new org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlParams[]{r8}
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r3 = super.doInBackground(r3)
            r7.a = r3
            java.lang.String[] r3 = r3.g
        L55:
            if (r3 != 0) goto L58
            goto L85
        L58:
            r4 = r3[r0]
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r5 = r7.a
            r6 = 1
            if (r4 == 0) goto L72
            java.lang.String r8 = r5.f
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L85
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r8 = r7.a
            r0 = r3[r6]
            r8.f = r0
            goto L85
        L72:
            r4 = r3[r0]
            r5.e = r4
            r4 = r3[r6]
            r5.f = r4
            r4 = 2
            r3 = r3[r4]
            java.lang.String r4 = "quit"
            if (r3 != r4) goto L82
            goto L85
        L82:
            int r1 = r1 + 1
            goto L1b
        L85:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r7 = r7.a
            return r7
        L88:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r8 = r7.a
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "Invalid Params"
            r0.<init>(r1)
            r8.a = r0
        L93:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r7 = r7.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.mraid.methods.network.GetOriginalUrlTask.doInBackground(org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlParams[]):org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult");
    }
}
