package com.braze.communication;

import com.braze.configuration.BrazeConfig;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.configuration.CachedConfigurationProvider;
import com.braze.configuration.RuntimeAppConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ k(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return g.a();
            case 1:
                return g.b();
            case 2:
                return BrazeConfig.Builder.setFirebaseCloudMessagingSenderIdKey$lambda$21();
            case 3:
                return BrazeConfig.Builder.setApiKey$lambda$0();
            case 4:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$1();
            case 5:
                return BrazeConfigurationProvider._get_versionCode_$lambda$11();
            case 6:
                return BrazeConfigurationProvider._get_ephemeralEventKeys_$lambda$0();
            case 7:
                return BrazeConfigurationProvider._get_defaultNotificationAccentColor_$lambda$13();
            case 8:
                return BrazeConfigurationProvider._get_sdkFlavor_$lambda$14();
            case 9:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$2();
            case 10:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$3();
            case 11:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$4();
            case 12:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$5();
            case 13:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$6();
            case 14:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$7();
            case 15:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$8();
            case 16:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$9();
            case 17:
                return BrazeConfigurationProvider._get_brazeApiKey_$lambda$10();
            case 18:
                return CachedConfigurationProvider.readResourceValue$lambda$3();
            case 19:
                return CachedConfigurationProvider.resetCache$lambda$5();
            case 20:
                return RuntimeAppConfigurationProvider.clearAllConfigurationValues$lambda$44();
            case 21:
                return com.braze.configuration.e.b();
            case 22:
                return BrazeCoroutineScope.cancelChildren$lambda$1();
            case 23:
                return com.braze.coroutine.f.b();
            case 24:
                return com.braze.dispatch.c.a();
            case 25:
                return com.braze.dispatch.c.b();
            case 26:
                return com.braze.dispatch.e.a();
            case 27:
                return com.braze.dispatch.f.a();
            case 28:
                return com.braze.dispatch.f.e();
            default:
                return com.braze.dispatch.f.j();
        }
    }
}
