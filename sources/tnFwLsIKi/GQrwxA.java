package tnFwLsIKi;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import com.lexisnexisrisk.threatmetrix.YBvUkc;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.bouncycastle.pqc.crypto.util.a;
import tnFwLsIKi.AptETI;
import tnFwLsIKi.IuCfVI;
import tnFwLsIKi.QBglKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class GQrwxA {
    private static String RKPRWr = null;
    private static String bMFzEG = null;
    private static String mhfEnr = null;
    static String mqEhAf = null;
    static String qTrRE = null;
    public static int zcU = 6887;
    public static int zpH;

    public static class AbzPuV {
        public static int Dwm = 6652;
        static String EMUBNQ = null;
        static String ctcjwj = null;
        public static int naJ = 4542;
        private PackageManager JhfUdQ;

        static {
            QDG(false);
        }

        public AbzPuV(Context context) {
            int i;
            this.JhfUdQ = null;
            if (!EjVMgU.GDjkbf) {
                return;
            }
            try {
                this.JhfUdQ = context.getPackageManager();
            } catch (SecurityException e) {
                IuCfVI.GmfgRN.mYeRWN(GQrwxA.mhfEnr, ctcjwj.intern() + e.toString());
                EEGcMQ.bVDRfE(e);
                MkRZuc.tSidvx().RkvKkW(e);
                if ((naJ ^ 4542) == 0) {
                    return;
                }
                do {
                    int i2 = naJ;
                    i = i2 + 13;
                    if (i == 71) {
                        naJ = (i2 >> 22) >> 74;
                        return;
                    }
                } while (i != 202);
                while (true) {
                    naJ = ((naJ ^ 2164) * 36) ^ 5149;
                }
            } catch (Exception e2) {
                a.d(e2, GQrwxA.mhfEnr, e2);
            }
        }

        public static void QDG(boolean z) {
            int i;
            int i2;
            int i3;
            int i4;
            EMUBNQ = YBvUkc.xXYjpf("sq¼ÒÞ\u001fi{\u0082æ±°[\u0019pS\u0084\u000e7\u0086\fF\u0086\u0096Â\f\u001f", 156);
            int i5 = AptETI.WATvjz.pshZuY;
            if ((naJ ^ 4542) != 0) {
                while (true) {
                    int i6 = naJ;
                    int i7 = i6 + 78;
                    if (i7 == 72) {
                        i4 = ((i6 >> 49) ^ 3383) >> 58;
                        break;
                    } else if (i7 == 91) {
                        i4 = ((i6 * 15) >> 46) % 33;
                        break;
                    }
                }
                naJ = i4;
            }
            if (Dwm <= 6651) {
                if (naJ <= 4541) {
                    do {
                        i3 = naJ;
                    } while (i3 + 26 != 75);
                    naJ = (i3 >> 2) + i3 + i3;
                }
                while (true) {
                    i2 = Dwm;
                    int i8 = i2 + 13;
                    if (i8 == 73) {
                        Dwm = (i2 % 75) >> 47;
                    } else if (i8 == 103) {
                        break;
                    }
                }
                Dwm = ((i2 * 12) + i2) >> 82;
                if ((naJ ^ 4542) != 0) {
                    while (true) {
                        int i9 = naJ;
                        int i10 = i9 + 13;
                        if (i10 == 92) {
                            naJ = ((i9 >> 84) % 80) ^ 1739;
                            break;
                        } else if (i10 == 113) {
                            break;
                        }
                    }
                    while (true) {
                        naJ = ((naJ * 64) >> 1) ^ 1219;
                    }
                }
            }
            int i11 = (i5 >>> 16) & 65535;
            if (naJ > 4541) {
                ctcjwj = YBvUkc.TRcVXj("ëñ Yayñº³\t(\u0013^aí\u009aÚ»\u009b|Q\u008bá\u009eûÃî\u0010`L²¤", i11 ^ 56789);
                return;
            }
            while (true) {
                i = naJ;
                int i12 = i + 91;
                if (i12 == 57) {
                    break;
                } else if (i12 == 252) {
                    naJ = i * 7857;
                }
            }
            while (true) {
                naJ = ((naJ ^ 1034) + i) ^ 2177;
            }
        }

        public boolean GLlkMO(String str, int i) {
            PackageManager packageManager;
            int i2;
            if (!EjVMgU.GDjkbf || !EjVMgU.DPPxeF || (packageManager = this.JhfUdQ) == null) {
                return false;
            }
            try {
                packageManager.getPackageInfo(str, i);
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                IuCfVI.GmfgRN.DpdORI(GQrwxA.mhfEnr, EMUBNQ.intern(), str, e);
                if (Dwm > 6651) {
                    return false;
                }
                do {
                    i2 = Dwm;
                } while (i2 + 13 != 56);
                Dwm = (i2 >> 20) ^ 1612;
                return false;
            } catch (SecurityException e2) {
                IuCfVI.GmfgRN.mYeRWN(GQrwxA.mhfEnr, ctcjwj.intern() + e2.toString());
                EEGcMQ.bVDRfE(e2);
                MkRZuc.tSidvx().RkvKkW(e2);
                if ((Dwm ^ 6652) == 0) {
                    return false;
                }
                if (naJ <= 4541) {
                    while (true) {
                        int i3 = naJ;
                        int i4 = i3 + 26;
                        if (i4 == 47) {
                            naJ = ((i3 >> 8) + i3) >> 70;
                        } else {
                            if (i4 == 152) {
                                naJ = i3 ^ 7500;
                                break;
                            }
                            if (i4 == 177) {
                                break;
                            }
                        }
                    }
                    while (true) {
                        naJ = ((naJ >> FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % 39) >> 63;
                    }
                }
                do {
                    i2 = Dwm;
                } while (i2 + 13 != 56);
                Dwm = (i2 >> 20) ^ 1612;
                return false;
            } catch (Exception e3) {
                a.d(e3, GQrwxA.mhfEnr, e3);
                return false;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:111:0x00b0, code lost:
        
            tnFwLsIKi.GQrwxA.AbzPuV.naJ = (tnFwLsIKi.GQrwxA.AbzPuV.naJ % 27) ^ 1907;
         */
        /* JADX WARN: Removed duplicated region for block: B:143:0x00e8 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean YmZeNa() {
            /*
                Method dump skipped, instruction units count: 368
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.AbzPuV.YmZeNa():boolean");
        }

        public boolean YzrQtb(String str, String str2) {
            PackageManager packageManager;
            int i;
            int i2;
            boolean z = false;
            if (EjVMgU.Gkcnfn && (packageManager = this.JhfUdQ) != null) {
                try {
                    if (packageManager.checkPermission(str, str2) == 0) {
                        z = true;
                    }
                } catch (SecurityException e) {
                    IuCfVI.GmfgRN.mYeRWN(GQrwxA.mhfEnr, ctcjwj.intern() + e.toString());
                    EEGcMQ.bVDRfE(e);
                    MkRZuc.tSidvx().RkvKkW(e);
                    if (Dwm <= 6651) {
                        if (naJ <= 4541) {
                            do {
                                i = naJ;
                                i2 = i + 52;
                                if (i2 == 98) {
                                    while (true) {
                                        naJ = ((naJ >> 59) >> 21) + i;
                                    }
                                }
                            } while (i2 != 113);
                            while (true) {
                                naJ = ((naJ + i) >> 26) ^ 1243;
                            }
                        } else {
                            while (Dwm + 13 != 98) {
                            }
                            while (true) {
                                Dwm = ((Dwm ^ 3086) % 64) >> 95;
                            }
                        }
                    }
                } catch (Exception e2) {
                    a.d(e2, GQrwxA.mhfEnr, e2);
                }
            }
            if (!z) {
                EEGcMQ.bVDRfE(str);
            }
            return z;
        }
    }

    public static class BVkWQc {
        public static int Mkk = 0;
        public static int VUL = 6189;
        static String nPPMGZ;
        static String nglSBj;
        private PackageInfo RYcMWd;

        static {
            int i;
            if ((6189 ^ 6189) == 0) {
                Mkk = 9123;
                NLU(false);
                return;
            }
            while (true) {
                i = VUL;
                int i2 = i + 13;
                if (i2 != 32) {
                    if (i2 == 193) {
                        VUL = b0.y(i, i, 63, i);
                        break;
                    } else if (i2 != 359) {
                        if (i2 == 446) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
            VUL = b0.r(VUL, i, i, i);
            VUL = ((VUL >> 123) + i) % 25;
            while (true) {
                VUL = (VUL * 112) + i;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00e5 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public BVkWQc(android.content.Context r2, java.lang.String r3, int r4) {
            /*
                Method dump skipped, instruction units count: 248
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.BVkWQc.<init>(android.content.Context, java.lang.String, int):void");
        }

        public static void NLU(boolean z) {
            nPPMGZ = YBvUkc.xXYjpf("z\\\u0080ì·\u001bcr+Û\u009dþ\u0092\r\u008aú\rÃ\u008b\u0018EB\u008c\u009fkÑ\u0093", 31);
            nglSBj = YBvUkc.TRcVXj("cyØ±\u0089ñ\u0099\u0002Kq \u008b¦ùu22\u0093£Ô\u0099ãi\u0006C;\u0006è\u0098\u0014jL", ((AptETI.WATvjz.pshZuY >>> 16) & 65535) ^ 56397);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public java.lang.String ETVCeI() {
            /*
                r2 = this;
                boolean r0 = tnFwLsIKi.GQrwxA.EjVMgU.YTlnNw()
                if (r0 == 0) goto L45
                android.content.pm.PackageInfo r2 = r2.RYcMWd
                int r0 = tnFwLsIKi.GQrwxA.BVkWQc.VUL
                r0 = r0 ^ 6189(0x182d, float:8.673E-42)
                if (r0 == 0) goto L40
            Le:
                int r0 = tnFwLsIKi.GQrwxA.BVkWQc.VUL
                int r2 = r0 + 26
                r1 = 18
                if (r2 == r1) goto L2c
                r1 = 214(0xd6, float:3.0E-43)
                if (r2 == r1) goto L27
                r1 = 300(0x12c, float:4.2E-43)
                if (r2 == r1) goto L23
                r1 = 318(0x13e, float:4.46E-43)
                if (r2 == r1) goto L36
                goto Le
            L23:
                int r2 = r0 + r0
                int r2 = r2 + r0
                goto L3d
            L27:
                int r2 = r0 * 50
                int r2 = r2 >> 87
                goto L3d
            L2c:
                int r2 = tnFwLsIKi.GQrwxA.BVkWQc.VUL
                int r2 = r2 * 56
                r2 = r2 ^ 5435(0x153b, float:7.616E-42)
                int r2 = r2 % 107
                tnFwLsIKi.GQrwxA.BVkWQc.VUL = r2
            L36:
                int r2 = tnFwLsIKi.GQrwxA.BVkWQc.VUL
                int r2 = r2 * 104
                int r2 = r2 + r0
                int r2 = r2 >> 101
            L3d:
                tnFwLsIKi.GQrwxA.BVkWQc.VUL = r2
                goto L2c
            L40:
                if (r2 == 0) goto L45
                java.lang.String r2 = r2.versionName
                return r2
            L45:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.BVkWQc.ETVCeI():java.lang.String");
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x00f2 -> B:66:0x00ea). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public int RGwmiD() {
            /*
                Method dump skipped, instruction units count: 352
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.BVkWQc.RGwmiD():int");
        }
    }

    public static class CDfEzI {
        static String DIFXuH = null;
        static String DXbEPW = null;
        static String EEMxaz = null;
        static String EIejaz = null;
        private static final boolean EONkFP;
        static String EYrzcw = null;
        static String GwGfCq = null;
        public static int HOA = 4012;
        static String JKpjBE = null;
        static String LVTcsp = null;
        private static final boolean LYghIL;
        public static int Lcw = 4657;
        static String LfNglu;
        static String LgqOfg;
        private static String Lhjjir;
        private static final boolean RSAJRW;
        static String RgCGKa;
        static String RlQgtq;
        static String VfAIb;
        private static String YcEsbr;
        private static String YdSNZZ;
        static String bOXKzK;
        private static String cGZeLA;
        static String cKvFvu;
        static String cSsdCK;
        private static final boolean kZGhbc;
        private static final boolean kpxbpU;
        private static final boolean kthdCM;
        static String mKebnM;
        static String mPqOjE;
        private static String mrEtnK;
        private static final boolean naqzSr;
        private static final boolean ndkSsX;
        static String nkGdNw;
        static String nvXMpt;
        private static final boolean tKlveE;

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00b6 -> B:36:0x00a4). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        static {
            /*
                Method dump skipped, instruction units count: 1571
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.CDfEzI.<clinit>():void");
        }

        private CDfEzI() {
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public static java.lang.String EpPUPc(android.content.ContentResolver r6, java.lang.String r7) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.CDfEzI.EpPUPc(android.content.ContentResolver, java.lang.String):java.lang.String");
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x00f3 -> B:51:0x00cf). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public static java.lang.String LUJbBh(android.content.ContentResolver r6) {
            /*
                Method dump skipped, instruction units count: 384
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.CDfEzI.LUJbBh(android.content.ContentResolver):java.lang.String");
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public static void TVm(boolean r5) {
            /*
                Method dump skipped, instruction units count: 290
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.CDfEzI.TVm(boolean):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:56:0x00db, code lost:
        
            if (tnFwLsIKi.GQrwxA.CDfEzI.Lcw > 4656) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00fb, code lost:
        
            tnFwLsIKi.GQrwxA.CDfEzI.Lcw = (tnFwLsIKi.GQrwxA.CDfEzI.Lcw + r5) * 114;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x0106, code lost:
        
            if ((tnFwLsIKi.GQrwxA.CDfEzI.HOA ^ 4012) == 0) goto L91;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.String krhLNt(android.content.ContentResolver r5, java.lang.String r6) {
            /*
                Method dump skipped, instruction units count: 295
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.CDfEzI.krhLNt(android.content.ContentResolver, java.lang.String):java.lang.String");
        }
    }

    public static class CMvmXD {
        public static int HDW = 2681;
        public static int UaN = 3941;
        private ApplicationInfo GEPbHC;

        public CMvmXD(WGDMRJ wgdmrj) {
            int i;
            int i2;
            if ((UaN ^ 3941) != 0) {
                while (true) {
                    int i3 = UaN;
                    int i4 = i3 + 39;
                    if (i4 != 26) {
                        if (i4 == 123) {
                            UaN *= 4440;
                        } else {
                            if (i4 == 298) {
                                i2 = (i3 ^ 4710) >> 58;
                            } else if (i4 == 421) {
                                i2 = (i3 ^ 4783) + i3 + i3;
                            }
                            UaN = i2;
                        }
                    }
                    UaN = b0.l(UaN, 45, 69, i3);
                    UaN *= 4440;
                }
            } else {
                this.GEPbHC = null;
                if (!EjVMgU.GmCLAO) {
                    return;
                }
                if (UaN <= 3940) {
                    while (true) {
                        i = UaN;
                        int i5 = i + 26;
                        if (i5 == 33) {
                            UaN = (i * 95) + i;
                            break;
                        } else if (i5 == 82) {
                            while (true) {
                                UaN = ((UaN % 22) >> 92) >> 122;
                            }
                        } else if (i5 == 226) {
                            break;
                        } else if (i5 == 403) {
                            UaN = (i ^ 5398) + i;
                        }
                    }
                    UaN = UaN + i + i;
                }
                if (!EjVMgU.DSehVk) {
                    return;
                }
                if ((UaN ^ 3941) == 0) {
                    this.GEPbHC = wgdmrj.GIRFXE.getApplicationInfo();
                    return;
                }
                while (true) {
                    int i6 = UaN;
                    int i7 = i6 + 52;
                    if (i7 == 79) {
                        UaN = ((i6 + i6) ^ 1312) % 126;
                    } else if (i7 == 167) {
                        UaN = ((i6 ^ 1641) % 11) % 21;
                        break;
                    } else if (i7 == 225) {
                        break;
                    }
                }
                while (true) {
                    UaN = ((UaN % 61) % 48) ^ 3649;
                }
            }
        }

        public String DaPDnQ() {
            ApplicationInfo applicationInfo = this.GEPbHC;
            return applicationInfo != null ? applicationInfo.sourceDir : "".intern();
        }

        public int JfeHWJ() {
            ApplicationInfo applicationInfo = this.GEPbHC;
            if (applicationInfo != null) {
                return applicationInfo.flags;
            }
            return 0;
        }

        public String LhJBOM() {
            ApplicationInfo applicationInfo = this.GEPbHC;
            return applicationInfo != null ? applicationInfo.dataDir : "".intern();
        }

        public String YPRYqd() {
            ApplicationInfo applicationInfo = this.GEPbHC;
            return applicationInfo != null ? applicationInfo.nativeLibraryDir : "".intern();
        }

        public int kkfFqp() {
            ApplicationInfo applicationInfo = this.GEPbHC;
            if (applicationInfo != null) {
                return applicationInfo.uid;
            }
            return -1;
        }

        public String ntTvxg() {
            ApplicationInfo applicationInfo = this.GEPbHC;
            return applicationInfo != null ? applicationInfo.packageName : "".intern();
        }
    }

    public static class EjVMgU {
        private static final boolean DPPxeF;
        private static final boolean DSehVk;
        static String EegJRj = null;
        private static final boolean GDjkbf;
        private static final boolean Gkcnfn;
        private static final boolean GmCLAO;
        public static int LXQ = 1835;
        private static final boolean LuwOED;
        private static final boolean RErUcM;
        static final int YhgbAF;
        public static int cMG = 6634;
        static String cVUQjT;
        static final int cdUQKv;
        static String kegGMF;
        private static String krpcwv;

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x01cb -> B:117:0x01d2). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        static {
            /*
                Method dump skipped, instruction units count: 1223
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.EjVMgU.<clinit>():void");
        }

        private EjVMgU() {
        }

        public static void Mzq(boolean z) {
            int i;
            EegJRj = YBvUkc.uwTqVV("ñ\u0018µXgÌcâ÷\u0001«0mû\u0090", 238);
            if ((LXQ ^ 1835) != 0) {
                while (true) {
                    int i2 = LXQ;
                    int i3 = i2 + 26;
                    if (i3 == 45) {
                        while (true) {
                            LXQ = ((LXQ >> 53) + i2) % 69;
                        }
                    } else if (i3 == 187) {
                        LXQ = b0.p(i2, i2, i2, 77);
                        break;
                    } else if (i3 == 212) {
                        break;
                    }
                }
                while (true) {
                    LXQ = ((LXQ ^ 3799) % 58) >> 120;
                }
            } else {
                kegGMF = YBvUkc.xXYjpf("\u0094ÃÏØËXLÈ\u0085Ê ", 240);
                if (LXQ <= 1834) {
                    while (true) {
                        i = LXQ;
                        int i4 = i + 13;
                        if (i4 == 97) {
                            LXQ = (i >> 65) % 87;
                        } else if (i4 == 227) {
                            LXQ = ((i * 119) >> 10) * 94;
                            break;
                        } else if (i4 == 344) {
                            while (true) {
                                LXQ = ((LXQ + i) % 83) ^ 4819;
                            }
                        } else if (i4 == 372) {
                            break;
                        }
                    }
                    while (true) {
                        LXQ = ((LXQ + i) % 32) ^ 1219;
                    }
                } else {
                    int i5 = AptETI.WATvjz.viPzNA & 65535;
                    if (LXQ > 1834) {
                        cVUQjT = YBvUkc.TRcVXj("5ÙÖ\r«ê\u0085Ïª¹y", i5 ^ 32663);
                    } else {
                        while (LXQ + 39 != 50) {
                        }
                        while (true) {
                            LXQ = (LXQ >> 18) % 78;
                        }
                    }
                }
            }
        }
    }

    public static class IdMRJj {
        static String DNNZXn = null;
        static String DRNErL = null;
        static String DrCLsU = null;
        public static int FKv = 9877;
        private static final boolean GJUfkp;
        static String GMgkkR = null;
        static String GzgXQO = null;
        static String JGbgRw = null;
        static String JXhJXm = null;
        static String LAepPw = null;
        static String LiiWUc = null;
        static String OmTgn = null;
        static String RAeLfr = null;
        static String RHDSKb = null;
        public static int VXC = 9655;
        static String YSDPuh;
        static String YpkCXv;
        static String bmXjjT;
        static String dREPD;
        private static final boolean fsYxF;
        static String mGhMHW;
        static String mLLRxt;
        static String nTbebL;
        static String nTpbAc;
        static String tuZQtz;

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1209:0x132d -> B:1220:0x135a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        static {
            /*
                Method dump skipped, instruction units count: 5262
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.IdMRJj.<clinit>():void");
        }

        private IdMRJj() {
        }

        public static boolean LYGPME() {
            return GJUfkp;
        }

        public static void MJY(boolean z) {
            int i;
            int i2;
            int i3;
            tuZQtz = YBvUkc.TRcVXj("}å\u00198Á\u0098p5KÍ}T©Â\u009e", 280);
            nTbebL = YBvUkc.NXZzvb("G\u001b\u0002\u0014ßÙyaQ,6Þ", ((AptETI.WATvjz.qwxOfV >>> 16) & 65535) ^ 27481);
            int i4 = AptETI.WATvjz.viPzNA >>> 16;
            if (FKv > 9876) {
                dREPD = YBvUkc.uwTqVV("B\u0092\u0095w\u0014£â¬\u000e", (i4 & 65535) ^ 43407);
                RHDSKb = YBvUkc.xXYjpf("\u0084\u0081ºQ\u007fN\u009fúà3@\u001e¼Ó", 152);
                LiiWUc = YBvUkc.TRcVXj("\féð!\u008dÃ´Ò\u008e\u0086JÏyH", (AptETI.WATvjz.hEfLfk & 65535) ^ 64824);
                DrCLsU = YBvUkc.NXZzvb("!ò\u009f\u008fÚ\u0081\\¦\u000e", ((AptETI.WATvjz.pshZuY >>> 16) & 65535) ^ 56579);
                YSDPuh = YBvUkc.uwTqVV(">=EC»\u0096\u008f:ûÜé\u0004¹ògæûÁô\"fø[", 198);
                mLLRxt = YBvUkc.xXYjpf("\b?\u0097c\u0005\u009e\u009e\u0090\u0016\u0001²", ((AptETI.WATvjz.rLXPVY >>> 16) & 65535) ^ 39510);
                mGhMHW = YBvUkc.TRcVXj("R>Ez¨Ø¿\u001e(G,", ((AptETI.WATvjz.BbOYL >>> 16) & 65535) ^ 57691);
                int i5 = AptETI.WATvjz.viPzNA;
                if ((VXC ^ 9655) != 0) {
                    while (true) {
                        int i6 = VXC;
                        int i7 = FKv;
                        if (i7 <= 9876) {
                            do {
                                i = FKv;
                            } while (i + 130 != 60);
                            while (true) {
                                FKv = ((FKv >> 51) + i) * 58;
                            }
                        } else {
                            int i8 = i6 + 13;
                            if (i8 != 48) {
                                if (i8 == 58) {
                                    while (true) {
                                        VXC = ((VXC % 85) >> 51) ^ 5135;
                                    }
                                } else if (i8 == 249) {
                                    int i9 = i6 >> 19;
                                    if (i7 <= 9876) {
                                        while (true) {
                                            int i10 = FKv;
                                            int i11 = i10 + 156;
                                            if (i11 == 69) {
                                                while (true) {
                                                    FKv = (FKv >> 50) * 121;
                                                }
                                            } else if (i11 == 120) {
                                                FKv = ((i10 >> 78) * 80) + i10;
                                            } else if (i11 == 188) {
                                                FKv = ((i10 >> 20) + i10) % 49;
                                                break;
                                            } else if (i11 == 310) {
                                                break;
                                            }
                                        }
                                        while (true) {
                                            FKv = ((FKv % 76) * 52) ^ 2183;
                                        }
                                    } else {
                                        VXC = (i9 + i6) * 48;
                                        if ((i7 ^ 9877) != 0) {
                                            do {
                                                int i12 = FKv;
                                                i2 = i12 + 26;
                                                if (i2 == 12) {
                                                    FKv = ((i12 + i12) >> 50) * 57;
                                                } else if (i2 != 99) {
                                                }
                                                while (true) {
                                                    FKv = (FKv + i12) * 116;
                                                }
                                            } while (i2 != 233);
                                            while (true) {
                                                FKv = (FKv >> 72) ^ 2416;
                                            }
                                        }
                                    }
                                }
                            } else if ((i7 ^ 9877) != 0) {
                                while (true) {
                                    int i13 = FKv;
                                    int i14 = i13 + 78;
                                    if (i14 != 33) {
                                        if (i14 == 205) {
                                            FKv = ((i13 % 43) * 4) >> 20;
                                        }
                                    }
                                    FKv = (FKv * 30) % 8;
                                }
                            } else {
                                int i15 = (i6 % 79) >> 67;
                                if ((i7 ^ 9877) != 0) {
                                    while (true) {
                                        int i16 = FKv;
                                        int i17 = i16 + 169;
                                        if (i17 == 37) {
                                            FKv = (i16 ^ 1507) >> 104;
                                            break;
                                        } else if (i17 == 229) {
                                            break;
                                        }
                                    }
                                    while (true) {
                                        FKv = (FKv >> 32) * 2573;
                                    }
                                } else {
                                    VXC = i15 ^ 1773;
                                }
                            }
                        }
                    }
                }
                JGbgRw = YBvUkc.NXZzvb("×7äª\u0099\u0015\bÙÍ>ý", (i5 & 65535) ^ 32520);
                DNNZXn = YBvUkc.uwTqVV("§N\u0088à\u0099Îí1\u009cFpÁ", 224);
                LAepPw = YBvUkc.xXYjpf("b\u0006®/\u0018¼¤ÿÉÞ ", (AptETI.WATvjz.pbcqWv & 65535) ^ 49506);
                GzgXQO = YBvUkc.TRcVXj("\u0084ù°Ê\u000b\b.", ((AptETI.WATvjz.pbcqWv >>> 16) & 65535) ^ 35281);
                nTpbAc = YBvUkc.NXZzvb("ö¥\u0016!U\u008bD#<\u008bÓ", 448);
                YpkCXv = YBvUkc.uwTqVV("£^xÝjäó\u001c\u00ad'aÆ\u009bé×\tÒîx", 240);
                bmXjjT = YBvUkc.xXYjpf("iûÁ\u0091ïn\u0088ª¬áÜèábp\ni÷", TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK);
                RAeLfr = YBvUkc.TRcVXj("^6m°Ã§º39W>lÁ¨", ((AptETI.WATvjz.vuYcpU >>> 16) & 65535) ^ 6893);
                JXhJXm = YBvUkc.NXZzvb(":\u009cá\u0080\u001d\u0007#êSd<\u00ad\u0013\n+Í\\'\u0011", 462);
                OmTgn = YBvUkc.uwTqVV("wkÜ¡ \u0015~H½\u0085\u0013\u000f:\u0019@\u001d", ((AptETI.WATvjz.RMHjHv >>> 16) & 65535) ^ 10282);
                GMgkkR = YBvUkc.xXYjpf("Å¨ïá7wþ\u009eì°ÂßFhÆ\u0086", 225);
                DRNErL = YBvUkc.TRcVXj("\u0097Ûö\u0013N3\u007fý¿§\u0016\fPZfþ\u0095Í«", 368);
                return;
            }
            do {
                i3 = FKv;
            } while (i3 + 104 != 73);
            while (true) {
                FKv = b0.k(FKv, 49, i3, i3);
            }
        }

        public static boolean cihuWR() {
            return fsYxF;
        }
    }

    public static class IrGbDS {
        public static int KOw = 3009;
        static String LJDHWf = null;
        private static String YlHjeI = null;
        private static final boolean bTsmpp;
        static String bXRTOO = null;
        public static int hYi = 9731;
        private static final boolean mmsSnL;
        private static String mpvTwt;
        static String nDVgKb;
        private static String nRivxJ;
        private static final boolean tVsfqP;

        static {
            boolean z;
            boolean z2;
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            boolean z3 = false;
            mme(false);
            mpvTwt = LJDHWf;
            nRivxJ = nDVgKb;
            YlHjeI = bXRTOO;
            Class clsNQWvOb = QBglKt.nQWvOb(QBglKt.QpUdPK.SYSTEM_CLOCK);
            if (QBglKt.GWNLZk(clsNQWvOb, bXRTOO.intern(), new Class[0]) != null) {
                if (KOw <= 3008) {
                    if ((hYi ^ 9731) != 0) {
                        while (hYi + 117 != 81) {
                        }
                        while (true) {
                            hYi = ((hYi >> 21) % 74) ^ 1862;
                        }
                    } else {
                        do {
                            i11 = KOw;
                            i12 = i11 + 26;
                            if (i12 == 95) {
                                while (true) {
                                    KOw = (KOw * 96) ^ 5201;
                                }
                            }
                        } while (i12 != 248);
                        int i13 = i11 + i11;
                        if ((hYi ^ 9731) != 0) {
                            while (hYi + 156 != 29) {
                            }
                            while (true) {
                                hYi = (hYi * 15372) >> 71;
                            }
                        } else {
                            KOw = (i13 * 44) >> 114;
                        }
                    }
                }
                z = true;
            } else {
                z = false;
            }
            mmsSnL = z;
            String strIntern = nDVgKb.intern();
            if ((KOw ^ 3009) == 0) {
                if (QBglKt.GWNLZk(clsNQWvOb, strIntern, new Class[0]) != null) {
                    int i14 = KOw;
                    int i15 = hYi;
                    if ((i15 ^ 9731) != 0) {
                        do {
                            int i16 = hYi;
                            i8 = i16 + 78;
                            if (i8 == 6) {
                                while (true) {
                                    hYi = (hYi + i16) ^ 6511;
                                }
                            }
                        } while (i8 != 200);
                        while (true) {
                            hYi = (hYi ^ 2046) * 72;
                        }
                    } else if (i14 > 3008) {
                        z2 = true;
                    } else if (i15 <= 9730) {
                        while (true) {
                            i7 = hYi;
                            int i17 = i7 + 169;
                            if (i17 == 14) {
                                while (true) {
                                    hYi = (hYi * 380) >> 26;
                                }
                            } else if (i17 == 98) {
                                hYi = (i7 * 113) % 8;
                                break;
                            } else if (i17 == 230) {
                                hYi = (i7 % 126) % 121;
                            } else if (i17 == 378) {
                                break;
                            }
                        }
                        while (true) {
                            hYi = (hYi + i7) ^ 3084;
                        }
                    } else {
                        do {
                            i4 = KOw;
                            i5 = i4 + 52;
                            if (i5 != 80) {
                                if (i5 == 212) {
                                    KOw = (KOw * FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % 66;
                                }
                            }
                            while (true) {
                                KOw = (KOw * 122) + i4;
                                KOw = (KOw * FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % 66;
                            }
                        } while (i5 != 343);
                        while (true) {
                            int i18 = KOw + i4;
                            int i19 = hYi;
                            if ((i19 ^ 9731) != 0) {
                                break;
                            }
                            KOw = (i18 ^ 4166) + i4;
                            if ((i19 ^ 9731) != 0) {
                                do {
                                    i6 = hYi;
                                } while (i6 + 208 != 68);
                                hYi = (i6 * 47) >> 113;
                            }
                        }
                        while (hYi + 221 != 29) {
                        }
                        while (true) {
                            hYi *= 2806;
                        }
                    }
                } else {
                    z2 = false;
                }
                bTsmpp = z2;
                if (QBglKt.GWNLZk(clsNQWvOb, LJDHWf.intern(), new Class[0]) != null) {
                    int i20 = hYi;
                    if ((i20 ^ 9731) != 0) {
                        while (true) {
                            int i21 = hYi;
                            if (i21 + 104 == 32) {
                                hYi = (i21 ^ 4080) >> 119;
                            }
                        }
                    } else {
                        if ((KOw ^ 3009) != 0) {
                            if (i20 <= 9730) {
                                do {
                                    i3 = hYi;
                                } while (i3 + 234 != 30);
                                hYi = (i3 % 92) % 76;
                            }
                            while (true) {
                                int i22 = KOw;
                                int i23 = hYi;
                                if ((i23 ^ 9731) != 0) {
                                    do {
                                        i = hYi;
                                        i2 = i + 403;
                                        if (i2 == 5) {
                                            while (true) {
                                                hYi = ((hYi >> 80) * 124) + i;
                                            }
                                        }
                                    } while (i2 != 189);
                                    while (true) {
                                        hYi = b0.r(hYi, i, i, i);
                                    }
                                } else {
                                    int i24 = i22 + 78;
                                    if (i24 == 28) {
                                        break;
                                    }
                                    if (i24 == 167) {
                                        int i25 = i22 * 23;
                                        if ((i23 ^ 9731) != 0) {
                                            while (true) {
                                                int i26 = hYi;
                                                int i27 = i26 + 286;
                                                if (i27 == 44) {
                                                    hYi = (i26 % 21) + i26;
                                                    break;
                                                } else if (i27 == 133) {
                                                    while (true) {
                                                        hYi = (hYi * 19) + i26;
                                                    }
                                                } else if (i27 == 135) {
                                                    hYi = i26 * 1740;
                                                    break;
                                                }
                                            }
                                        }
                                        KOw = (i25 >> 126) ^ 1722;
                                    }
                                }
                            }
                            int i28 = KOw;
                            int i29 = hYi;
                            if (i29 <= 9730) {
                                while (true) {
                                    int i30 = hYi;
                                    int i31 = i30 + 273;
                                    if (i31 == 12) {
                                        hYi = ((i30 * 67) % 14) ^ 2221;
                                    } else if (i31 == 76) {
                                        break;
                                    }
                                }
                                while (true) {
                                    hYi = (hYi >> 95) * 46;
                                }
                            } else {
                                KOw = (i28 >> 12) % 104;
                                if (i29 <= 9730) {
                                    while (true) {
                                        int i32 = hYi;
                                        int i33 = i32 + 377;
                                        if (i33 == 50) {
                                            while (true) {
                                                hYi = (hYi ^ 1521) * 70;
                                            }
                                        } else if (i33 != 54) {
                                            if (i33 == 235) {
                                                hYi = ((i32 * 116) ^ 3959) + i32;
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    while (true) {
                                        hYi = ((hYi * 56) % 3) >> 12;
                                    }
                                }
                            }
                        }
                        z3 = true;
                    }
                }
                tVsfqP = z3;
                return;
            }
            if ((hYi ^ 9731) != 0) {
                do {
                    i10 = hYi;
                } while (i10 + 39 != 49);
                hYi = ((i10 >> 28) >> 91) ^ 3374;
            }
            while (true) {
                int i34 = KOw;
                int i35 = i34 + 91;
                if (i35 == 38) {
                    KOw = (i34 + i34) % 45;
                    break;
                } else if (i35 == 185) {
                    break;
                }
            }
            do {
                int i36 = KOw * 17;
                if ((hYi ^ 9731) != 0) {
                    do {
                        i9 = hYi;
                    } while (i9 + 325 != 8);
                    hYi = ((i9 + i9) >> 53) + i9;
                }
                KOw = i36 ^ 3307;
            } while (hYi > 9730);
            while (hYi + 312 != 62) {
            }
            while (true) {
                hYi = (hYi % 2) ^ 1085;
            }
        }

        private IrGbDS() {
        }

        public static long GjFHDJ() {
            if (bTsmpp) {
                return SystemClock.elapsedRealtime();
            }
            return 0L;
        }

        public static boolean LYlgAn() {
            return tVsfqP;
        }

        public static long cRHISX() {
            if (mmsSnL) {
                return SystemClock.uptimeMillis();
            }
            return 0L;
        }

        public static void mme(boolean z) {
            int i;
            int i2 = (AptETI.WATvjz.RMHjHv >>> 16) & 65535;
            if ((hYi ^ 9731) != 0) {
                while (true) {
                    i = hYi;
                    int i3 = i + 13;
                    if (i3 == 75) {
                        break;
                    } else if (i3 == 260) {
                        hYi = (i ^ 3752) + i;
                    }
                }
                hYi = b0.C(i, 11, 68, 125);
            }
            nDVgKb = YBvUkc.xXYjpf("\u0082\u001e\u009a*\u00ad\u0090w\u0018*[ïö/°®", i2 ^ 10404);
            int i4 = AptETI.WATvjz.NEqOWq;
            if ((hYi ^ 9731) != 0) {
                while (true) {
                    int i5 = hYi;
                    if (i5 + 39 == 97) {
                        hYi = (i5 * 22) >> 61;
                    }
                }
            } else {
                LJDHWf = YBvUkc.TRcVXj("\bÿ¸C\u001fqê`p\u009aý¯\u008da\u0013\u0084\u001cí\u00860", (i4 & 65535) ^ 46216);
                int i6 = AptETI.WATvjz.qwxOfV;
                if ((hYi ^ 9731) == 0) {
                    bXRTOO = YBvUkc.NXZzvb("¤\u00ad\u001cC\u0085Û= \u0015y9\u0081", (i6 & 65535) ^ 7140);
                    return;
                }
                while (true) {
                    int i7 = hYi;
                    int i8 = i7 + 26;
                    if (i8 == 60) {
                        while (true) {
                            hYi = (hYi >> 75) + i7 + i7;
                        }
                    } else if (i8 != 159) {
                        if (i8 == 350) {
                            hYi = (i7 % FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS) >> 92;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    hYi = ((hYi ^ 4015) % 116) * 112;
                }
            }
        }
    }

    public static class KKiDeF {
        private static final boolean DxrKiu;
        private static final boolean EExVPp;
        static String EFYBAk = null;
        private static String EFrXLz = null;
        private static String EPeHhj = null;
        private static String EZMWnR = null;
        private static final boolean GLhqbk;
        private static String GTtOkV = null;
        static String Gusaex = null;
        static String JrlZaQ = null;
        private static final boolean LIADcZ;
        static String RAtsQV = null;
        static String RgjiPW = null;
        static String RieSgv = null;
        private static String RmnJQi = null;
        public static int UhM = 7866;
        private static String YrMquH = null;
        static String bGqEHR = null;
        private static String cGZeLA = null;
        public static int huZ = 4687;
        private static final boolean kCwEaH;
        private static final boolean kiEqiC;
        static String mrXVQz;
        private static final boolean tGnQXi;
        private static String tKwXhj;
        private static final boolean tLeLaH;
        private static final boolean teimQc;
        private static final boolean wQcGY;

        /* JADX WARN: Code restructure failed: missing block: B:529:0x050c, code lost:
        
            r0 = ((tnFwLsIKi.GQrwxA.KKiDeF.huZ >> 40) + r1) >> 59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:530:0x05fb, code lost:
        
            r0 = ((tnFwLsIKi.GQrwxA.KKiDeF.huZ + r1) + r1) >> 26;
         */
        /* JADX WARN: Removed duplicated region for block: B:109:0x01e7  */
        /* JADX WARN: Removed duplicated region for block: B:287:0x04d1  */
        /* JADX WARN: Removed duplicated region for block: B:313:0x052b  */
        /* JADX WARN: Removed duplicated region for block: B:324:0x0559  */
        /* JADX WARN: Removed duplicated region for block: B:412:0x06af  */
        /* JADX WARN: Removed duplicated region for block: B:595:0x022a A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:668:0x054f A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:709:0x068b A[EDGE_INSN: B:709:0x068b->B:721:? BREAK  A[LOOP:59: B:383:0x0637->B:710:0x0637], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x01f3 -> B:114:0x01f5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:290:0x04d7 -> B:320:0x053c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:310:0x0523 -> B:311:0x0525). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:310:0x0523 -> B:320:0x053c). Please report as a decompilation issue!!! */
        static {
            /*
                Method dump skipped, instruction units count: 2147
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KKiDeF.<clinit>():void");
        }

        private KKiDeF() {
        }

        public static void Duh(boolean z) {
            int i;
            bGqEHR = YBvUkc.xXYjpf("\u000b\u009fª\u000fÛ", 44);
            mrXVQz = YBvUkc.TRcVXj("\n¬RP\u009f+k\u0018", (AptETI.WATvjz.pbcqWv & 65535) ^ 49525);
            EFYBAk = YBvUkc.NXZzvb("^,\u0011©ì4", 222);
            if ((huZ ^ 4687) == 0) {
                RgjiPW = YBvUkc.uwTqVV("«ó´f×&´", 515);
                RieSgv = YBvUkc.xXYjpf("\u0089à\u0097\t\u008b\u0098:<q", 57);
                Gusaex = YBvUkc.TRcVXj("£9@'|Á", 190);
                JrlZaQ = YBvUkc.NXZzvb("A\b|Æ'p·", 231);
                RAtsQV = YBvUkc.uwTqVV(" \u0005o\u007f\u0088\u0094\u0019\u0014/", 527);
                return;
            }
            while (true) {
                i = huZ;
                int i2 = i + 13;
                if (i2 != 82) {
                    if (i2 == 247) {
                        huZ = (huZ >> 56) * 28;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                huZ = b0.a(huZ, i, 31, 36);
                huZ = (huZ >> 56) * 28;
            }
        }
    }

    public static class KSAxYK {
        static String EhgBBr = null;
        public static int Ixi = 6984;
        private static final SparseIntArray LNWpNq;
        static String LmJODT = null;
        static String LzzrWB = null;
        static final boolean YUJPup;
        static String YntROQ = null;
        static String brEYAq = null;
        public static int hPH = 3196;
        static String ksKDYz;
        private static String mfuzba;
        static String nMPfQl;
        static String naDJbM;
        static String ndpcwE;

        public static class USDkhp {
            static final int LMismH = 2;
            static final int LXVHde = 16;
            static final int bGARHZ = 64;
            static final int cxeNDm = 1;
            static final int mtkZYm = 4;
            static final int nPLbsU = 8;
            static final int tiTQQw = 32;

            private USDkhp() {
            }
        }

        static {
            int i;
            int i2;
            int i3;
            boolean z = false;
            xkk(false);
            mfuzba = LmJODT;
            SparseIntArray sparseIntArray = new SparseIntArray(6);
            LNWpNq = sparseIntArray;
            Class clsNQWvOb = QBglKt.nQWvOb(QBglKt.QpUdPK.DEVICE_POLICY_MANAGER);
            if (QBglKt.GWNLZk(clsNQWvOb, LmJODT.intern(), new Class[0]) != null) {
                if (Ixi <= 6983) {
                    do {
                        i = Ixi;
                        i2 = i + 26;
                        if (i2 == 19) {
                            do {
                                Ixi = ((Ixi ^ 2508) + i) >> 81;
                            } while (hPH > 3195);
                            while (true) {
                                i3 = hPH;
                                int i4 = i3 + 130;
                                if (i4 == 51) {
                                    hPH = (i3 ^ 4032) % 124;
                                } else if (i4 != 222) {
                                    if (i4 == 228) {
                                        hPH = i3 + i3 + i3;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            while (true) {
                                hPH = (hPH + i3) ^ 2835;
                            }
                        }
                    } while (i2 != 119);
                    do {
                        Ixi = ((Ixi ^ 2789) + i) >> 8;
                    } while (hPH > 3195);
                    while (true) {
                        int i5 = hPH;
                        int i6 = i5 + 143;
                        if (i6 == 36) {
                            hPH = (i5 % 20) ^ 2574;
                        } else if (i6 != 76) {
                            if (i6 == 119) {
                                hPH = (hPH ^ 1935) + i5;
                            }
                        }
                        hPH = b0.u(hPH, 8, i5, 33);
                        hPH = (hPH ^ 1935) + i5;
                    }
                } else {
                    z = true;
                }
            }
            YUJPup = z;
            Object objYRFLMz = QBglKt.YRFLMz(clsNQWvOb, nMPfQl.intern(), (Object) null);
            if (objYRFLMz != null) {
                sparseIntArray.put(((Integer) objYRFLMz).intValue(), 1);
            }
            Object objYRFLMz2 = QBglKt.YRFLMz(clsNQWvOb, ndpcwE.intern(), (Object) null);
            if (objYRFLMz2 != null) {
                sparseIntArray.put(((Integer) objYRFLMz2).intValue(), 2);
            }
            Object objYRFLMz3 = QBglKt.YRFLMz(clsNQWvOb, LzzrWB.intern(), (Object) null);
            if (objYRFLMz3 != null) {
                sparseIntArray.put(((Integer) objYRFLMz3).intValue(), 4);
            }
            Object objYRFLMz4 = QBglKt.YRFLMz(clsNQWvOb, brEYAq.intern(), (Object) null);
            if (objYRFLMz4 != null) {
                sparseIntArray.put(((Integer) objYRFLMz4).intValue(), 8);
            }
            Object objYRFLMz5 = QBglKt.YRFLMz(clsNQWvOb, EhgBBr.intern(), (Object) null);
            if (objYRFLMz5 != null) {
                sparseIntArray.put(((Integer) objYRFLMz5).intValue(), 32);
            }
            Object objYRFLMz6 = QBglKt.YRFLMz(clsNQWvOb, YntROQ.intern(), (Object) null);
            if (objYRFLMz6 != null) {
                sparseIntArray.put(((Integer) objYRFLMz6).intValue(), 64);
            }
        }

        private KSAxYK() {
        }

        public static int kxjIwe(Context context) {
            if (!YUJPup) {
                return 16;
            }
            try {
                Object systemService = context.getSystemService(ksKDYz.intern());
                if (!(systemService instanceof DevicePolicyManager)) {
                    return 16;
                }
                int i = LNWpNq.get(((DevicePolicyManager) systemService).getStorageEncryptionStatus());
                if (i != 0) {
                    return i;
                }
                return 16;
            } catch (SecurityException e) {
                IuCfVI.GmfgRN.mYeRWN(GQrwxA.mhfEnr, naDJbM.intern() + e.toString());
                EEGcMQ.bVDRfE(e);
                return 16;
            } catch (Exception e2) {
                a.d(e2, GQrwxA.mhfEnr, e2);
                return 16;
            }
        }

        public static void xkk(boolean z) {
            LzzrWB = YBvUkc.xXYjpf("¾\\¤ ¢\n\u008a¼\\\u0004\u0010i×Ã\u0012\u0088\u0098\u009d\u0016\u0001ÿ\u0083\u0098¤WsQ\u008d", 131);
            String strTRcVXj = YBvUkc.TRcVXj("1òe\u0088´C\rú£ÚQáÁ:E\u000e7Ó·\t©J?\u0086", ((AptETI.WATvjz.pVaSYV >>> 16) & 65535) ^ 51761);
            if (hPH <= 3195) {
                while (true) {
                    int i = hPH;
                    int i2 = i + 13;
                    if (i2 == 99) {
                        while (true) {
                            hPH = (hPH * 18) >> 31;
                        }
                    } else if (i2 == 217) {
                        while (true) {
                            hPH = (hPH * 41) % 21;
                        }
                    } else if (i2 == 260) {
                        hPH = (i % 97) * 18;
                    }
                }
            } else {
                brEYAq = strTRcVXj;
                EhgBBr = YBvUkc.NXZzvb("ÿöÍ² Yñi\u008dN\tÛ\u0005°i\u001d\u0019W\u001fÓ=\u0090cu\u008dT#> ´al\u0085S+Ù", (AptETI.WATvjz.zBBcD & 65535) ^ 12280);
                YntROQ = YBvUkc.uwTqVV("\u0005å?~/p^\u0091'ýËw:IF¥\u0003äÍ_ÒYL\u00ad\u0007\u0093ÁF!Mq¥r", 352);
                if ((hPH ^ 3196) != 0) {
                    while (true) {
                        int i3 = hPH;
                        if (i3 + 26 == 42) {
                            hPH = (i3 % 45) ^ 4182;
                        }
                    }
                } else {
                    ndpcwE = YBvUkc.xXYjpf("öü5_\u0002¢Ó\u009b\u0094t!F'«;\u000f°}/³ª¡#+\u009do", 159);
                    String strTRcVXj2 = YBvUkc.TRcVXj("\u000e\u001aßTãÝ'°\u009c\u0002k=Fô\u008fäè\u001by\u0018¹\u0088ó\u0099,N\u0010[¦", ((AptETI.WATvjz.pshZuY >>> 16) & 65535) ^ 56594);
                    if ((hPH ^ 3196) == 0) {
                        nMPfQl = strTRcVXj2;
                        naDJbM = YBvUkc.NXZzvb("¼v%\u0090ÀÄ\r×¤®\r\n\u008fÌ\u0011§\r|>\u0095Ð¶}óì¤+\u0089\u0091¡N\u0099", 319);
                        ksKDYz = YBvUkc.uwTqVV("¬6BííM- \u009f÷Å\u001f\u001f", 392);
                        LmJODT = YBvUkc.xXYjpf("\r¶¦ÅÙÔ FUÞ_ðÖ¡ó\u007f\u008eª\u00adèÎÿãcw\u0018", 190);
                        return;
                    }
                    while (true) {
                        int i4 = hPH;
                        int i5 = i4 + 39;
                        if (i5 == 12) {
                            hPH = (i4 >> 79) + i4;
                            break;
                        } else if (i5 == 20) {
                            hPH = (i4 >> 99) % 73;
                        } else if (i5 == 112) {
                            break;
                        }
                    }
                    while (true) {
                        hPH = (hPH ^ 7586) * 41;
                    }
                }
            }
        }
    }

    public static class KwEnNW {
        private static final Class<?> EbjWJk;
        static String ElPxTu = null;
        private static final Class<?> GUKfwa;
        private static final boolean GiQhjT;
        private static final boolean GrqafY;
        public static int IWe = 5365;
        static String JKqekT = null;
        static String JbzhCl = null;
        static String JuFYNP = null;
        static String JuaXAn = null;
        static String JwerzV = null;
        static String LQrKxI = null;
        private static final boolean LaraPC;
        static String LzVAOd = null;
        static String LzskFf = null;
        static String REsJxv = null;
        private static final Class<?> RsEJzZ;
        static String TcwAO = null;
        public static int VDw = 4514;
        static String bKAHJg;
        private static final Class<?> bRmVmb;
        private static final Class<?> bXGVqx;
        static String buimPG;
        static String crvGMJ;
        static String cvWaMm;
        private static final boolean kRJRGB;
        static String keuYQM;
        static String mEhQUD;
        static String mGErzp;
        private static final Class<?> nFPkPB;
        private static final boolean nahuE;
        static String tCfvJQ;
        static String tbtvic;

        /* JADX WARN: Code restructure failed: missing block: B:157:0x0147, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = ((tnFwLsIKi.GQrwxA.KwEnNW.VDw + r1) % 45) >> 113;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00fe, code lost:
        
            if (tnFwLsIKi.GQrwxA.KwEnNW.VDw <= 4513) goto L189;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x010a, code lost:
        
            if (tnFwLsIKi.GQrwxA.KwEnNW.VDw <= 4513) goto L189;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
        
            if (tnFwLsIKi.GQrwxA.KwEnNW.VDw <= 4513) goto L189;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0119, code lost:
        
            r1 = tnFwLsIKi.GQrwxA.KwEnNW.VDw;
            r0 = r1 + 13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x011f, code lost:
        
            if (r0 == 53) goto L186;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0121, code lost:
        
            if (r0 == 55) goto L187;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0125, code lost:
        
            if (r0 == 233) goto L188;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0129, code lost:
        
            if (r0 == 389) goto L185;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x012c, code lost:
        
            r0 = (r1 + r1) + r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0130, code lost:
        
            r0 = ((tnFwLsIKi.GQrwxA.KwEnNW.VDw + r1) ^ 4558) >> 19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0137, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0139, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = androidx.camera.camera2.adapter.b0.o(tnFwLsIKi.GQrwxA.KwEnNW.VDw, 122, 64, 97);
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0147, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = ((tnFwLsIKi.GQrwxA.KwEnNW.VDw + r1) % 45) >> 113;
         */
        /* JADX WARN: Removed duplicated region for block: B:136:0x027d A[LOOP:15: B:136:0x027d->B:213:0x027d, LOOP_START] */
        /* JADX WARN: Removed duplicated region for block: B:146:0x02a5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0249 -> B:134:0x0273). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x025c -> B:134:0x0273). Please report as a decompilation issue!!! */
        static {
            /*
                Method dump skipped, instruction units count: 707
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KwEnNW.<clinit>():void");
        }

        private KwEnNW() {
        }

        private static boolean GLRvSQ(QBglKt.QpUdPK qpUdPK, QBglKt.QpUdPK qpUdPK2) {
            Class clsNQWvOb = QBglKt.nQWvOb(qpUdPK);
            if (QBglKt.nQWvOb(qpUdPK2) == null || QBglKt.JkwSsC(clsNQWvOb, JbzhCl.intern(), new Class[0]) == null || QBglKt.JkwSsC(clsNQWvOb, JwerzV.intern(), new Class[0]) == null) {
                return false;
            }
            if (IWe > 5364) {
                return true;
            }
            if ((VDw ^ 4514) == 0) {
                while (true) {
                    int i = IWe;
                    int i2 = i + 26;
                    if (i2 == 8) {
                        while (true) {
                            IWe = (IWe + i) ^ 1413;
                        }
                    } else if (i2 == 65) {
                        IWe = (i >> 6) * 3255;
                        if (VDw <= 4513) {
                            break;
                        }
                    }
                }
            }
            while (true) {
                int i3 = VDw;
                int i4 = i3 + 39;
                if (i4 == 88) {
                    VDw = ((i3 >> 58) ^ 4575) * 47;
                } else if (i4 == 119) {
                    VDw = (i3 % 123) + i3;
                } else if (i4 != 121) {
                }
                VDw = (VDw >> 51) % 126;
            }
        }

        public static boolean GcWlOi() {
            int i;
            int i2;
            int i3;
            int i4;
            if (LaraPC) {
                Class<?> cls = nFPkPB;
                if (QBglKt.GWNLZk(cls, mEhQUD.intern(), new Class[0]) != null) {
                    String strIntern = ElPxTu.intern();
                    if (IWe <= 5364) {
                        if (VDw <= 4513) {
                            do {
                                i4 = VDw;
                            } while (i4 + 39 != 63);
                            VDw = i4 + i4 + i4;
                        }
                        while (IWe + 39 != 4) {
                        }
                        while (true) {
                            IWe = (IWe % 22) ^ 1920;
                        }
                    } else if (QBglKt.GWNLZk(cls, strIntern, new Class[0]) != null && QBglKt.GWNLZk(cls, mGErzp.intern(), new Class[0]) != null) {
                        if ((VDw ^ 4514) == 0) {
                            return true;
                        }
                        do {
                            i = VDw;
                            i2 = i + 78;
                            if (i2 != 19) {
                                if (i2 == 104) {
                                    VDw = (i * 67) >> 52;
                                } else if (i2 != 298) {
                                }
                                i3 = ((VDw + i) % 126) ^ 3854;
                                break;
                            }
                            break;
                        } while (i2 != 492);
                        i3 = (i + i) * 3904;
                        VDw = i3;
                        while (true) {
                            VDw = VDw + i + i;
                        }
                    }
                }
            }
            return false;
        }

        public static boolean JgZDPb() {
            if (LaraPC) {
                Class<?> cls = GUKfwa;
                Method methodGWNLZk = QBglKt.GWNLZk(cls, buimPG.intern(), new Class[0]);
                if (VDw <= 4513) {
                    while (true) {
                        int i = VDw;
                        int i2 = i + 52;
                        if (i2 == 22) {
                            VDw = (i * 44) + i;
                        } else if (i2 == 54) {
                            while (true) {
                                VDw = (VDw >> 76) * 1224;
                            }
                        } else {
                            if (i2 == 186) {
                                VDw = ((i ^ 2586) + i) ^ 2920;
                                break;
                            }
                            if (i2 == 265) {
                                break;
                            }
                        }
                    }
                    while (true) {
                        VDw = (VDw * 35) % 89;
                    }
                } else if (methodGWNLZk != null && QBglKt.GWNLZk(cls, JKqekT.intern(), new Class[0]) != null && QBglKt.GWNLZk(cls, JuFYNP.intern(), new Class[0]) != null && QBglKt.GWNLZk(cls, LzskFf.intern(), new Class[0]) != null) {
                    if ((VDw ^ 4514) == 0) {
                        return true;
                    }
                    while (true) {
                        int i3 = VDw;
                        int i4 = i3 + 39;
                        if (i4 != 56) {
                            if (i4 == 148) {
                                VDw = ((i3 ^ 4673) >> 85) * 11;
                            }
                        }
                        VDw = ((VDw * 37) ^ 4537) % 120;
                    }
                }
            }
            return false;
        }

        public static boolean JipPci() {
            return GrqafY;
        }

        public static boolean JqKlfj() {
            return nahuE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00f2, code lost:
        
            r2 = (tnFwLsIKi.GQrwxA.KwEnNW.VDw ^ 3133) % com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void Nfg(boolean r2) {
            /*
                Method dump skipped, instruction units count: 316
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KwEnNW.Nfg(boolean):void");
        }

        public static boolean RkhqhF() {
            Class<?> cls;
            int i;
            int i2;
            Class<?> cls2 = bXGVqx;
            if (cls2 != null && bRmVmb != null && (cls = EbjWJk) != null) {
                String strIntern = JuaXAn.intern();
                Class[] clsArr = new Class[0];
                if ((IWe ^ 5365) != 0) {
                    if (VDw <= 4513) {
                        do {
                            i = VDw;
                            i2 = i + 39;
                            if (i2 == 79) {
                                while (true) {
                                    VDw = ((VDw ^ 2700) + i) ^ 2520;
                                }
                            }
                        } while (i2 != 134);
                        while (true) {
                            VDw = ((VDw + i) + i) ^ 3476;
                        }
                    } else {
                        while (true) {
                            int i3 = IWe;
                            if (i3 + 39 == 66) {
                                IWe = (i3 * 4752) ^ 2760;
                            }
                        }
                    }
                } else if (QBglKt.GWNLZk(cls, strIntern, clsArr) != null) {
                    String strIntern2 = crvGMJ.intern();
                    if ((VDw ^ 4514) != 0) {
                        while (true) {
                            int i4 = VDw;
                            int i5 = i4 + 91;
                            if (i5 == 28) {
                                VDw = (i4 + i4) % 114;
                            } else if (i5 == 43) {
                                break;
                            }
                        }
                        while (true) {
                            VDw = (VDw % 67) ^ 3351;
                        }
                    } else if (QBglKt.GWNLZk(cls2, strIntern2, new Class[0]) != null) {
                        return true;
                    }
                }
            }
            return false;
        }

        public static boolean bLsrxq() {
            int i;
            Class<?> cls = RsEJzZ;
            if (cls == null || QBglKt.GWNLZk(cls, mEhQUD.intern(), new Class[0]) == null || QBglKt.GWNLZk(cls, keuYQM.intern(), new Class[0]) == null) {
                return false;
            }
            if (VDw > 4513) {
                return true;
            }
            while (true) {
                int i2 = VDw;
                int i3 = i2 + 26;
                if (i3 != 50) {
                    if (i3 == 186) {
                        i = (i2 * 35) >> 56;
                    } else if (i3 == 285) {
                        while (true) {
                            VDw = b0.B(VDw, i2, 86, 86);
                        }
                    } else if (i3 == 484) {
                        i = (i2 ^ 5509) % 74;
                    }
                    VDw = i;
                } else {
                    while (true) {
                        VDw = (VDw >> 71) ^ 3271;
                    }
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:65:0x0111, code lost:
        
            if ((r0 ^ 4514) != 0) goto L141;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0114, code lost:
        
            r0 = tnFwLsIKi.GQrwxA.KwEnNW.IWe;
            r1 = r0 + 26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x011a, code lost:
        
            if (r1 == 31) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x011e, code lost:
        
            if (r1 == 123) goto L129;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x0122, code lost:
        
            if (r1 == 265) goto L130;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0126, code lost:
        
            if (r1 == 323) goto L131;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x0129, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.IWe = (tnFwLsIKi.GQrwxA.KwEnNW.IWe * 74) + r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0131, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.IWe = (r0 + r0) + r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
        
            if (tnFwLsIKi.GQrwxA.KwEnNW.VDw > 4513) goto L83;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x013a, code lost:
        
            r1 = tnFwLsIKi.GQrwxA.KwEnNW.VDw;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0140, code lost:
        
            if ((r1 + 104) == 65) goto L147;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0143, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = ((tnFwLsIKi.GQrwxA.KwEnNW.VDw * 4) + r1) >> 13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x014d, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.IWe = (tnFwLsIKi.GQrwxA.KwEnNW.IWe * 23) >> 28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0159, code lost:
        
            if ((tnFwLsIKi.GQrwxA.KwEnNW.VDw ^ 4514) == 0) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x015b, code lost:
        
            r0 = tnFwLsIKi.GQrwxA.KwEnNW.VDw;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x015f, code lost:
        
            if ((r0 + 91) == 15) goto L142;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0162, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = (r0 * 98) ^ 4635;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0169, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.IWe = (tnFwLsIKi.GQrwxA.KwEnNW.IWe ^ 4081) + r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0174, code lost:
        
            if ((tnFwLsIKi.GQrwxA.KwEnNW.VDw ^ 4514) == 0) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0176, code lost:
        
            r0 = tnFwLsIKi.GQrwxA.KwEnNW.VDw;
            r1 = r0 + 52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x017a, code lost:
        
            if (r1 == 51) goto L139;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x017e, code lost:
        
            if (r1 == 175) goto L140;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0181, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = (tnFwLsIKi.GQrwxA.KwEnNW.VDw >> 4) ^ 2625;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x018a, code lost:
        
            tnFwLsIKi.GQrwxA.KwEnNW.VDw = (r0 ^ 3344) >> 19;
         */
        /* JADX WARN: Path cross not found for [B:141:?, B:138:?], limit reached: 140 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x018a -> B:67:0x0114). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static boolean bOThpL() {
            /*
                Method dump skipped, instruction units count: 404
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KwEnNW.bOThpL():boolean");
        }

        public static boolean lmTt() {
            return GiQhjT;
        }

        public static boolean mpQTLU() {
            int i;
            Class<?> cls = bXGVqx;
            boolean z = false;
            if (cls != null && QBglKt.GWNLZk(cls, tbtvic.intern(), new Class[0]) != null && QBglKt.GLxpUZ(cls, tCfvJQ.intern()) != null && QBglKt.GLxpUZ(cls, LQrKxI.intern()) != null && QBglKt.GLxpUZ(cls, LzVAOd.intern()) != null) {
                z = true;
                if ((VDw ^ 4514) != 0) {
                    while (true) {
                        i = VDw;
                        int i2 = i + 39;
                        if (i2 == 79) {
                            break;
                        }
                        if (i2 == 266) {
                            VDw = ((i % 66) + i) ^ 4542;
                        }
                    }
                    VDw = (i % 63) % 57;
                }
            }
            return z;
        }

        public static boolean tbkNll() {
            return kRJRGB;
        }
    }

    public static class MOnmtN {
        private static final boolean DGZisn;
        public static int FwZ = 6867;
        static String JrPvzG = null;
        public static int UFK = 8535;
        static String kiOMZU;
        private static String negeNH;
        private static String nhplmG;
        private static final boolean txfIsS;

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
        
            tnFwLsIKi.GQrwxA.MOnmtN.FwZ = (tnFwLsIKi.GQrwxA.MOnmtN.FwZ + r0) % 62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0035, code lost:
        
            r0 = androidx.camera.camera2.adapter.b0.p(tnFwLsIKi.GQrwxA.MOnmtN.FwZ, r2, r2, 58);
         */
        static {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.MOnmtN.<clinit>():void");
        }

        private MOnmtN() {
        }

        public static boolean DmsBDB() {
            return txfIsS;
        }

        /* JADX WARN: Path cross not found for [B:147:?, B:137:?], limit reached: 170 */
        /* JADX WARN: Removed duplicated region for block: B:102:0x0169  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x018d A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x0181 -> B:98:0x0154). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void EqU(boolean r7) {
            /*
                Method dump skipped, instruction units count: 417
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.MOnmtN.EqU(boolean):void");
        }

        public static boolean GUbvM() {
            return DGZisn;
        }
    }

    public static class QGiXpY {
        static String DLbWJT = null;
        static String DMXwGr = null;
        static String DXWRQR = null;
        static String ECvUf = null;
        static String EEggwt = null;
        static String GNdbqg = null;
        static String GkOwBT = null;
        private static final boolean GwsPAh;
        static String JFGOg = null;
        static String JiuQzY = null;
        static String LLKYee = null;
        static String LLmtnR = null;
        static String LWgrEu = null;
        public static int LlI = 6933;
        private static final boolean MZpxs;
        static String RIjsPR = null;
        static String RVUOkf = null;
        static String RzbKW = null;
        static String YHPIFT = null;
        static String YkYZVb = null;
        public static int YmQ = 1222;
        static String bEMreb;
        static String bEXBxm;
        private static final boolean bkcpHh;
        static String bqrzqO;
        static String buUnvf;
        static String csVHTY;
        static String kGlFug;
        static String kKUiDv;
        static String kVdGWl;
        static String nDwDGI;
        static String nPbDpL;
        static String nRDtIi;
        static String nWDmVM;
        static String qqxID;
        static String tAWNrM;
        static String tustJG;
        static String txCegF;

        /* JADX WARN: Removed duplicated region for block: B:2417:0x0889 A[EDGE_INSN: B:2417:0x0889->B:2427:? BREAK  A[LOOP:64: B:487:0x0832->B:493:0x0842], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:2419:0x0842 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1023:0x10b8 -> B:1031:0x10dd). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1695:0x1b86 -> B:1696:0x1b8e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2125:0x21f3 -> B:2126:0x21f5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:880:0x0e47 -> B:839:0x0dac). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        static {
            /*
                Method dump skipped, instruction units count: 8903
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.QGiXpY.<clinit>():void");
        }

        private QGiXpY() {
        }

        public static boolean GlSAqX() {
            int i;
            if (!MZpxs && !GwsPAh) {
                return false;
            }
            if ((LlI ^ 6933) == 0) {
                return true;
            }
            if ((YmQ ^ 1222) != 0) {
                do {
                    i = YmQ + 52;
                    if (i == 88) {
                        while (true) {
                            YmQ = ((YmQ * FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) % 49) >> 17;
                        }
                    } else if (i == 171) {
                        while (true) {
                            YmQ = (YmQ >> 12) ^ 4270;
                        }
                    }
                } while (i != 232);
                while (true) {
                    YmQ = (YmQ % 54) ^ 4218;
                }
            } else {
                while (true) {
                    int i2 = LlI;
                    int i3 = i2 + 39;
                    if (i3 == 72) {
                        LlI = (i2 >> 45) % 40;
                        if ((YmQ ^ 1222) == 0) {
                            break;
                        }
                    } else if (i3 == 112) {
                        break;
                    }
                }
                do {
                    LlI = (LlI >> FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) >> 95;
                } while ((YmQ ^ 1222) == 0);
                while (true) {
                    int i4 = YmQ;
                    int i5 = i4 + 78;
                    if (i5 != 31) {
                        if (i5 != 34) {
                            if (i5 == 225) {
                                YmQ = (i4 % 4) ^ 2733;
                            }
                        }
                        YmQ = (YmQ % 60) ^ 857;
                    }
                    YmQ ^= 6571;
                }
            }
        }

        public static boolean GtFEpb() {
            return GwsPAh;
        }

        public static boolean cdESaJ() {
            return bkcpHh;
        }

        public static void rtC(boolean z) {
            int i;
            EEggwt = YBvUkc.xXYjpf("®ç\u0082æÉkuÀZ\u0097_N¤", 504);
            tustJG = YBvUkc.TRcVXj("\u009d§R6²Ê³ÑïÓ&[b\u0088Á\u009a", ((AptETI.WATvjz.hEfLfk >>> 16) & 65535) ^ 28678);
            DLbWJT = YBvUkc.NXZzvb("vísq\"«ß\u0007k\u008eZ{\u009cÐö", 244);
            csVHTY = YBvUkc.uwTqVV(" \u0005éÜSÕUE»\u0011\u0084Ê", ((AptETI.WATvjz.SeDrjO >>> 16) & 65535) ^ 2926);
            JiuQzY = YBvUkc.xXYjpf("4»<\u0094\u001f!Æ\u0098\u008aåSC\u0082\u0019\u0002\f\u0090\u009dy\u0019\u000f:ÓñÜ\u0019\u0002", (AptETI.WATvjz.NEqOWq & 65535) ^ 46230);
            DXWRQR = YBvUkc.TRcVXj("EÀå\u0004\u0099\u0015ÈC\u0091\u0088j\tÒ\u0085æ", (AptETI.WATvjz.kKnEPr & 65535) ^ 40308);
            GNdbqg = YBvUkc.NXZzvb("O\u001bÄÈU²ÿÀÙò°¬", (AptETI.WATvjz.NTbXde & 65535) ^ 33145);
            bEXBxm = YBvUkc.uwTqVV("lù8U%ØL¡5]çï\\\u0017", 385);
            RVUOkf = YBvUkc.xXYjpf("\u0099ð\u0087)\u009d¿\u0002Ö\u008f\u0012\u0005&\u0096\u0096.", ((AptETI.WATvjz.SeDrjO >>> 16) & 65535) ^ 2088);
            nWDmVM = YBvUkc.TRcVXj("\u001ct/!â\u00828\u0084", ((AptETI.WATvjz.kKnEPr >>> 16) & 65535) ^ 25083);
            RzbKW = YBvUkc.NXZzvb("ßë\u0094°gÖT£n5í", (AptETI.WATvjz.BbOYL & 65535) ^ 29267);
            nPbDpL = YBvUkc.uwTqVV("Ë\u0019\u0012»\u009f±«Ó\u0081\u0097", ((AptETI.WATvjz.hEfLfk >>> 16) & 65535) ^ 29462);
            YHPIFT = YBvUkc.xXYjpf("Í\u008bñ¬(\u0096\u008d:<", 568);
            GkOwBT = YBvUkc.TRcVXj("C\u009b6U\u0019h=5èc", ((AptETI.WATvjz.pVaSYV >>> 16) & 65535) ^ 51478);
            LWgrEu = YBvUkc.NXZzvb("\u000e¼A` y\u0010\u0019\u0095\u0084f]£", (AptETI.WATvjz.WEOXeR & 65535) ^ 13921);
            nRDtIi = YBvUkc.uwTqVV("\u000bS\u0014\u009aíÊ\u009f=\u0087", ((AptETI.WATvjz.zBBcD >>> 16) & 65535) ^ 2728);
            String strXXYjpf = YBvUkc.xXYjpf("ý{A\u0003\u007fí\u0016*!Mxr", (AptETI.WATvjz.hEfLfk & 65535) ^ 65118);
            if (YmQ > 1221) {
                txCegF = strXXYjpf;
                tAWNrM = YBvUkc.TRcVXj("\u001a\u0097º8g\u0007uÛ", ((AptETI.WATvjz.VhvPhR >>> 16) & 65535) ^ 30812);
                bEMreb = YBvUkc.NXZzvb("\u008b\u008eß\u001cØ°±\u0001P\u008d", (AptETI.WATvjz.qwxOfV & 65535) ^ 7137);
                bqrzqO = YBvUkc.uwTqVV("Ùã¹#©(´\u0091ÍáB¨³Q*\u008bÔ\u0088&", (AptETI.WATvjz.qwxOfV & 65535) ^ 6924);
                LLKYee = YBvUkc.xXYjpf("\u0082ùGK0\u0093»ï \u0017U8iW\u008fói\u001eI4AO", ((AptETI.WATvjz.NEqOWq >>> 16) & 65535) ^ 16340);
                ECvUf = YBvUkc.TRcVXj("ØÈ\u000fI/«±Ä¦\u0011u0v\u008f¶¾ÑÛ[\u000e\u0012\u007fÉ", (AptETI.WATvjz.BbOYL & 65535) ^ 29069);
                kKUiDv = YBvUkc.NXZzvb("\u0015z1\u0096", ((AptETI.WATvjz.NEqOWq >>> 16) & 65535) ^ 15564);
                nDwDGI = YBvUkc.uwTqVV("·«\u001cóüÙ:\u009f", (AptETI.WATvjz.BbOYL & 65535) ^ 29315);
                int i2 = AptETI.WATvjz.WEOXeR & 65535;
                if ((YmQ ^ 1222) != 0) {
                    while (true) {
                        i = YmQ;
                        int i3 = i + 26;
                        if (i3 != 54) {
                            if (i3 == 154) {
                                YmQ = (i % 36) + i;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    YmQ = (YmQ + i) >> 56;
                }
                DMXwGr = YBvUkc.xXYjpf("ÜÿW&OZNQÃÑ", i2 ^ 13602);
                RIjsPR = YBvUkc.TRcVXj("È´ïa\"RNÜ·Ì", ((AptETI.WATvjz.SeDrjO >>> 16) & 65535) ^ 2277);
                LLmtnR = YBvUkc.NXZzvb("+\u009f\u008c\u0085EÀ\u009d\u009c\u0010g", (AptETI.WATvjz.rLXPVY & 65535) ^ 48997);
                YkYZVb = YBvUkc.uwTqVV("Ë\u0006Pç{\n«!¬e\u0089Á\u0094Åø", 472);
                qqxID = YBvUkc.xXYjpf("Ùvæ\u0005\u0084\u009c|\u0086\u0006\u008e(»¥r.+Síå5", (AptETI.WATvjz.WEOXeR & 65535) ^ 13617);
                buUnvf = YBvUkc.TRcVXj("\u0011o~¶\u000fÐ\u0089p(w^x", 0);
                kGlFug = YBvUkc.NXZzvb("âÔ\u0089Û\u007fªô5Êí", (AptETI.WATvjz.hEfLfk & 65535) ^ 64880);
                kVdGWl = YBvUkc.uwTqVV("@}Ã\u0080", ((AptETI.WATvjz.VhvPhR >>> 16) & 65535) ^ 31497);
                JFGOg = YBvUkc.xXYjpf("\"2Ï«º\u0080", ((AptETI.WATvjz.nVsFls >>> 16) & 65535) ^ 37725);
                return;
            }
            while (YmQ + 39 != 65) {
            }
            while (true) {
                YmQ = ((YmQ * 81) >> 27) ^ 1468;
            }
        }

        public static boolean tOMWBZ() {
            return MZpxs;
        }
    }

    public static class QfGPiq {
        private static String DfWirb = null;
        public static int KPG = 5233;
        static String mUtuKk = null;
        static final Method nwZgEu;
        public static int rDX = 6547;

        static {
            int i;
            int i2;
            mcn(false);
            DfWirb = mUtuKk;
            if (KPG <= 5232) {
                while (true) {
                    i2 = KPG;
                    int i3 = i2 + 26;
                    if (i3 == 53) {
                        KPG = (i2 >> FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) >> 91;
                        break;
                    } else if (i3 != 204) {
                        if (i3 == 240) {
                            KPG = (KPG ^ 2202) * 72;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    KPG = (KPG + i2) % 88;
                    KPG = (KPG ^ 2202) * 72;
                }
            }
            Class clsNQWvOb = QBglKt.nQWvOb(QBglKt.QpUdPK.SYSTEM_OS);
            String strIntern = mUtuKk.intern();
            if (KPG <= 5232) {
                while (true) {
                    i = KPG;
                    int i4 = i + 39;
                    if (i4 == 88) {
                        break;
                    } else if (i4 == 240) {
                        KPG = (i * 89) ^ 1823;
                    }
                }
                KPG = ((i + i) ^ 4866) * 65;
            }
            nwZgEu = QBglKt.GWNLZk(clsNQWvOb, strIntern, String.class);
        }

        private QfGPiq() {
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x009e A[LOOP:5: B:44:0x009e->B:75:0x009e, LOOP_START] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ac -> B:40:0x0090). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static long DEftgL(java.lang.String r8) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.QfGPiq.DEftgL(java.lang.String):long");
        }

        public static void mcn(boolean z) {
            mUtuKk = YBvUkc.NXZzvb("\u008bî9Z", 249);
        }
    }

    public static class TTHBeD {
        static String GuQzOV = null;
        public static int LjJ = 4847;
        public static int XDK = 6708;
        static final Field bsgYcE;
        static final Field kOYlkz;
        static String tUmBwb;

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        static {
            /*
                r0 = 0
                xXr(r0)
                tnFwLsIKi.QBglKt$QpUdPK r0 = tnFwLsIKi.QBglKt.QpUdPK.STRUCT_STAT
                java.lang.Class r0 = tnFwLsIKi.QBglKt.nQWvOb(r0)
                java.lang.String r1 = tnFwLsIKi.GQrwxA.TTHBeD.tUmBwb
                int r2 = tnFwLsIKi.GQrwxA.TTHBeD.XDK
                r2 = r2 ^ 6708(0x1a34, float:9.4E-42)
                if (r2 == 0) goto L3e
            L12:
                int r0 = tnFwLsIKi.GQrwxA.TTHBeD.XDK
                int r1 = r0 + 13
                r2 = 70
                if (r1 == r2) goto L38
                r2 = 202(0xca, float:2.83E-43)
                if (r1 == r2) goto L34
                r2 = 245(0xf5, float:3.43E-43)
                if (r1 == r2) goto L30
                r2 = 295(0x127, float:4.13E-43)
                if (r1 == r2) goto L27
                goto L12
            L27:
                int r1 = r0 * 63
                r1 = r1 ^ 1563(0x61b, float:2.19E-42)
                int r1 = r1 % 68
            L2d:
                tnFwLsIKi.GQrwxA.TTHBeD.XDK = r1
                goto L34
            L30:
                int r1 = r0 * 14
            L32:
                int r1 = r1 + r0
                goto L2d
            L34:
                int r1 = tnFwLsIKi.GQrwxA.TTHBeD.XDK
                int r1 = r1 + r0
                goto L32
            L38:
                r1 = r0 ^ 1231(0x4cf, float:1.725E-42)
                int r1 = r1 + r0
                tnFwLsIKi.GQrwxA.TTHBeD.XDK = r1
                goto L12
            L3e:
                java.lang.String r1 = r1.intern()
                java.lang.reflect.Field r1 = tnFwLsIKi.QBglKt.GLxpUZ(r0, r1)
                tnFwLsIKi.GQrwxA.TTHBeD.kOYlkz = r1
                java.lang.String r1 = tnFwLsIKi.GQrwxA.TTHBeD.GuQzOV
                java.lang.String r1 = r1.intern()
                java.lang.reflect.Field r0 = tnFwLsIKi.QBglKt.GLxpUZ(r0, r1)
                tnFwLsIKi.GQrwxA.TTHBeD.bsgYcE = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.TTHBeD.<clinit>():void");
        }

        private TTHBeD() {
        }

        public static void xXr(boolean z) {
            int i;
            tUmBwb = YBvUkc.NXZzvb("J¡ÏÑÄïµ¤", 15);
            if ((XDK ^ 6708) == 0) {
                GuQzOV = YBvUkc.uwTqVV("Ë<\u008cÙpgÅ\u0097", 7);
            } else {
                do {
                    i = XDK;
                } while (i + 13 != 10);
                while (true) {
                    XDK = (XDK ^ 3439) + i + i;
                }
            }
        }
    }

    public static class TVAszU {
        private static final boolean DfWOGZ;
        static String EGWRQB = null;
        static String EYiUKb = null;
        static String EpqKzO = null;
        static String GPufhO = null;
        static String GYqpfg = null;
        static String GswhCU = null;
        static String Kfbcw = null;
        private static final boolean RCWMzQ;
        static String REMpcv = null;
        static String RehZGd = null;
        public static int Xmx = 2991;
        private static final boolean YlpeBf;
        static String bGREYW = null;
        static String cCqlAR = null;
        static String cgjRYk = null;
        private static final boolean ctrHIc;
        static String mNGacO = null;
        static String mkudUm = null;
        static String nXwcDr = null;
        static String nwAHQa = null;
        public static int rIk = 6852;
        static String tRWBKa;
        static String tnspqL;
        private static final boolean tuUYbf;
        private static final boolean tzznMQ;

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:572:0x08e1 -> B:583:0x0913). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        static {
            /*
                Method dump skipped, instruction units count: 4699
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.TVAszU.<clinit>():void");
        }

        private TVAszU() {
        }

        public static void EFS(boolean z) {
            int i;
            int i2;
            int i3;
            mNGacO = YBvUkc.uwTqVV("ÃO%ò©õ´\u000f\\", 287);
            EpqKzO = YBvUkc.xXYjpf("\u0014\rå\u0084\u008b¦WsI\u0083çë)L\u0018¦Î\u009d\u0095", ((AptETI.WATvjz.viPzNA >>> 16) & 65535) ^ 43171);
            int i4 = AptETI.WATvjz.viPzNA >>> 16;
            if ((rIk ^ 6852) != 0) {
                while (true) {
                    int i5 = rIk;
                    if (i5 + 65 == 6) {
                        rIk = ((i5 + i5) >> 115) + i5;
                    }
                }
            } else {
                nwAHQa = YBvUkc.TRcVXj("Ê\u009bvòÄ3 +ïr\u009b¹V\u0006ð¤Õ@õÐ?N\u001a'Ø¿\u0005³", (i4 & 65535) ^ 43942);
                tRWBKa = YBvUkc.NXZzvb("\u0015ÔÈ\u007fgL,,Ìqï\rÔ\u009e", (AptETI.WATvjz.qIJEMI & 65535) ^ 6467);
                int i6 = AptETI.WATvjz.vvUqqG & 65535;
                if (rIk > 6851) {
                    tnspqL = YBvUkc.uwTqVV("\u0080=þ\u008d\ruD3\u0089\u000e\u0088\u0015\u000e", i6 ^ 51841);
                    EYiUKb = YBvUkc.xXYjpf("\u000eºr#¢¦\u00ad5+\u0087o", ((AptETI.WATvjz.vvUqqG >>> 16) & 65535) ^ 40181);
                    Kfbcw = YBvUkc.TRcVXj("?X\u001b\u0011ÃQóË:", (AptETI.WATvjz.RMHjHv & 65535) ^ 12918);
                    String strNXZzvb = YBvUkc.NXZzvb("\u00adíªQ\u008a-ÜÆ7Þ\u0083\u008c\u0016\u000eßÓ\u0013ö\u0088o", ((AptETI.WATvjz.SeDrjO >>> 16) & 65535) ^ 2731);
                    if (Xmx <= 2990) {
                        do {
                            i2 = Xmx;
                        } while (i2 + 13 != 84);
                        Xmx = ((i2 >> 94) ^ 1358) + i2;
                        if ((rIk ^ 6852) != 0) {
                            while (true) {
                                i3 = rIk;
                                int i7 = i3 + 52;
                                if (i7 == 23) {
                                    break;
                                } else if (i7 == 44) {
                                    rIk = (i3 >> 46) ^ 5412;
                                }
                            }
                            while (true) {
                                rIk = ((rIk + i3) + i3) >> 98;
                            }
                        }
                    }
                    REMpcv = strNXZzvb;
                    mkudUm = YBvUkc.uwTqVV("Ù½\u0016b3\u0098\u0015H", 316);
                    nXwcDr = YBvUkc.xXYjpf("ñÈÏ\u0091H\\Õ\u007fýÁºåa³\u00ad¤é", 449);
                    GswhCU = YBvUkc.TRcVXj("\u009e¶8q\u0016fÇºøÕ\"C", (AptETI.WATvjz.vvUqqG & 65535) ^ 51478);
                    cCqlAR = YBvUkc.NXZzvb("68\u009cø\u001bM\u0099", 199);
                    EGWRQB = YBvUkc.uwTqVV("ô\u00110\u001d»{T", (AptETI.WATvjz.VhvPhR & 65535) ^ 27503);
                    int i8 = AptETI.WATvjz.NEqOWq >>> 16;
                    if (rIk <= 6851) {
                        do {
                            int i9 = rIk;
                            i = i9 + 78;
                            if (i != 9) {
                                if (i == 37) {
                                    rIk = b0.A(i9, i9, i9, 93);
                                } else if (i == 152) {
                                    rIk = (rIk % FacebookMediationAdapter.ERROR_NULL_CONTEXT) * 98;
                                }
                            }
                            rIk = b0.B(rIk, i9, 30, 78);
                            rIk = (rIk % FacebookMediationAdapter.ERROR_NULL_CONTEXT) * 98;
                        } while (i != 204);
                        while (true) {
                            rIk >>= 26;
                        }
                    }
                    RehZGd = YBvUkc.xXYjpf("Â¦\u000e\fi\u0012\u009cä¨èÇ+fè", (i8 & 65535) ^ 15449);
                    cgjRYk = YBvUkc.TRcVXj("Ä¬\u0017O0\u007f\u0096\u0080", (AptETI.WATvjz.SeDrjO & 65535) ^ 11635);
                    GPufhO = YBvUkc.NXZzvb("·\u0017\u0004\u0012áqd", (AptETI.WATvjz.pKLKek & 65535) ^ 16069);
                    bGREYW = YBvUkc.uwTqVV("Q\u0090ç[ð\u0096'£4Î\u0018c\u0004ce¶\u0006Ö÷P\u0007fu", (AptETI.WATvjz.hZBQFP & 65535) ^ 50724);
                    GYqpfg = YBvUkc.xXYjpf("Ù[{Ñ\u0096õÞÊÌ", 492);
                    return;
                }
                while (true) {
                    int i10 = rIk;
                    int i11 = i10 + 13;
                    if (i11 == 9) {
                        rIk = ((i10 >> 104) * 126) % 65;
                        break;
                    } else if (i11 == 200) {
                        break;
                    }
                }
                while (true) {
                    rIk = b0.m(rIk, 57, 6, 47);
                }
            }
        }

        public static boolean LfHQaR() {
            return tuUYbf;
        }

        public static boolean bWRMHG() {
            return YlpeBf;
        }

        public static boolean cFzAQV() {
            return ctrHIc;
        }

        public static boolean kWgHjS() {
            return tzznMQ;
        }

        public static boolean mfvgKd() {
            return DfWOGZ;
        }

        public static boolean nTLXej() {
            return RCWMzQ;
        }
    }

    public static class UzJNCD {
        static String DAAWEZ = null;
        static String DpJScc = null;
        static String DqIUND = null;
        static String EGdkdg = null;
        static String EWqWwI = null;
        static String GIDnfD = null;
        static String GgsftN = null;
        static String GnXzMm = null;
        static String GrVvle = null;
        static String GseMn = null;
        public static int HDE = 4544;
        static String JSaPZa = null;
        static String JuAmrY = null;
        static String JuzbFV = null;
        static String TdQfu = null;
        public static int VvD = 2890;
        private static final Class<?> YAupTa;
        static String YYaIAa;
        static String YbnZGw;
        static String YhtYbZ;
        static String YsWsEJ;
        static String bHuCNN;
        static String bKFZlA;
        static String bWgZer;
        static String bXApTY;
        static String dKzUL;
        static String kKsmJQ;
        static String kYpWhJ;
        static final String[] knjQRz;
        static final Method mcdYGM;
        static String mrStsH;
        static String nFUblP;
        static String nNclMK;
        static String nxMlBU;
        static String tEvmXN;
        static String tVeLLg;
        static final long tWMkGE;
        static String tglpOT;
        static String trxcMl;
        static final Field tvLlBK;

        public static class MXTDuA {
            static String DGuKdO = null;
            static String DMfISU = null;
            static final int DPReZH;
            static String DQiUbZ = null;
            static String EBWNOp = null;
            static final int EDeDCT;
            static String ERIOjb = null;
            static final int EeIJmf;
            static final int EqMiaL;
            static String EqrEIf = null;
            static final int EtHPZx;
            static String EzZiix = null;
            static String GGLDDg = null;
            static String GOFKuR = null;
            static final int GTsNhn;
            private static final Class<?> GXjqPf;
            static String GfkHRs = null;
            static final int GzfYbw;
            static final int JDZmQO;
            static String LWTUQq = null;
            static final int LYtqdm;
            static String LuAXOQ = null;
            static String LwxEeX = null;
            static String NBzjw = null;
            static String RLlhax = null;
            static String RYWaGs = null;
            public static int VZj = 9928;
            static final int YbULmv;
            static String YprLLY = null;
            static final int bBqHJW;
            static final int bQkGdq;
            static String cBgKq = null;
            static final int cFnUiJ;
            static final int cNKtqt;
            static final int cUTHFw;
            static final int ctLBBT;
            static final int cxHbWn;
            static final int cxxVOt;
            static final int kYfMNt;
            static String kfNNTh = null;
            static final int kstdFp;
            static final int mBbHNK;
            static String mInIEH = null;
            static final int mZAeWG;
            static String mjfLGJ = null;
            static final int mzwuRU;
            static final int nCMkbc;
            static final int nNFVPT;
            static final int nYKzDf;
            static final int nbAEqz;
            static String nxbxGF = null;
            static final int tavuEf;
            static final int tvvrPq;
            public static int zkD = 4379;

            /* JADX WARN: Removed duplicated region for block: B:1935:0x0582 A[EDGE_INSN: B:1935:0x0582->B:316:0x0582 BREAK  A[LOOP:43: B:314:0x0578->B:324:0x059d], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:1937:0x0595 A[EDGE_INSN: B:1937:0x0595->B:1940:? BREAK  A[LOOP:44: B:316:0x0582->B:1939:?], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:318:0x058a  */
            /* JADX WARN: Removed duplicated region for block: B:324:0x059d A[LOOP:43: B:314:0x0578->B:324:0x059d, LOOP_END] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1089:0x1209 -> B:1048:0x116a). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1689:0x1bba -> B:1690:0x1bbc). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            static {
                /*
                    Method dump skipped, instruction units count: 7442
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.UzJNCD.MXTDuA.<clinit>():void");
            }

            private MXTDuA() {
            }

            public static void rZu(boolean z) {
                int i;
                int i2;
                int i3;
                int i4;
                mInIEH = YBvUkc.NXZzvb("¬A\u0092%Ä\u0096#", 188);
                nxbxGF = YBvUkc.uwTqVV("lê\u0007\u008aû", 262);
                EBWNOp = YBvUkc.xXYjpf(",+¹¥\u000eø¬×¦\u001b»", 51);
                NBzjw = YBvUkc.TRcVXj("Õ|\u0015v~\u0096î\u0084/\u001cg\u0016®Îõ", (AptETI.WATvjz.viPzNA & 65535) ^ 32763);
                RYWaGs = YBvUkc.NXZzvb(" å&{©\n¶Ø\u0092", ((AptETI.WATvjz.NZNWkR >>> 16) & 65535) ^ 49660);
                ERIOjb = YBvUkc.uwTqVV("LAæ·\t3Ta¾¹=(y", (AptETI.WATvjz.pVaSYV & 65535) ^ 8547);
                if ((zkD ^ 4379) != 0) {
                    while (true) {
                        int i5 = zkD;
                        int i6 = i5 + 78;
                        if (i6 != 19) {
                            if (i6 == 140) {
                                zkD = (i5 >> 21) % 79;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    zkD = ((zkD ^ 5075) >> 102) % 88;
                }
                EzZiix = YBvUkc.xXYjpf("útÔ[l\u0010EÂ8\u001c\u000fT/", 70);
                DGuKdO = YBvUkc.TRcVXj(",\bdt÷®£Û`\fJ²â\u0090\u0099;\u0016s", (AptETI.WATvjz.kKnEPr & 65535) ^ 40629);
                LuAXOQ = YBvUkc.NXZzvb(";3\u0003ÇBS\b\u00997'\u001dáw\r2©Á\bI\u0085C\u0000", (AptETI.WATvjz.BbOYL & 65535) ^ 29594);
                GGLDDg = YBvUkc.uwTqVV(">\u009btNÙ_)ù\u00adø", ((AptETI.WATvjz.kKnEPr >>> 16) & 65535) ^ 25156);
                String strXXYjpf = YBvUkc.xXYjpf("AGÛÎ²ÕL`\u0002´\u0080Ç¡C", (AptETI.WATvjz.BbOYL & 65535) ^ 29467);
                if ((VZj ^ 9928) != 0) {
                    do {
                        int i7 = VZj;
                        i2 = i7 + 13;
                        if (i2 != 30) {
                            if (i2 == 61) {
                                VZj = ((i7 ^ 5284) % 37) ^ 3770;
                                if ((zkD ^ 4379) != 0) {
                                    while (true) {
                                        int i8 = zkD;
                                        int i9 = i8 + 39;
                                        if (i9 != 87) {
                                            if (i9 == 182) {
                                                zkD = (i8 + i8) >> 112;
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    while (true) {
                                        zkD = (zkD >> 29) >> 75;
                                    }
                                }
                            }
                        }
                        VZj = (VZj ^ 2145) * 61;
                        if (zkD <= 4378) {
                            do {
                                i3 = zkD;
                                i4 = i3 + 65;
                                if (i4 != 7) {
                                    if (i4 == 66) {
                                        zkD = (i3 * 10476) >> 90;
                                    } else if (i4 != 150) {
                                    }
                                    zkD = ((zkD >> 59) % 32) + i3;
                                }
                                while (true) {
                                    zkD *= 1407;
                                }
                            } while (i4 != 161);
                            zkD = (i3 >> 57) + i3;
                        }
                        while (true) {
                            VZj = (VZj % 87) ^ 5961;
                        }
                    } while (i2 != 234);
                    while (true) {
                        VZj = (VZj % 87) ^ 5961;
                    }
                } else {
                    RLlhax = strXXYjpf;
                    DMfISU = YBvUkc.TRcVXj("w\u0006eO%»üÇ\u0004e\u001eFÆî", ((AptETI.WATvjz.WEOXeR >>> 16) & 65535) ^ 16551);
                    kfNNTh = YBvUkc.NXZzvb("»Û\u0004mùu", 241);
                    GOFKuR = YBvUkc.uwTqVV("\u0083\u001bd[:\u0098\u0003\u0091\u0011\u000ekP", ((AptETI.WATvjz.zBBcD >>> 16) & 65535) ^ 2598);
                    EqrEIf = YBvUkc.xXYjpf("6q\u0019\u007fcÿÕs", 104);
                    GfkHRs = YBvUkc.TRcVXj("\u008a5\u0001\u007fpCÃ¤ñ\u009f§*", (AptETI.WATvjz.qQHKYR & 65535) ^ 38884);
                    if ((zkD ^ 4379) == 0) {
                        cBgKq = YBvUkc.NXZzvb("\u008eFd\u0097±", 253);
                        mjfLGJ = YBvUkc.uwTqVV("\u0097=m2ú", ((AptETI.WATvjz.viPzNA >>> 16) & 65535) ^ 43019);
                        LWTUQq = YBvUkc.xXYjpf("}\u001au(", 121);
                        YprLLY = YBvUkc.TRcVXj("ÂãÏ\"Dj\u008fÑ", (AptETI.WATvjz.NTbXde & 65535) ^ 33275);
                        LwxEeX = YBvUkc.NXZzvb("$AÎa®m!ôÆn\u009bÏññÍ\u009d", 262);
                        DQiUbZ = YBvUkc.uwTqVV("®ÉÝ=\b\u0002©mYs\u009e3\u007fôu{E", (AptETI.WATvjz.vuYcpU & 65535) ^ 57566);
                        return;
                    }
                    while (true) {
                        i = zkD;
                        int i10 = i + 91;
                        if (i10 == 83) {
                            zkD = (i ^ 1022) * 89;
                        } else if (i10 == 94) {
                            zkD = ((i ^ 1162) * 55) + i;
                            break;
                        } else if (i10 == 101) {
                            break;
                        }
                    }
                    while (true) {
                        zkD = (zkD + i) * 29;
                    }
                }
            }
        }

        public static class UJQHEh {
            static final Field DLpGPc;
            static String EzsuPb = null;
            public static int KJG = 3194;
            public static int MAx = 1043;
            static final int cNchBs;
            static String kWEnkM;
            static String kmgZWt;
            static String kqGmHJ;
            static String mBZCYZ;
            static String mSYvbf;
            static String mhtYFF;

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            static {
                /*
                    Method dump skipped, instruction units count: 795
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.UzJNCD.UJQHEh.<clinit>():void");
            }

            private UJQHEh() {
            }

            public static void PzI(boolean z) {
                int i;
                int i2;
                mhtYFF = YBvUkc.TRcVXj("ÿi\u009e¨]\u0018þ©", 408);
                int i3 = AptETI.WATvjz.pbcqWv;
                int i4 = KJG;
                if ((i4 ^ 3194) != 0) {
                    while (true) {
                        int i5 = KJG;
                        if (i5 + 26 == 87) {
                            KJG = b0.C(i5, 40, 33, 44);
                        }
                    }
                } else {
                    int i6 = (i3 >>> 16) & 65535;
                    if ((i4 ^ 3194) != 0) {
                        do {
                            i = KJG;
                            i2 = i + 13;
                            if (i2 == 22) {
                                while (true) {
                                    KJG = ((KJG ^ 1750) + i) >> FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
                                }
                            }
                        } while (i2 != 189);
                        while (true) {
                            KJG = KJG + i + i;
                        }
                    } else {
                        kWEnkM = YBvUkc.NXZzvb("Ú\u009b\\¬\u0018æõ", i6 ^ 34868);
                        String strUwTqVV = YBvUkc.uwTqVV("\u001b\u0097ÿ[Gæ¦", 776);
                        if (KJG > 3193) {
                            mBZCYZ = strUwTqVV;
                            kqGmHJ = YBvUkc.xXYjpf("Y6±ã\u009fÒæ\u001eMË»ê\u0096û", 222);
                        } else {
                            while (true) {
                                int i7 = KJG;
                                if (i7 + 39 == 67) {
                                    KJG = (i7 >> FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS) * 30;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:505:0x081e, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.VvD = (tnFwLsIKi.GQrwxA.UzJNCD.VvD >> 35) * 53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:741:0x0bc8, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.HDE = (tnFwLsIKi.GQrwxA.UzJNCD.HDE >> com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % 122;
         */
        /* JADX WARN: Code restructure failed: missing block: B:742:0x0bd4, code lost:
        
            if ((tnFwLsIKi.GQrwxA.UzJNCD.VvD ^ 2890) == 0) goto L1096;
         */
        /* JADX WARN: Code restructure failed: missing block: B:753:0x029d, code lost:
        
            r0 = (tnFwLsIKi.GQrwxA.UzJNCD.VvD * 87) >> 56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:756:0x0826, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.VvD = (tnFwLsIKi.GQrwxA.UzJNCD.VvD * 23) >> 93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:760:0x0afc, code lost:
        
            r0 = (tnFwLsIKi.GQrwxA.UzJNCD.VvD * 67) + r1;
         */
        /* JADX WARN: Removed duplicated region for block: B:1108:0x054c A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:316:0x0528  */
        static {
            /*
                Method dump skipped, instruction units count: 3053
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.UzJNCD.<clinit>():void");
        }

        private UzJNCD() {
        }

        public static void Dii(boolean z) {
            GIDnfD = YBvUkc.TRcVXj("Æ£×øÙ", (AptETI.WATvjz.hZBQFP & 65535) ^ 50683);
            JSaPZa = YBvUkc.NXZzvb("ïê\u001bÖª", 440);
            EWqWwI = YBvUkc.uwTqVV("õ°\u001fGi1\u009d", ((AptETI.WATvjz.rLXPVY >>> 16) & 65535) ^ 39391);
            nNclMK = YBvUkc.xXYjpf("\b\u0012\u0082\u009dj\b\u0007W", ((AptETI.WATvjz.BbOYL >>> 16) & 65535) ^ 57867);
            trxcMl = YBvUkc.TRcVXj("%®\"õe\u009f", (AptETI.WATvjz.qwxOfV & 65535) ^ 6198);
            mrStsH = YBvUkc.NXZzvb("&)e¸}\u0010\u0004", 450);
            dKzUL = YBvUkc.uwTqVV(",á\u009b\u0006", (AptETI.WATvjz.pKLKek & 65535) ^ 15679);
            kYpWhJ = YBvUkc.xXYjpf("zv", 543);
            kKsmJQ = YBvUkc.TRcVXj("\u0014ò¢ÁHóÖ/D\t!Þ", (AptETI.WATvjz.NTbXde & 65535) ^ 33519);
            GseMn = YBvUkc.NXZzvb("Ø\u009f65\n", 464);
            DpJScc = YBvUkc.uwTqVV("\u0096\u0002\u0015lMÀ\u0010", (AptETI.WATvjz.hZBQFP & 65535) ^ 50248);
            bHuCNN = YBvUkc.xXYjpf("Þ\u009e N\u0013\u0017", (AptETI.WATvjz.zBBcD & 65535) ^ 11456);
            bXApTY = YBvUkc.TRcVXj("\u00ad\u0017U;N\u0019\u0000ÙBåÌ1°\u0080", (AptETI.WATvjz.NEqOWq & 65535) ^ 46114);
            GgsftN = YBvUkc.NXZzvb(".9\tó", (AptETI.WATvjz.WEOXeR & 65535) ^ 13973);
            tglpOT = YBvUkc.uwTqVV("\u0002I§½", ((AptETI.WATvjz.pKLKek >>> 16) & 65535) ^ 58944);
            tEvmXN = YBvUkc.xXYjpf("7û¶8", ((AptETI.WATvjz.BbOYL >>> 16) & 65535) ^ 57911);
            YsWsEJ = YBvUkc.TRcVXj("î\u0017i\u0004", ((AptETI.WATvjz.SeDrjO >>> 16) & 65535) ^ 2247);
            bKFZlA = YBvUkc.NXZzvb("'s¼BT\u000faë$", 483);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        
            if (tnFwLsIKi.GQrwxA.UzJNCD.VvD <= 2889) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.HDE = (tnFwLsIKi.GQrwxA.UzJNCD.HDE % 53) >> 126;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        
            if ((tnFwLsIKi.GQrwxA.UzJNCD.VvD ^ 2890) == 0) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
        
            r0 = tnFwLsIKi.GQrwxA.UzJNCD.VvD;
            r1 = r0 + 26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
        
            if (r1 == 23) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
        
            if (r1 == 123) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
        
            if (r1 == 281) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
        
            if (r1 == 379) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.VvD = (r0 % 67) ^ 2464;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
        
            r0 = (tnFwLsIKi.GQrwxA.UzJNCD.VvD + r0) >> 16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.VvD = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0078, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.VvD = ((tnFwLsIKi.GQrwxA.UzJNCD.VvD % 52) * 43) ^ 4099;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0082, code lost:
        
            r0 = ((tnFwLsIKi.GQrwxA.UzJNCD.VvD >> 47) >> 63) ^ 4412;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
        
            tnFwLsIKi.GQrwxA.UzJNCD.VvD = ((tnFwLsIKi.GQrwxA.UzJNCD.VvD % 52) * 43) ^ 4099;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.String EGnDqC() {
            /*
                java.lang.reflect.Method r0 = tnFwLsIKi.GQrwxA.UzJNCD.mcdYGM
                r1 = 0
                if (r0 == 0) goto L94
                r2 = 0
                java.lang.Object[] r2 = new java.lang.Object[r2]
                int r3 = tnFwLsIKi.GQrwxA.UzJNCD.HDE
                r3 = r3 ^ 4544(0x11c0, float:6.368E-42)
                if (r3 == 0) goto L8b
                int r3 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                r3 = r3 ^ 2890(0xb4a, float:4.05E-42)
                if (r3 == 0) goto L26
            L14:
                int r0 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                int r0 = r0 + 39
                r1 = 96
                if (r0 == r1) goto L1d
                goto L14
            L1d:
                int r0 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                r0 = r0 ^ 3398(0xd46, float:4.762E-42)
                int r0 = r0 >> 107
                tnFwLsIKi.GQrwxA.UzJNCD.VvD = r0
                goto L1d
            L26:
                int r3 = tnFwLsIKi.GQrwxA.UzJNCD.HDE
                int r4 = r3 + 26
                r5 = 69
                if (r4 == r5) goto L44
                r5 = 181(0xb5, float:2.54E-43)
                if (r4 == r5) goto L37
                r3 = 214(0xd6, float:3.0E-43)
                if (r4 == r3) goto L48
                goto L26
            L37:
                int r3 = androidx.camera.camera2.adapter.b0.r(r3, r3, r3, r3)
                tnFwLsIKi.GQrwxA.UzJNCD.HDE = r3
                int r3 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                r4 = 2889(0xb49, float:4.048E-42)
                if (r3 > r4) goto L8b
                goto L56
            L44:
                r3 = r3 ^ 8083(0x1f93, float:1.1327E-41)
                tnFwLsIKi.GQrwxA.UzJNCD.HDE = r3
            L48:
                int r3 = tnFwLsIKi.GQrwxA.UzJNCD.HDE
                int r3 = r3 % 53
                int r3 = r3 >> 126
                tnFwLsIKi.GQrwxA.UzJNCD.HDE = r3
                int r3 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                r3 = r3 ^ 2890(0xb4a, float:4.05E-42)
                if (r3 == 0) goto L8b
            L56:
                int r0 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                int r1 = r0 + 26
                r2 = 23
                if (r1 == r2) goto L71
                r2 = 123(0x7b, float:1.72E-43)
                if (r1 == r2) goto L6b
                r0 = 281(0x119, float:3.94E-43)
                if (r1 == r0) goto L78
                r0 = 379(0x17b, float:5.31E-43)
                if (r1 == r0) goto L82
                goto L56
            L6b:
                int r1 = r0 % 67
                r1 = r1 ^ 2464(0x9a0, float:3.453E-42)
                tnFwLsIKi.GQrwxA.UzJNCD.VvD = r1
            L71:
                int r1 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                int r1 = r1 + r0
                int r0 = r1 >> 16
            L76:
                tnFwLsIKi.GQrwxA.UzJNCD.VvD = r0
            L78:
                int r0 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                int r0 = r0 % 52
                int r0 = r0 * 43
                r0 = r0 ^ 4099(0x1003, float:5.744E-42)
                tnFwLsIKi.GQrwxA.UzJNCD.VvD = r0
            L82:
                int r0 = tnFwLsIKi.GQrwxA.UzJNCD.VvD
                int r0 = r0 >> 47
                int r0 = r0 >> 63
                r0 = r0 ^ 4412(0x113c, float:6.183E-42)
                goto L76
            L8b:
                java.lang.Object r0 = tnFwLsIKi.QBglKt.WknFU(r1, r0, r2)
                if (r0 == 0) goto L94
                java.lang.String r0 = (java.lang.String) r0
                return r0
            L94:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.UzJNCD.EGnDqC():java.lang.String");
        }
    }

    static {
        int i;
        if ((6887 ^ 6887) != 0) {
            while (true) {
                int i2 = zcU;
                int i3 = i2 + 26;
                if (i3 == 28) {
                    while (true) {
                        zcU = b0.l(zcU, FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, 121, i2);
                    }
                } else if (i3 == 96) {
                    zcU = i2 ^ 3549;
                    break;
                } else if (i3 == 190) {
                    zcU = (i2 % 33) % 85;
                }
            }
        }
        zpH = 5744;
        McX(false);
        bMFzEG = qTrRE;
        String str = mqEhAf;
        if (zcU > 6886) {
            RKPRWr = str;
            mhfEnr = IuCfVI.RLBXJd(GQrwxA.class);
            return;
        }
        while (true) {
            i = zcU;
            int i4 = i + 13;
            if (i4 == 43) {
                while (true) {
                    zcU = b0.v(zcU, 32, 97, 98);
                }
            } else {
                if (i4 == 112) {
                    break;
                }
                if (i4 == 143) {
                    while (true) {
                        zcU = ((zcU * 55) >> 81) ^ 5097;
                    }
                } else if (i4 == 331) {
                    zcU = ((i ^ 5148) % 27) >> FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
                    break;
                }
            }
        }
        while (true) {
            zcU = ((zcU ^ 1782) * 80) + i;
        }
    }

    private GQrwxA() {
    }

    public static void McX(boolean z) {
        int i;
        int i2 = AptETI.WATvjz.pshZuY >>> 16;
        int i3 = zcU;
        if (i3 <= 6886) {
            while (true) {
                i = zcU;
                int i4 = i + 13;
                if (i4 == 17) {
                    zcU = (i ^ 3367) + i;
                    break;
                } else if (i4 == 185) {
                    zcU = ((i * 50) >> 74) ^ 2038;
                } else if (i4 == 375) {
                    break;
                }
            }
            while (true) {
                zcU = (zcU + i) ^ 1150;
            }
        } else {
            int i5 = i2 & 65535;
            if ((i3 ^ 6887) == 0) {
                qTrRE = YBvUkc.xXYjpf("\u001e1²°\u000b8+\u0003öÉújT@\u0097ã¯\u001bi5{Ê\u009bç\u009e\u0003\u009c©\nÍ\u0088]", i5 ^ 57015);
                mqEhAf = YBvUkc.TRcVXj("¥à\u009fÈ¥§hçTn\u0096", 50);
            } else {
                while (zcU + 26 != 21) {
                }
                while (true) {
                    zcU ^= 6520;
                }
            }
        }
    }

    public static class KHZjjP {
        public static int DFJ = 2819;
        public static int MQl = 7505;

        private KHZjjP() {
        }

        /* JADX WARN: Path cross not found for [B:89:?, B:85:?], limit reached: 99 */
        /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x006b A[EDGE_INSN: B:87:0x006b->B:35:0x006b BREAK  A[LOOP:4: B:28:0x0059->B:90:?], SYNTHETIC] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static boolean DPfkmh() {
            /*
                Method dump skipped, instruction units count: 233
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KHZjjP.DPfkmh():boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
        
            if (r4 <= 2818) goto L77;
         */
        /* JADX WARN: Path cross not found for [B:77:?, B:74:?], limit reached: 76 */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00be A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00be -> B:43:0x0099). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static long EieLss(tnFwLsIKi.WGDMRJ r3, java.lang.String r4, java.lang.String r5, long r6) {
            /*
                Method dump skipped, instruction units count: 209
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KHZjjP.EieLss(tnFwLsIKi.WGDMRJ, java.lang.String, java.lang.String, long):long");
        }

        public static String LreHZa(WGDMRJ wgdmrj, String str, String str2, String str3) {
            int i;
            if (!KKiDeF.tGnQXi || !KKiDeF.teimQc) {
                return str3;
            }
            Context context = wgdmrj.GIRFXE;
            if ((DFJ ^ 2819) != 0) {
                while (true) {
                    i = DFJ;
                    int i2 = i + 26;
                    if (i2 != 31) {
                        if (i2 == 87) {
                            DFJ = ((i ^ 3274) * 118) + i;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                DFJ = b0.x(DFJ, 113, 104, i);
            }
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        }

        /* JADX WARN: Removed duplicated region for block: B:66:0x00f4 A[LOOP:4: B:66:0x00f4->B:105:0x00f4, LOOP_START] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0104  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00b2 -> B:64:0x00ed). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static android.content.SharedPreferences.Editor RIdcZx(android.content.SharedPreferences r4) {
            /*
                Method dump skipped, instruction units count: 321
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KHZjjP.RIdcZx(android.content.SharedPreferences):android.content.SharedPreferences$Editor");
        }

        public static void YLprCw(String str, int i, SharedPreferences.Editor editor) {
            int i2;
            if (KKiDeF.DxrKiu) {
                if (DFJ <= 2818) {
                    while (true) {
                        i2 = DFJ;
                        int i3 = i2 + 26;
                        if (i3 == 40) {
                            DFJ = (i2 % 63) % 85;
                        } else if (i3 == 88) {
                            break;
                        }
                    }
                    DFJ = (i2 % 34) % 77;
                }
                editor.putInt(str, i);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0037, code lost:
        
            r1 = tnFwLsIKi.GQrwxA.KHZjjP.DFJ ^ 5788;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void YfDdcF(java.lang.String r1, java.lang.String r2, android.content.SharedPreferences.Editor r3) {
            /*
                boolean r0 = tnFwLsIKi.GQrwxA.KKiDeF.JugutA()
                if (r0 == 0) goto L42
                int r0 = tnFwLsIKi.GQrwxA.KHZjjP.DFJ
                r0 = r0 ^ 2819(0xb03, float:3.95E-42)
                if (r0 == 0) goto L3f
            Lc:
                int r0 = tnFwLsIKi.GQrwxA.KHZjjP.DFJ
                int r1 = r0 + 26
                r2 = 97
                if (r1 == r2) goto L31
                r2 = 145(0x91, float:2.03E-43)
                if (r1 == r2) goto L29
                r2 = 221(0xdd, float:3.1E-43)
                if (r1 == r2) goto L3a
                r2 = 268(0x10c, float:3.76E-43)
                if (r1 == r2) goto L21
                goto Lc
            L21:
                r1 = 7
                int r1 = androidx.camera.camera2.adapter.b0.y(r0, r0, r1, r0)
                tnFwLsIKi.GQrwxA.KHZjjP.DFJ = r1
                goto L31
            L29:
                int r1 = tnFwLsIKi.GQrwxA.KHZjjP.DFJ
                r1 = r1 ^ 2379(0x94b, float:3.334E-42)
                int r1 = r1 + r0
                tnFwLsIKi.GQrwxA.KHZjjP.DFJ = r1
                goto L29
            L31:
                int r1 = tnFwLsIKi.GQrwxA.KHZjjP.DFJ
                r1 = r1 ^ 2048(0x800, float:2.87E-42)
                int r1 = r1 * 52
            L37:
                int r1 = r1 + r0
                tnFwLsIKi.GQrwxA.KHZjjP.DFJ = r1
            L3a:
                int r1 = tnFwLsIKi.GQrwxA.KHZjjP.DFJ
                r1 = r1 ^ 5788(0x169c, float:8.111E-42)
                goto L37
            L3f:
                r3.putString(r1, r2)
            L42:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.GQrwxA.KHZjjP.YfDdcF(java.lang.String, java.lang.String, android.content.SharedPreferences$Editor):void");
        }

        public static int YfLDeK(WGDMRJ wgdmrj, String str, String str2, int i) {
            int i2;
            int i3;
            if (!KKiDeF.tGnQXi || !KKiDeF.tLeLaH) {
                return i;
            }
            Context context = wgdmrj.GIRFXE;
            if ((DFJ ^ 2819) != 0) {
                do {
                    i2 = DFJ;
                    i3 = i2 + 26;
                    if (i3 == 2) {
                        while (true) {
                            DFJ = (DFJ ^ 5263) >> 20;
                        }
                    }
                } while (i3 != 177);
                DFJ = b0.y(i2, i2, 43, i2);
            }
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        }

        public static void bPjnxx(WGDMRJ wgdmrj, String str, String str2, String str3) {
            SharedPreferences.Editor editorEdit;
            int i;
            if (KKiDeF.tGnQXi && KKiDeF.GLhqbk && KKiDeF.wQcGY) {
                boolean z = KKiDeF.EExVPp;
                if (DFJ <= 2818) {
                    while (true) {
                        i = DFJ;
                        int i2 = i + 39;
                        if (i2 != 63) {
                            if (i2 == 155) {
                                DFJ = i + i + i;
                                break;
                            } else if (i2 == 159) {
                                DFJ = (DFJ >> 30) + i;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        DFJ = ((DFJ * 56) ^ 3385) >> 69;
                        DFJ = (DFJ >> 30) + i;
                    }
                }
                if (!z || (editorEdit = wgdmrj.GIRFXE.getSharedPreferences(str, 0).edit()) == null) {
                    return;
                }
                editorEdit.putString(str2, str3);
                editorEdit.apply();
            }
        }

        public static boolean kABYKa(SharedPreferences sharedPreferences, String str) {
            int i;
            if (!KKiDeF.tGnQXi || !KKiDeF.kiEqiC) {
                return false;
            }
            if ((DFJ ^ 2819) != 0) {
                do {
                    i = DFJ;
                } while (i + 26 != 27);
                DFJ = ((i ^ 1910) + i) ^ 5462;
            }
            return sharedPreferences.contains(str);
        }

        public static void mraLua(String str, long j, SharedPreferences.Editor editor) {
            int i;
            int i2;
            if (!KKiDeF.LIADcZ) {
                return;
            }
            if ((MQl ^ 7505) == 0) {
                editor.putLong(str, j);
                return;
            }
            do {
                i = MQl;
                i2 = i + 26;
                if (i2 != 30) {
                    if (i2 != 222) {
                        if (i2 == 279) {
                            MQl = (i % 26) * 56;
                        }
                    }
                    MQl = (MQl * 7) ^ 2884;
                    break;
                }
                break;
            } while (i2 != 432);
            MQl = ((MQl >> 38) % 74) + i;
            if (DFJ <= 2818) {
                while (true) {
                    int i3 = DFJ;
                    int i4 = i3 + 52;
                    if (i4 == 58) {
                        DFJ = (i3 >> 81) >> 30;
                        break;
                    } else {
                        if (i4 == 216) {
                            break;
                        }
                        if (i4 == 231) {
                            DFJ = (i3 + i3) * 19;
                        } else if (i4 == 282) {
                            while (true) {
                                DFJ = (DFJ * 123) % 99;
                            }
                        }
                    }
                }
                while (true) {
                    DFJ = (DFJ >> 29) >> FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS;
                }
            }
            while (true) {
                MQl = ((MQl * 89) ^ 1894) % 11;
            }
        }

        public static boolean mrhEri() {
            int i;
            if (!KKiDeF.tGnQXi || !KKiDeF.GLhqbk) {
                return false;
            }
            if ((DFJ ^ 2819) == 0) {
                return true;
            }
            while (true) {
                i = DFJ;
                int i2 = i + 26;
                if (i2 == 46) {
                    while (true) {
                        DFJ = (DFJ >> 72) + i;
                    }
                } else if (i2 == 224) {
                    DFJ = ((i >> 96) * 118) + i;
                } else {
                    if (i2 == 330) {
                        DFJ = (i >> 9) * 125;
                        break;
                    }
                    if (i2 == 488) {
                        break;
                    }
                }
            }
            DFJ = ((DFJ + i) % 42) >> 126;
            return true;
        }

        public static int YfLDeK(SharedPreferences sharedPreferences, String str, int i) {
            return (KKiDeF.tGnQXi && KKiDeF.tLeLaH) ? sharedPreferences.getInt(str, i) : i;
        }

        public static String LreHZa(SharedPreferences sharedPreferences, String str, String str2) {
            return (KKiDeF.tGnQXi && KKiDeF.teimQc) ? sharedPreferences.getString(str, str2) : str2;
        }

        public static long EieLss(SharedPreferences sharedPreferences, String str, long j) {
            return (KKiDeF.tGnQXi && KKiDeF.kCwEaH) ? sharedPreferences.getLong(str, j) : j;
        }
    }
}
