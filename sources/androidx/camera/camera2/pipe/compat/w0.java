package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements androidx.camera.camera2.pipe.u {
    public final String a;
    public final CameraCharacteristics b;
    public final n1 c;
    public final Set d;
    public final ArrayMap e;
    public final ArrayMap f;
    public final kotlin.h g;
    public final kotlin.h h;
    public final kotlin.h i;

    public w0(String str, CameraCharacteristics cameraCharacteristics, n1 n1Var, Set set) {
        str.getClass();
        set.getClass();
        this.a = str;
        this.b = cameraCharacteristics;
        this.c = n1Var;
        this.d = set;
        this.e = new ArrayMap();
        this.f = new ArrayMap();
        kotlin.k kVar = kotlin.k.PUBLICATION;
        final int i = 0;
        this.g = kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i2 = i;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i2) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
        final int i2 = 1;
        kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i22 = i2;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i22) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
        final int i3 = 2;
        kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i22 = i3;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i22) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
        final int i4 = 3;
        kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i22 = i4;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i22) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
        final int i5 = 4;
        this.h = kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i22 = i5;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i22) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
        final int i6 = 5;
        kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i22 = i6;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i22) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
        final int i7 = 6;
        kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i22 = i7;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i22) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
        final int i8 = 7;
        this.i = kotlin.j.e(kVar, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.v0
            public final /* synthetic */ w0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Set setY0;
                int i22 = i8;
                List list = kotlin.collections.g0.a;
                kotlin.collections.i0 i0Var = kotlin.collections.i0.a;
                w0 w0Var = this.b;
                switch (i22) {
                    case 0:
                        String str2 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)) + "#supportedExtensions");
                                n1 n1Var2 = w0Var.c;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    setY0 = kotlin.collections.e0.y0(b0.b(n1Var2.e(str2)));
                                    break;
                                } else {
                                    setY0 = i0Var;
                                }
                                Trace.endSection();
                                return setY0;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) androidx.camera.camera2.pipe.r.b(str2)), e);
                            return i0Var;
                        }
                    case 1:
                        String str3 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = w0Var.b.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                Set setY02 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY02;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str3)) + '}', e2);
                            return i0Var;
                        }
                    case 2:
                        String str4 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = w0Var.b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                Set setY03 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY03;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str4)), e3);
                            return i0Var;
                        }
                    case 3:
                        String str5 = w0Var.a;
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = w0Var.b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                Set setY04 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY04;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) androidx.camera.camera2.pipe.r.b(str5)), e4);
                            return i0Var;
                        }
                    case 4:
                        String str6 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection(((Object) androidx.camera.camera2.pipe.r.b(str6)) + "#physicalCameraIds");
                                Set setE = x.e(w0Var.b);
                                androidx.camera.camera2.pipe.r.b(str6);
                                setE.toString();
                                Set<String> set2 = setE;
                                ArrayList arrayList = new ArrayList(kotlin.collections.x.o(set2, 10));
                                for (String str7 : set2) {
                                    androidx.camera.camera2.pipe.r.a(str7);
                                    arrayList.add(new androidx.camera.camera2.pipe.r(str7));
                                }
                                Set setY05 = kotlin.collections.e0.y0(arrayList);
                                Trace.endSection();
                                return setY05;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e5);
                            return i0Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) androidx.camera.camera2.pipe.r.b(str6)), e6);
                            return i0Var;
                        }
                    case 5:
                        String str8 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List listB = x.b(w0Var.b);
                                if (listB != null) {
                                    list = listB;
                                }
                                Set setY06 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY06;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return i0Var;
                        }
                    case 6:
                        String str9 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 35) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List listA = f0.a(w0Var.b);
                                if (listA != null) {
                                    list = listA;
                                }
                                Set setY07 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY07;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return i0Var;
                        }
                    default:
                        String str10 = w0Var.a;
                        if (Build.VERSION.SDK_INT < 28) {
                            return i0Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List listC = x.c(w0Var.b);
                                if (listC != null) {
                                    list = listC;
                                }
                                Set setY08 = kotlin.collections.e0.y0(list);
                                Trace.endSection();
                                return setY08;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return i0Var;
                        }
                }
            }
        });
    }

    @Override // androidx.camera.camera2.pipe.r1
    public final Object H(kotlin.jvm.internal.f fVar) {
        if (fVar.equals(kotlin.jvm.internal.k0.a(CameraCharacteristics.class))) {
            return this.b;
        }
        return null;
    }

    public final Object c(CameraCharacteristics.Key key) {
        Object obj;
        if (this.d.contains(key)) {
            try {
                return this.b.get(key);
            } catch (AssertionError unused) {
                androidx.core.view.accessibility.b.f(key, "Failed to get characteristic for ", ": Framework throw an AssertionError");
                return null;
            }
        }
        synchronized (this.e) {
            obj = this.e.get(key);
        }
        if (obj != null) {
            return obj;
        }
        try {
            Object obj2 = this.b.get(key);
            if (obj2 == null) {
                return obj2;
            }
            synchronized (this.e) {
                this.e.put(key, obj2);
            }
            return obj2;
        } catch (AssertionError unused2) {
            androidx.core.view.accessibility.b.f(key, "Failed to get characteristic for ", ": Framework throw an AssertionError");
            return null;
        }
    }
}
