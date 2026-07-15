package com.behaviosec.android;

import UjDApXYJO.TTUUcN;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.common.api.Api;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class BehavioSecCollector {
    public static final int COLLECT_PII_CLEARTEXT = 2;
    public static final int COLLECT_PII_HASHED = 1;
    public static final int COLLECT_PII_NONE = 0;
    public static final int DEBUG_LOG = 3;
    public static final int ERROR_LOG = 6;
    public static final int INFO_LOG = 4;
    public static int KOw = 1203;
    public static int KZt = 8697;
    public static final int VERBOSE_LOG = 2;
    public static final int WARN_LOG = 5;
    private final IBehavioSecChunkConnector kItsmX;
    private final TTUUcN mFzxav;
    private final IBehavioSecConnector nRkIda;

    /* JADX INFO: renamed from: com.behaviosec.android.BehavioSecCollector$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class AnonymousClass1 {
        public static int IbcNP = 0;
        public static int Lcw = 4493;
        public static int RisLqw = 0;
        public static int WhQbjV = 0;
        public static int hBAwwY = 0;
        public static int hRUZPc = 0;
        public static int nHX = 8195;
        public static int nYparl;
        public static int pEzAPf;
        public static int pVqvjR;
        public static int rdLhgk;
        public static int WCwKVw = kiccIt(-587211971);
        public static int qqNqJN = kiccIt(1791845157);
        public static int kUzqUW = kiccIt(-1053441950);
        public static int vOIbwF = kiccIt(-452690276);
        public static int rvzArc = kiccIt(-878289696);
        public static int nZAVfB = kiccIt(2061546154);
        public static int MUPKpU = kiccIt(1921335450);
        public static int SSPjZf = kiccIt(1444271891);

        static {
            int iKiccIt = kiccIt(-1849146047);
            if ((nHX ^ 8195) == 0) {
                WhQbjV = iKiccIt;
                nYparl = kiccIt(167865841);
                hBAwwY = kiccIt(1103918465);
                RisLqw = kiccIt(-1654910435);
                rdLhgk = kiccIt(1009774862);
                IbcNP = kiccIt(-709753420);
                pEzAPf = kiccIt(690056454);
                pVqvjR = kiccIt(666395228);
                hRUZPc = kiccIt(-2002777520);
                return;
            }
            while (nHX + 13 != 80) {
            }
            while (true) {
                nHX = ((nHX * 17) ^ 2233) >> 97;
            }
        }

        public static int kiccIt(int i) {
            int i2 = i - 27437;
            if (nHX <= 8194) {
                while (true) {
                    int i3 = nHX;
                    int i4 = i3 + 26;
                    if (i4 != 50) {
                        if (i4 == 215) {
                            nHX = ((i3 + i3) ^ 4726) * FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD;
                        } else {
                            if (i4 == 413) {
                                nHX = (i3 >> 22) >> 42;
                                break;
                            }
                            if (i4 != 437) {
                            }
                        }
                        nHX = (nHX ^ 4502) >> 88;
                    } else {
                        while (true) {
                            nHX = ((nHX ^ 2231) >> 123) % 65;
                        }
                    }
                }
            }
            return (i2 ^ 1835) + 10704;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d5, code lost:
    
        if (com.behaviosec.android.BehavioSecCollector.KOw <= 1202) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d9, code lost:
    
        r0 = com.behaviosec.android.BehavioSecCollector.KZt;
        r2 = r0 + 169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00df, code lost:
    
        if (r2 == 41) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
    
        if (r2 == 115) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e7, code lost:
    
        if (r2 == 266) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00eb, code lost:
    
        if (r2 == 352) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ee, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KZt = ((r0 >> 73) * 77) % 59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f8, code lost:
    
        if (com.behaviosec.android.BehavioSecCollector.KOw > 1202) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fb, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KZt = (r0 >> 84) + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0102, code lost:
    
        if (com.behaviosec.android.BehavioSecCollector.KOw > 1202) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
    
        if ((com.behaviosec.android.BehavioSecCollector.KOw + 208) == 60) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KOw = (com.behaviosec.android.BehavioSecCollector.KOw % 93) ^ 1155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0116, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KZt = ((com.behaviosec.android.BehavioSecCollector.KZt % 13) ^ 5485) % com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0122, code lost:
    
        if (com.behaviosec.android.BehavioSecCollector.KOw > 1202) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0124, code lost:
    
        r0 = com.behaviosec.android.BehavioSecCollector.KOw;
        r1 = r0 + 169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012a, code lost:
    
        if (r1 == 91) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (r1 == 253) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0131, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KOw = (r0 % 1) >> 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0138, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KOw = (com.behaviosec.android.BehavioSecCollector.KOw + r0) + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013f, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KZt = ((r0 % 29) + r0) ^ 1573;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0148, code lost:
    
        if (com.behaviosec.android.BehavioSecCollector.KOw > 1202) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014a, code lost:
    
        r0 = com.behaviosec.android.BehavioSecCollector.KOw;
        r2 = r0 + 182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0150, code lost:
    
        if (r2 == 21) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0154, code lost:
    
        if (r2 == 210) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0157, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KOw = r0 * 4738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015b, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KOw = (com.behaviosec.android.BehavioSecCollector.KOw ^ 3535) * 74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d9, code lost:
    
        com.behaviosec.android.BehavioSecCollector.KOw = (com.behaviosec.android.BehavioSecCollector.KOw ^ 3535) * 74;
     */
    /* JADX WARN: Path cross not found for [B:89:?, B:86:?], limit reached: 93 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private BehavioSecCollector(com.behaviosec.android.BehavioSecCollector.Builder r6) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.behaviosec.android.BehavioSecCollector.<init>(com.behaviosec.android.BehavioSecCollector$Builder):void");
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public TTUUcN GSnmEr() {
        return this.mFzxav;
    }

    public IBehavioSecChunkConnector cVNcMC() {
        return this.kItsmX;
    }

    public IBehavioSecConnector kKQFTA() {
        return this.nRkIda;
    }

    public static class Builder {
        public static int KSD = 4592;
        public static int VAu = 8590;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String kruLIP;
        private boolean DJJaJe;
        private boolean EHIJIA;
        private Set<String> GAwODV;
        private Set<String> GfkOGC;
        private long JAKgvw;
        private boolean JEUBsV;
        private Set<String> LAziEk;
        private long LEOclp;
        private long LRhFKK;
        private int LbkauN;
        private boolean LcesNe;
        private boolean REZOwe;
        private long RwSiHa;
        private Set<String> YDzbYD;
        private String YnzwDp;
        private IBehavioSecChunkConnector kItsmX;
        private Set<String> kPVTUw;
        private boolean kmPeKF;
        private boolean mHjYav;
        private boolean mdNYBB;
        private int nDxOBF;
        private boolean nGVkuQ;
        private IBehavioSecConnector nRkIda;
        private boolean nWEfrd;
        private boolean nXsqhs;
        private IBehavioSecFieldCallback ngGRzU;
        private Set<String> nwMMQP;
        private boolean tBiVVC;
        private boolean tidvFW;

        static {
            kdi(false);
        }

        private Builder() {
            this.nRkIda = null;
            this.mdNYBB = true;
            this.tBiVVC = true;
            this.tidvFW = true;
            this.mHjYav = false;
            this.nGVkuQ = false;
            this.REZOwe = false;
            this.nWEfrd = false;
            this.EHIJIA = false;
            this.nDxOBF = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.kmPeKF = false;
            this.LbkauN = 2;
            this.LcesNe = false;
            this.YDzbYD = new HashSet();
            this.GfkOGC = new HashSet();
            this.GAwODV = new HashSet();
            this.nwMMQP = new HashSet();
            this.LAziEk = new HashSet();
            this.kPVTUw = new HashSet();
            this.ngGRzU = null;
            this.kItsmX = null;
            this.LRhFKK = -1L;
            this.RwSiHa = -1L;
            this.JAKgvw = -1L;
            this.LEOclp = -1L;
            this.nXsqhs = false;
            this.DJJaJe = false;
            this.YnzwDp = kruLIP.intern();
            this.JEUBsV = false;
        }

        public static /* synthetic */ void kdi(boolean z) {
            kruLIP = IiikXx.NXZzvb("q\n", ((AnonymousClass1.WCwKVw >>> 16) & 65535) ^ 56772);
        }

        public BehavioSecCollector build() {
            return new BehavioSecCollector(this, null);
        }

        public Builder connector(IBehavioSecConnector iBehavioSecConnector) {
            this.nRkIda = iBehavioSecConnector;
            return this;
        }

        public Builder disableContextDataCollection() {
            this.nWEfrd = false;
            return this;
        }

        public Builder disableDeviceDataCollection() {
            this.nGVkuQ = false;
            return this;
        }

        public Builder disableFieldSuffix() {
            this.kmPeKF = true;
            return this;
        }

        public Builder disableHierarchyChangesListener() {
            this.mdNYBB = false;
            return this;
        }

        public Builder disableKeyboardDataCollection() {
            this.tBiVVC = false;
            return this;
        }

        public Builder disableLocationCollection() {
            this.REZOwe = false;
            return this;
        }

        public Builder disableTouchDataCollection() {
            this.tidvFW = false;
            return this;
        }

        public Builder enableInjectJavascriptCollector() {
            this.DJJaJe = true;
            return this;
        }

        public Builder enableLegacyTouchData() {
            this.mHjYav = true;
            return this;
        }

        public Builder enableLogging() {
            this.nDxOBF = 5;
            return this;
        }

        public Builder enableRawData() {
            this.EHIJIA = true;
            return this;
        }

        public Builder enableTagForBhsId() {
            this.JEUBsV = true;
            return this;
        }

        public Builder sendInChunks(IBehavioSecChunkConnector iBehavioSecChunkConnector, long j, long j2) {
            int i;
            this.kItsmX = iBehavioSecChunkConnector;
            this.LRhFKK = -1L;
            if (KSD > 4591) {
                this.RwSiHa = j;
                this.JAKgvw = j2;
                return this;
            }
            while (true) {
                int i2 = KSD;
                int i3 = i2 + 13;
                if (i3 != 51) {
                    if (i3 == 212) {
                        i = (i2 >> 27) * 33;
                        break;
                    }
                    if (i3 == 364) {
                        i = (i2 * 54) >> 123;
                        break;
                    }
                } else {
                    break;
                }
            }
            KSD = i;
            while (true) {
                KSD = ((KSD ^ 5178) >> 71) % FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
            }
        }

        public Builder setAdvancedConfig(long j, boolean z) {
            this.LEOclp = j;
            if ((VAu ^ 8590) == 0) {
                this.nXsqhs = z;
                return this;
            }
            if ((KSD ^ 4592) != 0) {
                while (true) {
                    int i = KSD;
                    int i2 = i + 26;
                    if (i2 != 41) {
                        if (i2 == 55) {
                            KSD = (i * 115) % 15;
                        }
                    }
                    KSD = (KSD + i) ^ 4232;
                }
            } else {
                while (VAu + 13 != 96) {
                }
                while (true) {
                    VAu = (VAu % FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) >> 82;
                }
            }
        }

        public Builder setPiiDataCollectionMode(int i) {
            this.LbkauN = i;
            return this;
        }

        public Builder useAnonymousMaskedCollection() {
            this.LcesNe = true;
            return this;
        }

        public Builder withExcludedActivities(Set<String> set) {
            this.nwMMQP = Collections.unmodifiableSet(set);
            return this;
        }

        public Builder withFieldCallback(IBehavioSecFieldCallback iBehavioSecFieldCallback) {
            this.ngGRzU = iBehavioSecFieldCallback;
            return this;
        }

        public Builder withIgnoredFields(Set<String> set) {
            this.kPVTUw = Collections.unmodifiableSet(set);
            return this;
        }

        public Builder withIncludedActivities(Set<String> set) {
            this.GAwODV = Collections.unmodifiableSet(set);
            return this;
        }

        public Builder withMaskedFields(Set<String> set) {
            this.GfkOGC = Collections.unmodifiableSet(set);
            return this;
        }

        public Builder withNormalFields(Set<String> set) {
            this.YDzbYD = Collections.unmodifiableSet(set);
            return this;
        }

        public Builder withWebFieldIdentifierAttribute(String str) {
            this.YnzwDp = str;
            return this;
        }

        public Builder withoutSendingActivities(Set<String> set) {
            this.LAziEk = Collections.unmodifiableSet(set);
            return this;
        }

        public Builder enableLogging(int i) {
            this.nDxOBF = i;
            return this;
        }

        public Builder sendInChunks(IBehavioSecChunkConnector iBehavioSecChunkConnector, long j) {
            this.kItsmX = iBehavioSecChunkConnector;
            this.LRhFKK = j;
            this.RwSiHa = -1L;
            this.JAKgvw = -1L;
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public /* synthetic */ BehavioSecCollector(Builder builder, AnonymousClass1 anonymousClass1) {
        this(builder);
    }
}
