package atd.o;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Build;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class getSDKReferenceNumber extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static long getSDKTransactionID;
    private final BluetoothAdapter getDeviceData;
    private final Application getSDKAppID;
    private final com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters getSDKReferenceNumber;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(short r5, byte r6, short r7) {
        /*
            int r7 = r7 * 2
            int r7 = 4 - r7
            int r5 = r5 * 3
            int r0 = 1 - r5
            byte[] r1 = atd.o.getSDKReferenceNumber.$$a
            int r6 = r6 * 4
            int r6 = r6 + 120
            byte[] r0 = new byte[r0]
            r2 = 0
            int r5 = 0 - r5
            if (r1 != 0) goto L18
            r4 = r5
            r3 = r2
            goto L28
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            int r3 = r3 + 1
            r4 = r1[r7]
        L28:
            int r7 = r7 + 1
            int r4 = -r4
            int r6 = r6 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.o.getSDKReferenceNumber.$$d(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        AuthenticationRequestParameters = 0;
        BuildConfig = 1;
        getSDKTransactionID = -7456703145614032879L;
    }

    public getSDKReferenceNumber(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        application.getClass();
        authenticationRequestParameters.getClass();
        this.getSDKAppID = application;
        this.getSDKReferenceNumber = authenticationRequestParameters;
        this.getDeviceData = getSDKAppID();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(java.lang.String r19, int r20, java.lang.Object[] r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.o.getSDKReferenceNumber.b(java.lang.String, int, java.lang.Object[]):void");
    }

    private final BluetoothAdapter getSDKAppID() throws Throwable {
        AuthenticationRequestParameters = (BuildConfig + 21) % UserVerificationMethods.USER_VERIFY_PATTERN;
        BluetoothManager bluetoothManagerAuthenticationRequestParameters = AuthenticationRequestParameters();
        if (bluetoothManagerAuthenticationRequestParameters == null) {
            return null;
        }
        int i = AuthenticationRequestParameters + 17;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return bluetoothManagerAuthenticationRequestParameters.getAdapter();
        }
        bluetoothManagerAuthenticationRequestParameters.getAdapter();
        throw null;
    }

    public static void init$0() {
        $$a = new byte[]{26, -23, -33, 87};
        $$b = 239;
    }

    public final BluetoothManager AuthenticationRequestParameters() throws Throwable {
        Application application = this.getSDKAppID;
        Object[] objArr = new Object[1];
        b("阬݅陎쇪쎜㗥乯應赔\ue6e5\ue692\u0ee8ꁜ", 1 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr);
        Object systemService = application.getSystemService(((String) objArr[0]).intern());
        if (!(systemService instanceof BluetoothManager)) {
            AuthenticationRequestParameters = (BuildConfig + 85) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return null;
        }
        int i = BuildConfig + 43;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        BluetoothManager bluetoothManager = (BluetoothManager) systemService;
        if (i % 2 == 0) {
            return bluetoothManager;
        }
        throw null;
    }

    public final boolean ChallengeResultCancelled() throws Throwable {
        Object obj;
        int i = AuthenticationRequestParameters + 15;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters = this.getSDKReferenceNumber;
        if (i2 == 0) {
            Object[] objArr = new Object[1];
            b("\ue307\u0e60\ue366죍뒜ﻩ㥾\uaad2\uf864\uefc6醈얩핯\uf2de朗⃞뉊᧴\ue7a7࿖轘㳽샦櫧摴䏜ⷽ焛䄐朦ᛱ尀希訶珠묋㬵鄆峋蘨", 1 - Color.red(0), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            b("\ue307\u0e60\ue366죍뒜ﻩ㥾\uaad2\uf864\uefc6醈얩핯\uf2de朗⃞뉊᧴\ue7a7࿖轘㳽샦櫧摴䏜ⷽ焛䄐朦ᛱ尀希訶珠묋㬵鄆峋蘨", 1 - Color.red(0), objArr2);
            obj = objArr2[0];
        }
        boolean sDKAppID = authenticationRequestParameters.getSDKAppID(((String) obj).intern());
        int i3 = BuildConfig + 29;
        AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 != 0) {
            int i4 = 6 / 0;
        }
        return sDKAppID;
    }

    public final boolean getMessageVersion() throws Throwable {
        BuildConfig = (AuthenticationRequestParameters + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i = Build.VERSION.SDK_INT;
        com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters = this.getSDKReferenceNumber;
        if (i >= 31) {
            Object[] objArr = new Object[1];
            b("\uf82e\uf2f4\uf84f㑙ৌ\ue50a萮넱\ue34dፒⳘ\ude4a칆๊䟂㬽ꥣ\ue560嫷ᐵ鑱쁩綶焊罞뽞邩櫠娩鮰ꮴ䟨䔥皠캻ꃢ\u2000涒\ue18b鷌", (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 1, objArr);
            boolean sDKAppID = authenticationRequestParameters.getSDKAppID(((String) objArr[0]).intern());
            int i2 = BuildConfig + 117;
            AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 == 0) {
                return sDKAppID;
            }
            throw null;
        }
        Object[] objArr2 = new Object[1];
        b("뻖ꅫ뺷柆㘏橭믭㹖ꖵ䃍ጛ儭袾巕码둚\uef9b뛿攴魒튉鏶䉵\ufe6d㦦\uecc1꽪\ue587᳑젯鑷좏", (AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), objArr2);
        boolean sDKAppID2 = authenticationRequestParameters.getSDKAppID(((String) objArr2[0]).intern());
        int i3 = BuildConfig + 83;
        AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            return sDKAppID2;
        }
        throw null;
    }

    public final BluetoothAdapter getSDKEphemeralPublicKey() {
        int i = AuthenticationRequestParameters;
        BluetoothAdapter bluetoothAdapter = this.getDeviceData;
        BuildConfig = (i + 119) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return bluetoothAdapter;
    }

    public /* synthetic */ getSDKReferenceNumber(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
