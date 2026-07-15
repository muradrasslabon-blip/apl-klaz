package UjDApXYJO;

import android.content.Context;
import android.content.res.Resources;
import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;

/* JADX INFO: loaded from: classes.dex */
public class CGsZWC {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String AEQNS = null;
    private static int DuUdbp = 0;
    private static String EMDFBZ = null;
    private static String EvHlvv = null;
    public static int ImB = 3375;
    private static String JraPAE = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LFXPVE = null;
    private static String RMTDdZ = null;
    private static String RaMxej = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RwTeYU = null;
    private static int UAqmT = 0;
    public static int XXu = 6131;
    private static int[] YQSYpS;
    private static int cACxRb;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cpbYVX;
    private static int klBhbf;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kvEIgU;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kvxrkA;
    private static boolean mWsesr;
    private static String tDJegT;

    static {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if ((6131 ^ 6131) != 0) {
            while (true) {
                i4 = XXu;
                int i6 = i4 + 130;
                if (i6 == 20) {
                    i5 = (i4 >> 29) >> 88;
                } else if (i6 != 117) {
                    if (i6 == 291) {
                        break;
                    } else if (i6 == 315) {
                        i5 = i4 >> 18;
                    }
                } else {
                    XXu = b0.z(XXu, 4, i4, i4);
                }
                XXu = i5;
                XXu = b0.z(XXu, 4, i4, i4);
            }
            while (true) {
                XXu = XXu + i4 + i4;
            }
        } else {
            mEJ(false);
            RaMxej = LFXPVE;
            tDJegT = cpbYVX;
            RMTDdZ = kvxrkA;
            if ((ImB ^ 3375) == 0) {
                EvHlvv = kvEIgU;
                EMDFBZ = RwTeYU;
                if ((6131 ^ XXu) != 0) {
                    do {
                        i = XXu;
                        i2 = i + 26;
                        if (i2 == 77) {
                            while (true) {
                                XXu = (XXu * 39) >> FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE;
                            }
                        }
                    } while (i2 != 216);
                    XXu = (i + i) ^ 7971;
                }
                JraPAE = AEQNS;
                mWsesr = false;
                return;
            }
            while (true) {
                int i7 = ImB;
                int i8 = i7 + 13;
                if (i8 != 74) {
                    if (i8 != 267) {
                        if (i8 == 325) {
                            ImB = b0.z(i7, 25, i7, i7);
                            if (XXu <= 6130) {
                                while (XXu + 65 != 3) {
                                }
                                while (true) {
                                    XXu = (XXu * FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % 119;
                                }
                            }
                        } else if (i8 != 416) {
                            continue;
                        } else {
                            ImB = (i7 ^ 2851) % 23;
                            if ((XXu ^ 6131) != 0) {
                                while (true) {
                                    int i9 = XXu;
                                    int i10 = i9 + 39;
                                    if (i10 == 21) {
                                        XXu = (i9 ^ 1722) + i9;
                                    } else if (i10 == 132) {
                                        XXu = (i9 % 6) ^ 3861;
                                        break;
                                    } else if (i10 == 290) {
                                        while (true) {
                                            XXu = (XXu % 35) >> FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE;
                                        }
                                    } else if (i10 == 348) {
                                        while (true) {
                                            XXu = (XXu * 34) >> 10;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    ImB = (ImB >> 37) * 90;
                } else {
                    while (true) {
                        int i11 = ImB;
                        if (XXu <= 6130) {
                            break;
                        } else {
                            ImB = ((i11 % 94) ^ 1354) % 47;
                        }
                    }
                    do {
                        i3 = XXu;
                    } while (i3 + 104 != 92);
                    while (true) {
                        XXu = ((XXu + i3) * 117) >> 63;
                    }
                }
            }
        }
    }

    private CGsZWC() {
    }

    public static int[] getBhsAttrs() {
        return YQSYpS;
    }

    public static int getBhsIdAttr() {
        return klBhbf;
    }

    public static int getBhsIdTag() {
        return DuUdbp;
    }

    public static int getInheritBhsIdFromParentAttr() {
        return UAqmT;
    }

    public static int getInheritBhsIdFromParentTag() {
        return cACxRb;
    }

    public static void initialize(Context context) {
        if (mWsesr) {
            return;
        }
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        klBhbf = resources.getIdentifier(kvEIgU.intern(), RwTeYU.intern(), packageName);
        UAqmT = resources.getIdentifier(cpbYVX.intern(), RwTeYU.intern(), packageName);
        DuUdbp = resources.getIdentifier(kvxrkA.intern(), AEQNS.intern(), packageName);
        cACxRb = resources.getIdentifier(LFXPVE.intern(), AEQNS.intern(), packageName);
        YQSYpS = new int[]{klBhbf, UAqmT};
        mWsesr = true;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static /* synthetic */ void mEJ(boolean r3) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.CGsZWC.mEJ(boolean):void");
    }
}
