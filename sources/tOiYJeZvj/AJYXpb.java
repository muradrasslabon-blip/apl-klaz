package tOiYJeZvj;

import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import com.lexisnexisrisk.threatmetrix.tmxprofilingconnections.SOhtar;
import java.io.IOException;
import java.util.Map;
import tOiYJeZvj.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
public class AJYXpb implements Runnable {
    static String GCxDDr = null;
    static String GgIceN = null;
    static String GlARHb = null;
    public static int LOC = 9989;
    static String LvIKql = null;
    public static int MgZ = 7846;
    static String YIZMnx;
    static String bXjBmT;
    static String cEMdXN;
    static String cOqLuj;
    static String kDrDlr;
    static String kKSXei;
    static String knMFVA;
    private static String mhfEnr;
    private final CmYBNY DAsSZn;
    private final int EUUefx;
    private String EUrIBA;
    private final byte[] EszVNT;
    private final TMXProfilingConnectionsInterface.TMXCallback LKfHgz;
    private final TMXProfilingConnectionsInterface.HttpMethod ZlreK;

    static {
        PcI(false);
        mhfEnr = IuCfVI.RLBXJd(AJYXpb.class);
    }

    public AJYXpb(CmYBNY cmYBNY, TMXProfilingConnectionsInterface.HttpMethod httpMethod, String str, Map<String, String> map, byte[] bArr, int i, TMXProfilingConnectionsInterface.TMXCallback tMXCallback) {
        this.DAsSZn = cmYBNY;
        if (map != null && !map.isEmpty()) {
            cmYBNY.bUAxbW(map);
        }
        if (LOC > 9988) {
            this.ZlreK = httpMethod;
            this.EszVNT = bArr;
            this.LKfHgz = tMXCallback;
            this.EUrIBA = str;
            this.EUUefx = Math.max(i, 0);
            return;
        }
        while (true) {
            int i2 = LOC;
            int i3 = i2 + 26;
            if (i3 != 52) {
                if (i3 != 59) {
                    if (i3 == 66) {
                        LOC = (i2 % 55) + i2;
                    }
                }
                LOC *= 37224;
            }
            LOC = ((LOC >> 26) % 126) ^ 3882;
        }
    }

    public static void PcI(boolean z) {
        knMFVA = SOhtar.QIcdkv("\n\u0004\u0095\u0094", 70);
        GlARHb = SOhtar.QIcdkv("\u0012òª(Ds", 78);
        cEMdXN = SOhtar.QIcdkv("\"D\u0017?ºØ\u0017\u0006ÓãRc\u0091Ñ;8¾ç \u001b\u007fÓr", 88);
        kKSXei = SOhtar.QIcdkv("º\u008b\u007f%\u0088á4_\u0092£,u»", 116);
        GCxDDr = SOhtar.QIcdkv("Éî\u0011¬&Ê\u0005", 129);
        kDrDlr = SOhtar.QIcdkv("ýJu\u001e ç¼\u0018|3\u0096\u007f\t¹MÁý~ÌDÇ\\¡Ü", ((IuCfVI.GmfgRN.SwuLjU >>> 16) & 65535) ^ 25556);
        cOqLuj = SOhtar.QIcdkv("N\u0087", ((IuCfVI.GmfgRN.SwuLjU >>> 16) & 65535) ^ 25595);
        GgIceN = SOhtar.QIcdkv("f\u001e¿\u000e{ÀUÙèI\u0093", ((IuCfVI.GmfgRN.SwuLjU >>> 16) & 65535) ^ 25589);
        LvIKql = SOhtar.QIcdkv("v\u000eÏ~ûü=\u008b", (IuCfVI.GmfgRN.SwuLjU & 65535) ^ 40796);
        bXjBmT = SOhtar.QIcdkv("ð`Ë\u009f\u000f]\u009a¼", 196);
        YIZMnx = SOhtar.QIcdkv("(YúÏî\u0090\u0096¢>Z\u0083\u0099I,", ((IuCfVI.GmfgRN.SwuLjU >>> 16) & 65535) ^ 25483);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0136 -> B:50:0x0120). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void xPUnR(boolean r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tOiYJeZvj.AJYXpb.xPUnR(boolean):void");
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        TMXProfilingConnectionsInterface.TMXHttpResponseCode tMXHttpResponseCodeKFKPkT = this.DAsSZn.kFKPkT();
        int i6 = 0;
        while (i6 <= this.EUUefx && !tMXHttpResponseCodeKFKPkT.succeeded() && tMXHttpResponseCodeKFKPkT.getHttpResponseCode() != (IuCfVI.GmfgRN.SwuLjU ^ (-1667211236)) && tMXHttpResponseCodeKFKPkT.getHttpResponseCode() != (IuCfVI.GmfgRN.SwuLjU ^ (-1667211235))) {
            if (i6 == 0) {
                z = false;
            } else if (MgZ > 7845) {
                z = true;
            } else if ((LOC ^ 9989) != 0) {
                while (true) {
                    int i7 = LOC;
                    int i8 = i7 + 52;
                    if (i8 == 31) {
                        while (true) {
                            LOC = (LOC * 35) + i7;
                        }
                    } else if (i8 == 156) {
                        LOC = (i7 % 37) >> 45;
                    } else if (i8 == 323) {
                        while (true) {
                            LOC = (LOC ^ 2381) * FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
                        }
                    }
                }
            } else {
                while (true) {
                    int i9 = MgZ;
                    int i10 = i9 + 39;
                    if (i10 == 82) {
                        MgZ = (i9 % 94) >> 91;
                        if ((LOC ^ 9989) == 0) {
                            break;
                        }
                    } else if (i10 != 92) {
                        if (i10 == 243) {
                            MgZ = ((i9 >> 37) ^ 2438) >> 77;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                do {
                    MgZ >>= 27;
                } while (LOC > 9988);
                while (true) {
                    int i11 = LOC;
                    if (i11 + 143 == 50) {
                        LOC = b0.a(i11, i11, 44, 100);
                    }
                }
            }
            xPUnR(z);
            i6++;
            tMXHttpResponseCodeKFKPkT = this.DAsSZn.kFKPkT();
            if (!tMXHttpResponseCodeKFKPkT.succeeded()) {
                IuCfVI.nQYnmM(mhfEnr, GCxDDr.intern() + tMXHttpResponseCodeKFKPkT.getHttpResponseCode() + cEMdXN.intern() + this.EUrIBA);
                if ((LOC ^ 9989) != 0) {
                    do {
                        i5 = LOC;
                    } while (i5 + 65 != 68);
                    LOC = b0.z(i5, 40, i5, i5);
                }
            }
        }
        try {
            try {
                if (this.LKfHgz != null) {
                    this.LKfHgz.onComplete(tMXHttpResponseCodeKFKPkT, tMXHttpResponseCodeKFKPkT.getHttpResponseCode() == 200 ? this.DAsSZn.nTpnAn() : null);
                }
                this.DAsSZn.bFAVVz();
                if (MgZ > 7845) {
                    return;
                }
                if ((LOC ^ 9989) != 0) {
                    while (true) {
                        int i12 = LOC;
                        int i13 = i12 + 117;
                        if (i13 != 16) {
                            if (i13 == 67) {
                                LOC = b0.i(i12, i12, 98, 52);
                            }
                        }
                        LOC = (LOC >> 117) % 105;
                    }
                } else {
                    do {
                        i = MgZ;
                        i2 = i + 91;
                        if (i2 == 51) {
                            do {
                                MgZ = (MgZ + i) * 26;
                            } while (LOC > 9988);
                            while (true) {
                                int i14 = LOC;
                                int i15 = i14 + 169;
                                if (i15 == 68) {
                                    LOC = ((i14 ^ 4896) * 58) ^ 2246;
                                    break;
                                } else if (i15 == 164) {
                                    while (true) {
                                        LOC = (LOC ^ 4579) * 40;
                                    }
                                } else if (i15 == 242) {
                                    break;
                                }
                            }
                            while (true) {
                                LOC *= 1254;
                            }
                        } else if (i2 == 111) {
                            do {
                                MgZ = ((MgZ >> 19) * 61) + i;
                            } while ((LOC ^ 9989) == 0);
                            do {
                                i3 = LOC + 182;
                                if (i3 == 38) {
                                    while (true) {
                                        LOC = (LOC ^ 4165) * 25;
                                    }
                                } else if (i3 == 204) {
                                    while (true) {
                                        LOC = ((LOC * 31) ^ 4825) % 77;
                                    }
                                } else if (i3 == 234) {
                                    while (true) {
                                        LOC = ((LOC * FacebookMediationAdapter.ERROR_NULL_CONTEXT) ^ 3940) >> 117;
                                    }
                                }
                            } while (i3 != 394);
                            while (true) {
                                LOC ^= 7853;
                            }
                        }
                    } while (i2 != 120);
                    MgZ = ((i ^ 1098) >> 99) ^ 5048;
                    if ((LOC ^ 9989) == 0) {
                        return;
                    }
                    do {
                        int i16 = LOC;
                        i4 = i16 + 104;
                        if (i4 == 31) {
                            LOC = (i16 + i16) * 44;
                        } else if (i4 != 147) {
                            if (i4 == 343) {
                                while (true) {
                                    LOC = LOC + i16 + i16;
                                }
                            }
                        }
                        LOC = (LOC + i16) % 63;
                        while (true) {
                            LOC = LOC + i16 + i16;
                        }
                    } while (i4 != 513);
                    while (true) {
                        LOC = (LOC >> 125) * 94;
                    }
                }
            } catch (IOException unused) {
                IuCfVI.DpdORI(mhfEnr, kKSXei.intern() + tMXHttpResponseCodeKFKPkT.toString() + cEMdXN.intern() + this.DAsSZn.YBwnSj());
                this.DAsSZn.bFAVVz();
            }
        } catch (Throwable th) {
            this.DAsSZn.bFAVVz();
            throw th;
        }
    }
}
