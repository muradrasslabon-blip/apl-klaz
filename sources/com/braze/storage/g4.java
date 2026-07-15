package com.braze.storage;

import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeImageUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g4 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ g4(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return u3.d();
            case 1:
                return u3.e();
            case 2:
                return u3.f();
            case 3:
                return v0.f();
            case 4:
                return v0.d();
            case 5:
                return v0.h();
            case 6:
                return v0.i();
            case 7:
                return v0.j();
            case 8:
                return w.a();
            case 9:
                return w.a("Failed to clear all data in file.");
            case 10:
                return w2.a();
            case 11:
                return w2.c();
            case 12:
                return w2.b();
            case 13:
                return x1.a();
            case 14:
                return x1.b();
            case 15:
                return x1.d();
            case 16:
                return y0.a();
            case 17:
                return BrazeFileUtils.downloadFileToPath$lambda$10();
            case 18:
                return BrazeFileUtils.downloadFileToPath$lambda$9();
            case 19:
                return BrazeFileUtils.downloadFileToPath$lambda$8();
            case 20:
                return BrazeFileUtils.isRemoteUri$lambda$6();
            case 21:
                return BrazeImageUtils.resizeToBitmapDimensions$lambda$0();
            case 22:
                return BrazeImageUtils.getLocalBitmap$lambda$14();
            case 23:
                return BrazeImageUtils.getLocalBitmap$lambda$11();
            case 24:
                return BrazeImageUtils.getRemoteBitmap$lambda$22();
            case 25:
                return BrazeImageUtils.calculateInSampleSize$lambda$4();
            case 26:
                return BrazeImageUtils.getLocalBitmap$lambda$16();
            case 27:
                return BrazeLogger.checkForSystemLogLevelProperty$lambda$1();
            case 28:
                return DateTimeUtils.nowInMilliseconds$lambda$1();
            default:
                return com.braze.models.r.b();
        }
    }
}
