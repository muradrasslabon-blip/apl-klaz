package androidx.compose.ui.platform;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements ViewTranslationCallback {
    public static final e0 a = new e0();

    public final boolean onClearTranslation(View view) {
        Function0 function0;
        view.getClass();
        androidx.compose.ui.contentcapture.f contentCaptureManager$ui = ((t) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = androidx.compose.ui.contentcapture.a.SHOW_ORIGINAL;
        androidx.collection.o oVarC = contentCaptureManager$ui.c();
        Object[] objArr = oVarC.c;
        long[] jArr = oVarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        androidx.collection.r0 r0Var = ((androidx.compose.ui.semantics.w) objArr[(i << 3) + i3]).a.d.a;
                        Object objG = r0Var.g(androidx.compose.ui.semantics.z.D);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = r0Var.g(androidx.compose.ui.semantics.o.n);
                            androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) (objG2 != null ? objG2 : null);
                            if (aVar != null && (function0 = (Function0) aVar.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        Function1 function1;
        view.getClass();
        androidx.compose.ui.contentcapture.f contentCaptureManager$ui = ((t) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = androidx.compose.ui.contentcapture.a.SHOW_ORIGINAL;
        androidx.collection.o oVarC = contentCaptureManager$ui.c();
        Object[] objArr = oVarC.c;
        long[] jArr = oVarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        androidx.collection.r0 r0Var = ((androidx.compose.ui.semantics.w) objArr[(i << 3) + i3]).a.d.a;
                        Object objG = r0Var.g(androidx.compose.ui.semantics.z.D);
                        if (objG == null) {
                            objG = null;
                        }
                        if (kotlin.jvm.internal.n.d(objG, Boolean.TRUE)) {
                            Object objG2 = r0Var.g(androidx.compose.ui.semantics.o.m);
                            androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) (objG2 != null ? objG2 : null);
                            if (aVar != null && (function1 = (Function1) aVar.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        Function1 function1;
        view.getClass();
        androidx.compose.ui.contentcapture.f contentCaptureManager$ui = ((t) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = androidx.compose.ui.contentcapture.a.SHOW_TRANSLATED;
        androidx.collection.o oVarC = contentCaptureManager$ui.c();
        Object[] objArr = oVarC.c;
        long[] jArr = oVarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        androidx.collection.r0 r0Var = ((androidx.compose.ui.semantics.w) objArr[(i << 3) + i3]).a.d.a;
                        Object objG = r0Var.g(androidx.compose.ui.semantics.z.D);
                        if (objG == null) {
                            objG = null;
                        }
                        if (kotlin.jvm.internal.n.d(objG, Boolean.FALSE)) {
                            Object objG2 = r0Var.g(androidx.compose.ui.semantics.o.m);
                            androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) (objG2 != null ? objG2 : null);
                            if (aVar != null && (function1 = (Function1) aVar.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
