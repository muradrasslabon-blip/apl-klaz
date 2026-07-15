package atd.aj;

/* JADX INFO: loaded from: classes.dex */
public class ChallengeResult {
    public int AuthenticationRequestParameters;
    public Object BuildConfig;
    public Object ChallengeResult;
    public double ChallengeResultCancelled;
    private final float[] ChallengeResultCompleted;
    private final int[] ChallengeResultError;
    private int ChallengeResultTimeout;
    private final double[] ChallengeStatusReceiver;
    private final Object[] completed;
    private final long[] getAdditionalDetails;
    public long getDeviceData;
    public float getMessageVersion;
    public int getSDKAppID;
    public double getSDKEphemeralPublicKey;
    public float getSDKReferenceNumber;
    public long getSDKTransactionID;
    private int getTransactionStatus;

    public ChallengeResult(Object obj, Object obj2) {
        this.ChallengeResultError = new int[14];
        this.getAdditionalDetails = new long[14];
        this.ChallengeResultCompleted = new float[14];
        this.ChallengeStatusReceiver = new double[14];
        Object[] objArr = new Object[14];
        this.completed = objArr;
        objArr[11] = obj;
        objArr[12] = obj2;
        this.ChallengeResultTimeout = 0;
        this.getTransactionStatus = -1;
    }

    public int getDeviceData(int i) {
        switch (i) {
            case 1:
                Object[] objArr = this.completed;
                int i2 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i2 + 1;
                objArr[i2] = this.BuildConfig;
                return 0;
            case 2:
                int[] iArr = this.ChallengeResultError;
                int i3 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i3 + 1;
                iArr[i3] = 2;
                return 0;
            case 3:
                int i4 = this.ChallengeResultTimeout - this.AuthenticationRequestParameters;
                this.ChallengeResultTimeout = i4;
                this.getTransactionStatus = i4;
                return 0;
            case 4:
                Object[] objArr2 = this.completed;
                int i5 = this.getTransactionStatus;
                this.getTransactionStatus = i5 + 1;
                Object obj = objArr2[i5];
                objArr2[i5] = null;
                this.ChallengeResult = obj;
                return 0;
            case 5:
                int[] iArr2 = this.ChallengeResultError;
                int i6 = this.getTransactionStatus;
                this.getTransactionStatus = i6 + 1;
                this.getSDKAppID = iArr2[i6];
                return 0;
            case 6:
                int[] iArr3 = this.ChallengeResultError;
                int i7 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i7 + 1;
                iArr3[i7] = this.AuthenticationRequestParameters;
                return 0;
            case 7:
                int[] iArr4 = this.ChallengeResultError;
                int i8 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i8 + 1;
                iArr4[i8] = 0;
                return 0;
            case 8:
                int i9 = this.ChallengeResultTimeout;
                int i10 = i9 - 1;
                this.ChallengeResultTimeout = i10;
                int[] iArr5 = this.ChallengeResultError;
                iArr5[i9 - 2] = iArr5[i9 - 2] - iArr5[i10];
                return 0;
            case 9:
                Object[] objArr3 = this.completed;
                int i11 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i11 + 1;
                objArr3[i11] = objArr3[i11 - 1];
                this.ChallengeResultTimeout = i11;
                Object obj2 = objArr3[i11];
                objArr3[i11] = null;
                objArr3[12] = obj2;
                return 0;
            case 10:
                Object[] objArr4 = this.completed;
                int i12 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i12 + 1;
                objArr4[i12] = objArr4[11];
                return 0;
            case 11:
                Object[] objArr5 = this.completed;
                int i13 = this.ChallengeResultTimeout;
                int i14 = i13 + 1;
                this.ChallengeResultTimeout = i14;
                objArr5[i13] = null;
                this.ChallengeResultTimeout = i13 + 2;
                objArr5[i14] = objArr5[i13];
                return 0;
            case 12:
                Object[] objArr6 = this.completed;
                int i15 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i15 + 1;
                objArr6[i15] = objArr6[i15 - 1];
                return 0;
            case 13:
                int i16 = this.ChallengeResultTimeout - 1;
                this.ChallengeResultTimeout = i16;
                Object[] objArr7 = this.completed;
                Object obj3 = objArr7[i16];
                objArr7[i16] = null;
                this.getSDKAppID = obj3 == null ? 0 : 1;
                return 0;
            case 14:
                Object[] objArr8 = this.completed;
                int i17 = this.ChallengeResultTimeout;
                Object obj4 = objArr8[i17 - 1];
                objArr8[i17 - 1] = null;
                Object obj5 = objArr8[i17 - 2];
                objArr8[i17 - 2] = null;
                objArr8[i17 - 1] = obj5;
                objArr8[i17 - 2] = obj4;
                return 0;
            case 15:
                int i18 = this.ChallengeResultTimeout - 1;
                this.ChallengeResultTimeout = i18;
                this.completed[i18] = null;
                return 0;
            case 16:
                Object[] objArr9 = this.completed;
                int i19 = this.ChallengeResultTimeout;
                Object obj6 = objArr9[i19 - 1];
                objArr9[i19 - 1] = null;
                this.ChallengeResult = obj6;
                return 0;
            case 17:
                int[] iArr6 = this.ChallengeResultError;
                int i20 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i20 + 1;
                iArr6[i20] = 26;
                return 0;
            case 18:
                int i21 = this.ChallengeResultTimeout;
                int i22 = i21 - 1;
                this.ChallengeResultTimeout = i22;
                int[] iArr7 = this.ChallengeResultError;
                iArr7[i21 - 2] = iArr7[i21 - 2] + iArr7[i22];
                return 0;
            case 19:
                int[] iArr8 = this.ChallengeResultError;
                int i23 = this.ChallengeResultTimeout;
                int i24 = i23 + 1;
                this.ChallengeResultTimeout = i24;
                iArr8[i23] = 64;
                this.ChallengeResultTimeout = i23 + 2;
                iArr8[i24] = 0;
                return 0;
            case 20:
                int[] iArr9 = this.ChallengeResultError;
                int i25 = this.ChallengeResultTimeout;
                int i26 = i25 + 1;
                this.ChallengeResultTimeout = i26;
                iArr9[i25] = 0;
                this.ChallengeResultTimeout = i25 + 2;
                iArr9[i26] = 0;
                return 0;
            case 21:
                int i27 = this.ChallengeResultTimeout;
                int i28 = i27 - 1;
                this.ChallengeResultTimeout = i28;
                int[] iArr10 = this.ChallengeResultError;
                iArr10[i27 - 2] = iArr10[i27 - 2] - iArr10[i28];
                iArr10[i27 - 2] = (byte) iArr10[i27 - 2];
                return 0;
            case 22:
                Object[] objArr10 = this.completed;
                int i29 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i29 + 1;
                objArr10[i29] = null;
                return 0;
            case 23:
                int i30 = this.ChallengeResultTimeout - 1;
                this.ChallengeResultTimeout = i30;
                Object[] objArr11 = this.completed;
                Object obj7 = objArr11[i30];
                objArr11[i30] = null;
                objArr11[13] = obj7;
                return 0;
            case 24:
                int i31 = this.ChallengeResultTimeout;
                int i32 = i31 - 1;
                this.ChallengeResultTimeout = i32;
                Object[] objArr12 = this.completed;
                objArr12[i32] = null;
                this.ChallengeResultTimeout = i31;
                objArr12[i32] = objArr12[13];
                return 0;
            case 25:
                Object[] objArr13 = this.completed;
                int i33 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i33 + 1;
                objArr13[i33] = objArr13[12];
                return 0;
            case 26:
                int i34 = this.ChallengeResultTimeout;
                int i35 = i34 - 1;
                this.ChallengeResultTimeout = i35;
                int[] iArr11 = this.ChallengeResultError;
                iArr11[i34 - 2] = iArr11[i34 - 2] % iArr11[i35];
                int i36 = i34 - 2;
                this.ChallengeResultTimeout = i36;
                this.completed[i36] = null;
                return 0;
            case 28:
                int[] iArr12 = this.ChallengeResultError;
                int i37 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i37 + 1;
                iArr12[i37] = 111;
            case 27:
                return 0;
            case 29:
                int[] iArr13 = this.ChallengeResultError;
                int i38 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i38 + 1;
                iArr13[i38] = iArr13[i38 - 1];
                return 0;
            case 30:
                int[] iArr14 = this.ChallengeResultError;
                int i39 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i39 + 1;
                iArr14[i39] = 128;
                return 0;
            case 31:
                int i40 = this.ChallengeResultTimeout;
                int i41 = i40 - 1;
                this.ChallengeResultTimeout = i41;
                int[] iArr15 = this.ChallengeResultError;
                iArr15[i40 - 2] = iArr15[i40 - 2] % iArr15[i41];
                return 0;
            case 32:
                int i42 = this.ChallengeResultTimeout - 1;
                this.ChallengeResultTimeout = i42;
                this.getSDKAppID = this.ChallengeResultError[i42] == 0 ? 0 : 1;
                return 0;
            case 33:
                int[] iArr16 = this.ChallengeResultError;
                int i43 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i43 + 1;
                iArr16[i43] = 2;
                this.ChallengeResultTimeout = i43;
                iArr16[i43 - 1] = iArr16[i43 - 1] % iArr16[i43];
                return 0;
            case 34:
                int i44 = this.ChallengeResultTimeout - 1;
                while (true) {
                    Object[] objArr14 = this.completed;
                    if (i44 < 0) {
                        this.ChallengeResultTimeout = 1;
                        objArr14[0] = this.BuildConfig;
                        return 0;
                    }
                    objArr14[i44] = null;
                    i44--;
                }
                break;
            case 35:
                long[] jArr = this.getAdditionalDetails;
                int i45 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i45 + 1;
                jArr[i45] = this.getDeviceData;
                return 0;
            case 36:
                int[] iArr17 = this.ChallengeResultError;
                int i46 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i46 + 1;
                iArr17[i46] = 5;
                return 0;
            case 37:
                long[] jArr2 = this.getAdditionalDetails;
                int i47 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i47 + 1;
                jArr2[i47] = 0;
                return 0;
            case 38:
                int i48 = this.ChallengeResultTimeout;
                int i49 = i48 - 1;
                this.ChallengeResultTimeout = i49;
                long[] jArr3 = this.getAdditionalDetails;
                this.ChallengeResultError[i48 - 2] = (jArr3[i48 - 2] > jArr3[i49] ? 1 : (jArr3[i48 - 2] == jArr3[i49] ? 0 : -1));
                return 0;
            case 39:
                Object[] objArr15 = this.completed;
                int i50 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i50 + 1;
                objArr15[i50] = objArr15[i50 - 1];
                this.ChallengeResultTimeout = i50;
                Object obj8 = objArr15[i50];
                objArr15[i50] = null;
                objArr15[13] = obj8;
                this.ChallengeResultTimeout = i50 + 1;
                objArr15[i50] = objArr15[12];
                return 0;
            case 40:
                Object[] objArr16 = this.completed;
                int i51 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i51 + 1;
                objArr16[i51] = objArr16[13];
                return 0;
            case 41:
                Object[] objArr17 = this.completed;
                int i52 = this.ChallengeResultTimeout;
                int i53 = i52 + 1;
                this.ChallengeResultTimeout = i53;
                objArr17[i52] = objArr17[11];
                int[] iArr18 = this.ChallengeResultError;
                this.ChallengeResultTimeout = i52 + 2;
                iArr18[i53] = 1;
                return 0;
            case 42:
                int[] iArr19 = this.ChallengeResultError;
                int i54 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i54 + 1;
                iArr19[i54] = 2;
                this.ChallengeResultTimeout = i54;
                iArr19[i54 - 1] = iArr19[i54 - 1] % iArr19[i54];
                int i55 = i54 - 1;
                this.ChallengeResultTimeout = i55;
                this.completed[i55] = null;
                return 0;
            case 43:
                int[] iArr20 = this.ChallengeResultError;
                int i56 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i56 + 1;
                iArr20[i56] = 69;
                return 0;
            case 44:
                int i57 = this.ChallengeResultTimeout;
                int i58 = i57 - 1;
                this.ChallengeResultTimeout = i58;
                int[] iArr21 = this.ChallengeResultError;
                iArr21[i57 - 2] = iArr21[i57 - 2] + iArr21[i58];
                this.ChallengeResultTimeout = i57;
                iArr21[i58] = iArr21[i57 - 2];
                return 0;
            case 45:
                int i59 = this.ChallengeResultTimeout - 1;
                this.ChallengeResultTimeout = i59;
                this.getSDKAppID = this.ChallengeResultError[i59] != 0 ? 0 : 1;
                return 0;
            case DrawRenderEditable_VALUE:
                int[] iArr22 = this.ChallengeResultError;
                int i60 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i60 + 1;
                iArr22[i60] = 91;
                return 0;
            case 47:
                int[] iArr23 = this.ChallengeResultError;
                int i61 = this.ChallengeResultTimeout;
                int i62 = i61 + 1;
                this.ChallengeResultTimeout = i62;
                iArr23[i61] = iArr23[i61 - 1];
                this.ChallengeResultTimeout = i61 + 2;
                iArr23[i62] = 128;
                return 0;
            case 48:
                int[] iArr24 = this.ChallengeResultError;
                int i63 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i63 + 1;
                iArr24[i63] = 4;
                return 0;
            case 49:
                long[] jArr4 = this.getAdditionalDetails;
                int i64 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i64 + 1;
                jArr4[i64] = 1;
                this.ChallengeResultTimeout = i64;
                this.ChallengeResultError[i64 - 1] = (jArr4[i64 - 1] > jArr4[i64] ? 1 : (jArr4[i64 - 1] == jArr4[i64] ? 0 : -1));
                return 0;
            case 50:
                int i65 = this.ChallengeResultTimeout;
                int i66 = i65 - 1;
                this.ChallengeResultTimeout = i66;
                int[] iArr25 = this.ChallengeResultError;
                iArr25[i65 - 2] = iArr25[i65 - 2] << iArr25[i66];
                return 0;
            case 51:
                Object[] objArr18 = this.completed;
                int i67 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i67 + 1;
                objArr18[i67] = objArr18[i67 - 1];
                this.ChallengeResultTimeout = i67;
                Object obj9 = objArr18[i67];
                objArr18[i67] = null;
                objArr18[13] = obj9;
                return 0;
            case 52:
                int[] iArr26 = this.ChallengeResultError;
                int i68 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i68 + 1;
                iArr26[i68] = 1;
                return 0;
            case 53:
                int[] iArr27 = this.ChallengeResultError;
                int i69 = this.ChallengeResultTimeout - 1;
                this.ChallengeResultTimeout = i69;
                this.getSDKAppID = iArr27[i69];
                return 0;
            case 54:
                int[] iArr28 = this.ChallengeResultError;
                int i70 = this.ChallengeResultTimeout;
                this.ChallengeResultTimeout = i70 + 1;
                iArr28[i70] = 17;
                return 0;
            default:
                return i;
        }
    }

    public ChallengeResult(Object obj) {
        this.ChallengeResultError = new int[14];
        this.getAdditionalDetails = new long[14];
        this.ChallengeResultCompleted = new float[14];
        this.ChallengeStatusReceiver = new double[14];
        Object[] objArr = new Object[14];
        this.completed = objArr;
        objArr[11] = obj;
        this.ChallengeResultTimeout = 0;
        this.getTransactionStatus = -1;
    }
}
