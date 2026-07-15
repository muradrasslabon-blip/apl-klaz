package com.behaviosec.android;

import UjDApXYJO.CGsZWC;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.adapter.b0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class BehavioLayoutInflater implements LayoutInflater.Factory2 {
    public static int KMU = 5562;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String VunQe = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String btLPBt = null;
    private static final String[] mmiLeZ;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String ngdOwU = null;
    public static int nnr = 1736;
    private final LayoutInflater.Factory2 nBtOQb;

    static {
        fnc(false);
        mmiLeZ = new String[]{btLPBt.intern(), VunQe.intern(), ngdOwU.intern()};
    }

    private BehavioLayoutInflater(LayoutInflater.Factory2 factory2) {
        this.nBtOQb = factory2;
    }

    private View SsvNb(View view, String str, Context context, AttributeSet attributeSet) {
        View viewCreateView;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        LayoutInflater.Factory2 factory2 = this.nBtOQb;
        if (factory2 != null) {
            viewCreateView = factory2.onCreateView(view, str, context, attributeSet);
            if ((KMU ^ 5562) != 0) {
                do {
                    int i9 = KMU;
                    i8 = i9 + 26;
                    if (i8 == 6) {
                        while (true) {
                            KMU = (KMU >> 25) + i9;
                        }
                    }
                } while (i8 != 147);
                while (true) {
                    KMU = (KMU % 69) >> 119;
                }
            }
        } else {
            viewCreateView = null;
        }
        if (viewCreateView == null) {
            LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(context).cloneInContext(context);
            if (str.contains(".".intern())) {
                try {
                    return layoutInflaterCloneInContext.createView(str, null, attributeSet);
                } catch (ClassNotFoundException unused) {
                    if (KMU <= 5561) {
                        if (nnr <= 1735) {
                            while (nnr + 78 != 62) {
                            }
                            while (true) {
                                nnr = (nnr ^ 2380) * 118;
                            }
                        } else {
                            do {
                                i = KMU;
                                i2 = i + 39;
                                if (i2 == 6) {
                                    KMU = (i >> 58) + i + i;
                                    if ((nnr ^ 1736) != 0) {
                                        do {
                                            i3 = nnr;
                                        } while (i3 + 52 != 80);
                                        while (true) {
                                            nnr = (nnr * 88) + i3;
                                        }
                                    }
                                } else if (i2 == 39) {
                                    KMU = (i % 53) >> 126;
                                }
                            } while (i2 != 107);
                            while (true) {
                                KMU = (KMU + i) >> 12;
                                if ((nnr ^ 1736) != 0) {
                                    while (true) {
                                        i4 = nnr;
                                        int i10 = i4 + 208;
                                        if (i10 == 7) {
                                            nnr = ((i4 ^ 3724) + i4) % 115;
                                        } else if (i10 == 92) {
                                            break;
                                        }
                                    }
                                    nnr = b0.z(i4, 104, i4, i4);
                                }
                            }
                        }
                    }
                }
            } else {
                String[] strArr = mmiLeZ;
                int length = strArr.length;
                int i11 = 0;
                while (i11 < length) {
                    try {
                        viewCreateView = layoutInflaterCloneInContext.createView(str, strArr[i11], attributeSet);
                    } catch (ClassNotFoundException unused2) {
                    }
                    if (viewCreateView != null) {
                        return viewCreateView;
                    }
                    if ((KMU ^ 5562) != 0) {
                        if (nnr <= 1735) {
                            while (true) {
                                int i12 = nnr;
                                int i13 = i12 + 117;
                                if (i13 == 33) {
                                    break;
                                }
                                if (i13 != 214) {
                                    if (i13 == 296) {
                                        nnr = (nnr ^ 4622) >> 2;
                                        break;
                                    }
                                    if (i13 == 475) {
                                        nnr = (i12 % 115) % 16;
                                    }
                                }
                                nnr = (nnr >> 28) * 124;
                            }
                            while (true) {
                                nnr = (nnr ^ 1485) * 24;
                                nnr = (nnr ^ 4622) >> 2;
                            }
                        } else {
                            do {
                                i7 = KMU;
                            } while (i7 + 78 != 9);
                            while (true) {
                                KMU = b0.j(KMU, 62, i7, 30);
                            }
                        }
                    }
                    i11++;
                    if ((KMU ^ 5562) != 0) {
                        if (nnr > 1735) {
                            while (true) {
                                int i14 = KMU;
                                int i15 = i14 + 91;
                                if (i15 == 70) {
                                    KMU = (i14 >> 88) % 27;
                                    if ((nnr ^ 1736) != 0) {
                                        break;
                                    }
                                } else if (i15 == 180) {
                                    KMU = b0.q(i14, 62, i14, 19);
                                }
                            }
                        }
                        do {
                            i5 = nnr;
                            i6 = i5 + 143;
                            if (i6 != 20) {
                                if (i6 == 64) {
                                    nnr = (i5 + i5) ^ 5359;
                                } else if (i6 != 85) {
                                }
                                nnr = (nnr >> 60) * 80;
                            }
                            while (true) {
                                nnr = (nnr ^ 2778) + i5 + i5;
                            }
                        } while (i6 != 284);
                        while (true) {
                            nnr = (nnr + i5) ^ 5340;
                        }
                    }
                }
            }
        }
        return viewCreateView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        com.behaviosec.android.BehavioLayoutInflater.nnr = (com.behaviosec.android.BehavioLayoutInflater.nnr >> com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) >> 22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void fnc(boolean r5) {
        /*
            int r5 = com.behaviosec.android.BehavioSecCollector.AnonymousClass1.pEzAPf
            int r5 = r5 >>> 16
            r0 = 65535(0xffff, float:9.1834E-41)
            r5 = r5 & r0
            int r1 = com.behaviosec.android.BehavioLayoutInflater.nnr
            r2 = 1735(0x6c7, float:2.431E-42)
            if (r1 > r2) goto L3e
        Le:
            int r1 = com.behaviosec.android.BehavioLayoutInflater.nnr
            int r3 = r1 + 13
            r4 = 2
            if (r3 == r4) goto L37
            r4 = 91
            if (r3 == r4) goto L2e
            r4 = 124(0x7c, float:1.74E-43)
            if (r3 == r4) goto L29
            r4 = 145(0x91, float:2.03E-43)
            if (r3 == r4) goto L22
            goto Le
        L22:
            r3 = 59466(0xe84a, float:8.333E-41)
            int r1 = r1 * r3
            com.behaviosec.android.BehavioLayoutInflater.nnr = r1
            goto L3e
        L29:
            int r1 = r1 + r1
            int r1 = r1 * 64
            com.behaviosec.android.BehavioLayoutInflater.nnr = r1
        L2e:
            int r5 = com.behaviosec.android.BehavioLayoutInflater.nnr
            int r5 = r5 >> 111
            int r5 = r5 >> 22
            com.behaviosec.android.BehavioLayoutInflater.nnr = r5
            goto L2e
        L37:
            int r1 = r1 >> 90
            int r1 = r1 * 70
            com.behaviosec.android.BehavioLayoutInflater.nnr = r1
            goto Le
        L3e:
            r5 = r5 ^ 10645(0x2995, float:1.4917E-41)
            java.lang.String r1 = "\no/&óoÞ£\u0012\u0089£b"
            java.lang.String r5 = com.behaviosec.android.IiikXx.TRcVXj(r1, r5)
            com.behaviosec.android.BehavioLayoutInflater.ngdOwU = r5
            int r5 = com.behaviosec.android.BehavioLayoutInflater.nnr
            if (r5 > r2) goto L5b
        L4c:
            int r5 = com.behaviosec.android.BehavioLayoutInflater.nnr
            int r0 = r5 + 26
            r1 = 85
            if (r0 == r1) goto L55
            goto L4c
        L55:
            int r5 = r5 + r5
            r5 = r5 ^ 5208(0x1458, float:7.298E-42)
            com.behaviosec.android.BehavioLayoutInflater.nnr = r5
            goto L4c
        L5b:
            r5 = 481(0x1e1, float:6.74E-43)
            java.lang.String r1 = "\u0081ì$d§xUS\u007fï*u¹]7"
            java.lang.String r5 = com.behaviosec.android.IiikXx.NXZzvb(r1, r5)
            com.behaviosec.android.BehavioLayoutInflater.VunQe = r5
            int r5 = com.behaviosec.android.BehavioSecCollector.AnonymousClass1.pVqvjR
            r5 = r5 & r0
            r5 = r5 ^ 6302(0x189e, float:8.831E-42)
            java.lang.String r0 = "\u0015**\u009a]yTõ\u001bUÂW_|\u0016"
            java.lang.String r5 = com.behaviosec.android.IiikXx.uwTqVV(r0, r5)
            com.behaviosec.android.BehavioLayoutInflater.btLPBt = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.behaviosec.android.BehavioLayoutInflater.fnc(boolean):void");
    }

    public static LayoutInflater from(Context context) {
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(context).cloneInContext(context);
        layoutInflaterCloneInContext.setFactory2(new BehavioLayoutInflater(layoutInflaterCloneInContext.getFactory2()));
        return layoutInflaterCloneInContext;
    }

    public static void inflate(ViewGroup viewGroup, Context context, AttributeSet attributeSet, int i, boolean z) throws Exception {
        processAttributes(viewGroup, context, attributeSet);
        from(context).inflate(i, viewGroup, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void processAttributes(View view, Context context, AttributeSet attributeSet) throws Exception {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        int i;
        String string;
        TimeUnit timeUnit = TimeUnit.DAYS;
        CGsZWC.initialize(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CGsZWC.getBhsAttrs());
        boolean z = false;
        try {
            if (typedArrayObtainStyledAttributes.hasValue(0) && (string = typedArrayObtainStyledAttributes.getString(0)) != null) {
                view.setTag(CGsZWC.getBhsIdTag(), string);
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                view.setTag(CGsZWC.getInheritBhsIdFromParentTag(), Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(1, false)));
            }
            if (typedArrayObtainStyledAttributes instanceof AutoCloseable) {
                typedArrayObtainStyledAttributes.close();
            } else if (typedArrayObtainStyledAttributes instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) typedArrayObtainStyledAttributes;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                    executorService.shutdown();
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                typedArrayObtainStyledAttributes.recycle();
            }
            if (KMU > 5561) {
                return;
            }
            while (true) {
                i = KMU;
                int i2 = i + 39;
                if (i2 == 68) {
                    KMU = (i * 1976) + i;
                } else if (i2 == 253) {
                    break;
                }
            }
            KMU = (i % 119) + i;
            if (nnr > 1735) {
                return;
            }
            while (true) {
                int i3 = nnr;
                int i4 = i3 + 39;
                if (i4 == 44) {
                    nnr = (i3 % 96) ^ 564;
                } else if (i4 == 88) {
                    while (true) {
                        nnr = (nnr >> 116) + i3;
                    }
                } else if (i4 == 136) {
                    nnr = ((i3 ^ 4849) % 75) >> 115;
                    return;
                }
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != 0) {
                try {
                    if (typedArrayObtainStyledAttributes instanceof AutoCloseable) {
                        typedArrayObtainStyledAttributes.close();
                    } else if (typedArrayObtainStyledAttributes instanceof ExecutorService) {
                        ExecutorService executorService2 = (ExecutorService) typedArrayObtainStyledAttributes;
                        if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated = executorService2.isTerminated())) {
                            executorService2.shutdown();
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService2.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused2) {
                                    if (!z) {
                                        executorService2.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else {
                        typedArrayObtainStyledAttributes.recycle();
                    }
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) throws Exception {
        View viewSsvNb = SsvNb(view, str, context, attributeSet);
        if (viewSsvNb != null) {
            processAttributes(viewSsvNb, context, attributeSet);
        }
        return viewSsvNb;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
