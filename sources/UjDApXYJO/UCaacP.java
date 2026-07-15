package UjDApXYJO;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.camera.camera2.adapter.b0;
import com.behaviosec.android.BehavioSecCollector;
import com.behaviosec.android.IiikXx;
import com.behaviosec.android.LogBridge;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;

/* JADX INFO: loaded from: classes.dex */
class UCaacP extends OrientationEventListener {
    static final int EUDvKX = 180;
    static final int GZlSdz = 270;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String GcLHuN = null;
    static final int GdvgQW = 90;
    public static int LKa = 6273;
    static final int LTXWTI = 30;
    static final int LULARb = 3;
    static final int RxJZGh = 1;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RxcWuV = null;
    static final int YZviOt = 4;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cAIrUh = null;
    public static int cxU = 2424;
    static String mhfEnr = null;
    static final int mxhJiB = 360;
    static final int nclAWT = 2;
    private InZWHY cEMSuq;
    private CtGiez kChRnV;

    public enum InZWHY {
        UNKNOWN,
        PORTRAIT,
        PORTRAIT_UPSIDE_DOWN,
        LANDSCAPE_LEFT,
        LANDSCAPE_RIGHT;


        /* JADX INFO: Incorrect field signature: Lint; */
        static String DdpIFP = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String EfSGgX = null;
        public static int XGt = 3229;
        public static int cjf = 2712;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String cnQLRU;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String kjzUUI;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String mJKxfm;

        static {
            sBi(false);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            r4 = UjDApXYJO.UCaacP.InZWHY.cjf;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
        
            if ((UjDApXYJO.UCaacP.InZWHY.XGt ^ 3229) == 0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
        
            r0 = UjDApXYJO.UCaacP.InZWHY.XGt;
            r1 = r0 + 91;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        
            if (r1 == 28) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        
            if (r1 == 221) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
        
            UjDApXYJO.UCaacP.InZWHY.XGt = (r0 ^ 1610) % 96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
        
            UjDApXYJO.UCaacP.InZWHY.XGt = (UjDApXYJO.UCaacP.InZWHY.XGt % 63) % 38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
        
            UjDApXYJO.UCaacP.InZWHY.cjf = (r4 ^ 8001) % 58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
        
            if (UjDApXYJO.UCaacP.InZWHY.XGt > 3228) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
        
            r4 = UjDApXYJO.UCaacP.InZWHY.XGt;
            r0 = r4 + 52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
        
            if (r0 == 17) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
        
            if (r0 == 28) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
        
            if (r0 == 150) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
        
            UjDApXYJO.UCaacP.InZWHY.XGt = ((r4 ^ 4353) >> 105) ^ 2587;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
        
            r4 = (UjDApXYJO.UCaacP.InZWHY.XGt >> 17) * 98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
        
            UjDApXYJO.UCaacP.InZWHY.XGt = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
        
            r4 = (UjDApXYJO.UCaacP.InZWHY.XGt % 46) ^ 5296;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0095, code lost:
        
            r4 = (UjDApXYJO.UCaacP.InZWHY.XGt % 46) ^ 5296;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ void sBi(boolean r4) {
            /*
                Method dump skipped, instruction units count: 255
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.UCaacP.InZWHY.sBi(boolean):void");
        }
    }

    static {
        PSP(false);
        mhfEnr = RxcWuV;
    }

    public UCaacP(Context context, int i) {
        int i2;
        int i3;
        int i4;
        int iM;
        super(context, i);
        String strIntern = RxcWuV.intern();
        String strIntern2 = GcLHuN.intern();
        if (cxU <= 2423) {
            while (true) {
                int i5 = cxU;
                int i6 = i5 + 13;
                if (i6 == 96) {
                    while (true) {
                        cxU = ((cxU * 58) + i5) ^ 5442;
                    }
                } else if (i6 == 118) {
                    cxU = (i5 + i5) ^ 1447;
                    break;
                } else if (i6 == 251) {
                    cxU = (i5 % 84) * 37;
                    break;
                } else if (i6 == 256) {
                    break;
                }
            }
            while (true) {
                cxU = (cxU * 4) >> 17;
            }
        }
        int i7 = LKa;
        if (cxU <= 2423) {
            while (true) {
                int i8 = cxU;
                int i9 = i8 + 117;
                if (i9 != 17) {
                    if (i9 == 177) {
                        cxU = ((i8 >> 32) + i8) * FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS;
                        break;
                    }
                } else {
                    break;
                }
            }
            cxU = (cxU % 69) * 42;
        }
        if ((i7 ^ 6273) != 0) {
            if ((cxU ^ 2424) != 0) {
                while (true) {
                    int i10 = cxU;
                    int i11 = i10 + 39;
                    if (i11 == 31) {
                        cxU = (i10 * FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) >> 21;
                    } else if (i11 != 106) {
                        if (i11 == 241) {
                            iM = b0.m(i10, 41, 99, 6);
                            break;
                        } else if (i11 == 396) {
                            iM = i10 ^ 3680;
                            break;
                        }
                    }
                    cxU = (cxU * 81) % 20;
                }
                cxU = iM;
            }
            do {
                i2 = LKa;
                if (cxU <= 2423) {
                    do {
                        i3 = cxU;
                    } while (i3 + 104 != 46);
                    while (true) {
                        cxU = (cxU ^ 2683) + i3;
                    }
                }
            } while (i2 + 13 != 99);
            while (true) {
                int i12 = LKa;
                if (cxU <= 2423) {
                    break;
                } else {
                    LKa = ((i12 * 126) >> 51) + i2;
                }
            }
            do {
                i4 = cxU;
            } while (i4 + 65 != 86);
            while (true) {
                cxU = ((cxU % 39) + i4) >> 2;
            }
        } else {
            if ((cxU ^ 2424) == 0) {
                LogBridge.d(strIntern, String.format(strIntern2, context, Integer.valueOf(i)));
                return;
            }
            while (true) {
                int i13 = cxU;
                int i14 = i13 + 26;
                if (i14 != 45) {
                    if (i14 == 78) {
                        cxU = (i13 * 44) % 19;
                    } else if (i14 != 179) {
                    }
                    cxU = (cxU % 105) * 2597;
                }
                cxU = (cxU ^ 1665) * 96;
            }
        }
    }

    public static /* synthetic */ void PSP(boolean z) {
        int i;
        int i2;
        RxcWuV = IiikXx.NXZzvb("6\u009a\u001b%Ø\\\u0010eôG\u0084d\u0017Ãý\\»õÀ", 0);
        int i3 = BehavioSecCollector.AnonymousClass1.pVqvjR;
        if (cxU <= 2423) {
            while (true) {
                i2 = cxU;
                int i4 = i2 + 13;
                if (i4 == 80) {
                    while (true) {
                        cxU = ((cxU ^ 1485) >> 26) % 11;
                    }
                } else if (i4 != 198) {
                    if (i4 == 257) {
                        cxU = ((i2 + i2) >> 19) * 44;
                        break;
                    } else if (i4 == 399) {
                        cxU = (i2 >> 17) + i2 + i2;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                cxU = (cxU >> 18) + i2;
            }
        }
        int i5 = i3 & 65535;
        if (LKa > 6272) {
            GcLHuN = IiikXx.uwTqVV("G\u001ag`Ð3ÔâhãhnÒ}°¨4\fyV\u0085\u001a.ï", i5 ^ 7103);
            cAIrUh = IiikXx.xXYjpf("\u008d%å\u009cì\u00864\u008b\u008b';yCx:ÆÜ\\ÿz\u00152dè\u0016&x#y'\"ùç\u009c°+AoÚ°æ\u0097H\u0013)", 54);
            return;
        }
        if (cxU > 2423) {
            while (true) {
                int i6 = LKa;
                int i7 = i6 + 13;
                if (i7 == 78) {
                    do {
                        LKa = (LKa >> 18) + i6;
                    } while (cxU > 2423);
                    while (cxU + 39 != 49) {
                    }
                    while (true) {
                        cxU >>= 5;
                    }
                } else if (i7 == 190) {
                    LKa = ((i6 >> 11) % 77) >> 47;
                    if (cxU <= 2423) {
                        break;
                    }
                }
            }
        }
        do {
            int i8 = cxU;
            i = i8 + 26;
            if (i != 69) {
                if (i == 261) {
                    cxU = ((i8 >> 60) ^ 4603) * 25;
                } else if (i == 357) {
                    while (true) {
                        cxU = (cxU >> 11) % 7;
                    }
                }
            }
            while (true) {
                cxU >>= 7;
            }
        } while (i != 457);
        while (true) {
            cxU = (cxU % 71) ^ 5418;
        }
    }

    public static InZWHY YjlwsA(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? InZWHY.UNKNOWN : InZWHY.LANDSCAPE_RIGHT : InZWHY.LANDSCAPE_LEFT : InZWHY.PORTRAIT_UPSIDE_DOWN : InZWHY.PORTRAIT;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        InZWHY inZWHY = InZWHY.UNKNOWN;
        if (i == -1) {
            return;
        }
        int i6 = i % ((BehavioSecCollector.AnonymousClass1.rvzArc & 65535) ^ 8448);
        if (i6 > ((BehavioSecCollector.AnonymousClass1.MUPKpU & 65535) ^ 64860) || i6 < (((BehavioSecCollector.AnonymousClass1.nZAVfB >>> 8) & 255) ^ 116)) {
            inZWHY = InZWHY.PORTRAIT;
            if ((LKa ^ 6273) != 0) {
                if ((cxU ^ 2424) != 0) {
                    do {
                        i4 = cxU;
                        i5 = i4 + 65;
                        if (i5 == 3) {
                            while (true) {
                                cxU = (cxU % 48) * 74;
                            }
                        }
                    } while (i5 != 96);
                    while (true) {
                        cxU = b0.k(cxU, 13, i4, i4);
                    }
                } else {
                    do {
                        int i7 = LKa;
                        i2 = i7 + 52;
                        if (i2 == 64) {
                            LKa = (i7 * 8395) % 115;
                        } else if (i2 == 167) {
                            while (true) {
                                LKa = ((LKa ^ 2409) % 84) + i7;
                                if (cxU <= 2423) {
                                    do {
                                        i3 = cxU;
                                    } while (i3 + 169 != 31);
                                    cxU = (i3 * 124) + i3;
                                }
                            }
                        }
                    } while (i2 != 301);
                    while (true) {
                        LKa = (LKa * 105) >> 17;
                    }
                }
            }
        } else if (Math.abs(i6 - (((BehavioSecCollector.AnonymousClass1.hRUZPc >>> 16) & 255) ^ 197)) < (((BehavioSecCollector.AnonymousClass1.pVqvjR >>> 16) & 255) ^ 166)) {
            inZWHY = InZWHY.LANDSCAPE_RIGHT;
        } else if (Math.abs(i6 - (((BehavioSecCollector.AnonymousClass1.pEzAPf >>> 16) & 65535) ^ 10645)) < (((BehavioSecCollector.AnonymousClass1.SSPjZf >>> 24) & 255) ^ 72)) {
            inZWHY = InZWHY.PORTRAIT_UPSIDE_DOWN;
        } else if (Math.abs(i6 - 270) < (((BehavioSecCollector.AnonymousClass1.IbcNP >>> 24) & 255) ^ 203)) {
            inZWHY = InZWHY.LANDSCAPE_LEFT;
        }
        if (inZWHY == InZWHY.UNKNOWN || this.cEMSuq == inZWHY) {
            return;
        }
        LogBridge.d(RxcWuV.intern(), String.format(cAIrUh.intern(), Integer.valueOf(i6), Integer.valueOf(inZWHY.ordinal()), Integer.valueOf(this.cEMSuq.ordinal())));
        synchronized (this) {
            try {
                CtGiez ctGiez = this.kChRnV;
                if (ctGiez != null) {
                    ctGiez.GRQrMh("O".intern(), inZWHY.ordinal());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.cEMSuq = inZWHY;
    }

    public void set(CtGiez ctGiez, int i) {
        synchronized (this) {
            this.kChRnV = ctGiez;
            this.cEMSuq = YjlwsA(i);
        }
    }
}
