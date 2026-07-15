package com.braze.storage;

import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeImageUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.support.PermissionUtils;
import com.braze.support.ReflectionUtils;
import com.braze.support.ValidationUtils;
import com.braze.support.WebContentUtils;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ f4(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return t2.b(str);
            case 1:
                return u.a(str);
            case 2:
                return u3.a(str);
            case 3:
                return w1.a(str);
            case 4:
                return w2.a(str);
            case 5:
                return w2.b(str);
            case 6:
                return w2.c(str);
            case 7:
                return x1.a(str);
            case 8:
                return z2.a(str);
            case 9:
                return BrazeFileUtils.downloadFileToPath$lambda$14(str);
            case 10:
                return BrazeFileUtils.downloadFileToPath$lambda$7(str);
            case 11:
                return BrazeImageUtils.getRemoteBitmap$lambda$17(str);
            case 12:
                return BrazeLogger.w$lambda$5(str);
            case 13:
                return BrazeLogger.e$lambda$6(str);
            case 14:
                return DateTimeUtils.parseDate$lambda$2(str);
            case 15:
                return JsonUtils.mergeJsonObjects$lambda$3$lambda$2(str);
            case 16:
                return JsonUtils.mergeJsonObjects$lambda$5$lambda$4(str);
            case 17:
                return PermissionUtils.hasPermission$lambda$0(str);
            case 18:
                return PermissionUtils.incrementPermissionRequestCount$lambda$11(str);
            case 19:
                return ReflectionUtils.getDeclaredMethodQuietly$lambda$3(str);
            case 20:
                return ValidationUtils.isValidLogCustomEventInput$lambda$9(str);
            case 21:
                return ValidationUtils.isValidLogPurchaseInput$lambda$2(str);
            case 22:
                return ValidationUtils.isValidLogPurchaseInput$lambda$4(str);
            case 23:
                return WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$5(str);
            case 24:
                return WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$2(str);
            case 25:
                return WebContentUtils.replacePrefetchedUrlsWithLocalAssets$lambda$12(str);
            case 26:
                return com.braze.support.c.a(str);
            case 27:
                return com.braze.support.d.b(str);
            case 28:
                return com.braze.support.d.a(str);
            default:
                return com.braze.support.k.a(str);
        }
    }
}
