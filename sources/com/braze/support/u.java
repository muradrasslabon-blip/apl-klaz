package com.braze.support;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ u(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return IntentUtils.random_delegate$lambda$0();
            case 1:
                return JsonUtils.getPrettyPrintedString$lambda$6();
            case 2:
                return JsonUtils.parseJsonObjectIntoBundle$lambda$10();
            case 3:
                return JsonUtils.getColorIntegerOrNull$lambda$8();
            case 4:
                return PermissionUtils.requestPushPermissionPrompt$lambda$1();
            case 5:
                return PermissionUtils.requestPushPermissionPrompt$lambda$2();
            case 6:
                return PermissionUtils.requestPushPermissionPrompt$lambda$4();
            case 7:
                return PermissionUtils.requestPushPermissionPrompt$lambda$3();
            case 8:
                return PermissionUtils.wouldPushPermissionPromptDisplay$lambda$5();
            case 9:
                return PermissionUtils.wouldPushPermissionPromptDisplay$lambda$6();
            case 10:
                return PermissionUtils.wouldPushPermissionPromptDisplay$lambda$8();
            case 11:
                return PermissionUtils.wouldPushPermissionPromptDisplay$lambda$10();
            case 12:
                return ReflectionUtils.invokeMethodQuietly$lambda$5();
            case 13:
                return ReflectionUtils.getMethodQuietly$lambda$1();
            case 14:
                return ReflectionUtils.getDeclaredMethodQuietly$lambda$4();
            case 15:
                return ReflectionUtils.constructObjectQuietly$lambda$6();
            case 16:
                return ReflectionUtils.getMethodQuietly$lambda$0();
            case 17:
                return StringUtils.getCacheFileSuffix$lambda$1();
            case 18:
                return ValidationUtils.isValidPushStoryClickInput$lambda$11();
            case 19:
                return ValidationUtils.isValidPushStoryClickInput$lambda$10();
            case 20:
                return ValidationUtils.isValidLogCustomEventInput$lambda$8();
            case 21:
                return ValidationUtils.isValidLogPurchaseInput$lambda$5();
            case 22:
                return ValidationUtils.isValidLogPurchaseInput$lambda$3();
            case 23:
                return ValidationUtils.isValidLogPurchaseInput$lambda$1();
            case 24:
                return WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$0();
            case 25:
                return WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$4();
            case 26:
                return WebContentUtils.unpackZipIntoDirectory$lambda$6();
            case 27:
                return c.a();
            case 28:
                return d.d();
            default:
                return d.c();
        }
    }
}
