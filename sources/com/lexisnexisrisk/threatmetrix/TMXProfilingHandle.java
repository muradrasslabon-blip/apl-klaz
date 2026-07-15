package com.lexisnexisrisk.threatmetrix;

/* JADX INFO: loaded from: classes5.dex */
public interface TMXProfilingHandle {

    public static class Result {
        public static int HZi = 5837;
        public static int LDe = 3433;
        private String LnDeu;
        private final TMXStatusCode LqmZrb;

        /* JADX WARN: Removed duplicated region for block: B:101:0x00cb A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:104:0x009d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00a7 A[LOOP:6: B:41:0x00a7->B:108:?, LOOP_START] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public Result(java.lang.String r7, com.lexisnexisrisk.threatmetrix.TMXStatusCode r8) {
            /*
                Method dump skipped, instruction units count: 362
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.TMXProfilingHandle.Result.<init>(java.lang.String, com.lexisnexisrisk.threatmetrix.TMXStatusCode):void");
        }

        public String getSessionID() {
            return this.LnDeu;
        }

        public TMXStatusCode getStatus() {
            return this.LqmZrb;
        }
    }

    void cancel();

    String getSessionID();

    void sendBehavioSecData();

    void stopBehavioSecDataCollection();
}
