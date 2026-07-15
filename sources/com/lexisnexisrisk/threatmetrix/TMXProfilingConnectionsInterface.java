package com.lexisnexisrisk.threatmetrix;

import java.io.InputStream;
import java.util.Map;
import tnFwLsIKi.AptETI;

/* JADX INFO: loaded from: classes5.dex */
public interface TMXProfilingConnectionsInterface {

    public enum HttpMethod {
        GET,
        POST;

        public static int USW = 5684;
        static String YfaaiW = null;
        static String bLIckY = null;
        public static int hkg = 1284;

        static {
            MvP(false);
        }

        public static void MvP(boolean z) {
            bLIckY = YBvUkc.NXZzvb("6TÉ", 262);
            int i = AptETI.WATvjz.RMHjHv;
            if (hkg > 1283) {
                YfaaiW = YBvUkc.uwTqVV("¤\u008b\u009d<", ((i >>> 16) & 65535) ^ 10475);
                return;
            }
            while (true) {
                int i2 = hkg;
                int i3 = i2 + 13;
                if (i3 == 42) {
                    hkg = (i2 >> 49) % 36;
                } else if (i3 != 182) {
                }
                hkg = (hkg + i2) >> 75;
            }
        }
    }

    public interface TMXCallback {
        boolean onComplete(TMXHttpResponseCode tMXHttpResponseCode, InputStream inputStream);
    }

    public static class TMXHttpResponseCode extends TMXSocketResponseCode {
        public static int HtQ = 6190;
        public static final int HttpResponseCRLError = -15;
        public static final int HttpResponseCertPathBuilderError = -12;
        public static final int HttpResponseCertPathValidatorError = -13;
        public static final int HttpResponseCertStoreError = -14;
        public static final int HttpResponseCertificateEncodingError = -8;
        public static final int HttpResponseCertificateError = -7;
        public static final int HttpResponseCertificateExpired = -9;
        public static final int HttpResponseCertificateMismatch = -6;
        public static final int HttpResponseCertificateNotYetValid = -10;
        public static final int HttpResponseCertificateParsingError = -11;
        public static final int HttpResponseConnectionError = -1;
        public static final int HttpResponseHostNotFoundError = -3;
        public static final int HttpResponseHostVerificationError = -5;
        public static final int HttpResponseNetworkTimeoutError = -4;
        public static final int HttpResponseNotYet = -2;
        public static final int HttpResponseOK = 200;
        public static int cqL = 4891;
        private int Ehfhws;

        public TMXHttpResponseCode(int i) {
            super();
            this.Ehfhws = i;
        }

        public int getHttpResponseCode() {
            return this.Ehfhws;
        }

        public void setHttpResponseCode(int i) {
            this.Ehfhws = i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
        
            if (r6 <= 4890) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x006f, code lost:
        
            r6 = com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ;
            r4 = r6 + 39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
        
            if (r4 == 65) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0079, code lost:
        
            if (r4 == 193) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007f, code lost:
        
            if (r4 == 258) goto L110;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
        
            if (r4 == 271) goto L111;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0086, code lost:
        
            r6 = com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ % 69;
            r1 = com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
        
            if ((r1 ^ 4891) == 0) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
        
            r6 = com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL;
            r0 = r6 + 130;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0095, code lost:
        
            if (r0 == 2) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0097, code lost:
        
            if (r0 == 19) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x009b, code lost:
        
            if (r0 == 86) goto L126;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x009d, code lost:
        
            if (r0 == 127) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a0, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL * 97) ^ 2622;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00a8, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = ((com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL % 39) >> 19) % 70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00b1, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL >> 114) >> 21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00ba, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = ((r6 >> 93) + r6) + r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00c1, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ = (r6 >> 53) ^ 3393;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00c9, code lost:
        
            if ((r1 ^ 4891) == 0) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00cb, code lost:
        
            r6 = com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00cf, code lost:
        
            if ((r6 + 117) == 62) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00d2, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (r6 * 48) % 41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00d9, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ = ((com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ >> 117) * 19) >> 125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00e4, code lost:
        
            if (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL > 4890) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00e6, code lost:
        
            r6 = com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL;
            r0 = r6 + 104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00ec, code lost:
        
            if (r0 == 25) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00f0, code lost:
        
            if (r0 == 188) goto L138;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00f4, code lost:
        
            if (r0 == 266) goto L139;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x00f8, code lost:
        
            if (r0 == 441) goto L140;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00fb, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = ((r6 % 29) ^ 1862) + r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0102, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL ^ 3997) * 61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x010b, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = ((com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL * com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD) ^ 2758) >> 60;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0116, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL ^ 4679) + r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x011e, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ = (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ * 22) + r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0125, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.HtQ = (r6 >> 18) ^ 2881;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x012d, code lost:
        
            if (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL > 4890) goto L115;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x012f, code lost:
        
            r6 = com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL;
            r4 = r6 + 65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0135, code lost:
        
            if (r4 == 71) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0139, code lost:
        
            if (r4 == 203) goto L119;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x013d, code lost:
        
            if (r4 == 309) goto L120;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0140, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (r6 * 15) + r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0147, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = androidx.camera.camera2.adapter.b0.i(r6, r6, 116, 62);
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0150, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = ((com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL + r6) * 3) >> 102;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x003a, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL * 8) >> 105;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x00a8, code lost:
        
            com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL = (com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.cqL * 97) ^ 2622;
         */
        /* JADX WARN: Path cross not found for [B:125:?, B:117:?], limit reached: 137 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00c9 -> B:63:0x00d9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0140 -> B:35:0x006f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean succeeded() {
            /*
                Method dump skipped, instruction units count: 348
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXHttpResponseCode.succeeded():boolean");
        }

        public String toString() {
            return String.valueOf(this.Ehfhws);
        }
    }

    public static class TMXSocketResponseCode {
        public static final int ResponseIOException = -22;
        public static final int ResponseIllegalArgumentException = -23;
        public static final int ResponseOk = -20;
        public static final int ResponseUnknownHost = -21;

        public TMXSocketResponseCode() {
        }
    }

    void cancelProfiling();

    void closeSocket(String str, int i);

    void httpRequest(HttpMethod httpMethod, String str, Map<String, String> map, byte[] bArr, TMXCallback tMXCallback);

    void resolveHostByName(String str);

    void sendSocketRequest(String str, int i, byte[] bArr, boolean z, TMXCallback tMXCallback);
}
