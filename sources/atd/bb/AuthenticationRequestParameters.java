package atd.bb;

import com.braze.l1;
import com.google.android.gms.common.api.Api;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends FilterInputStream {
    private int AuthenticationRequestParameters;
    private byte[] BuildConfig;
    private int ChallengeResult;
    private int[] ChallengeResultCancelled;
    private int ChallengeResultCompleted;
    private int ChallengeResultTimeout;
    private final int getDeviceData;
    private byte[] getMessageVersion;
    private final int getSDKAppID;
    private byte[] getSDKEphemeralPublicKey;
    private getSDKReferenceNumber getSDKReferenceNumber;
    private final int getSDKTransactionID;
    private int getTransactionStatus;

    private AuthenticationRequestParameters(InputStream inputStream, int[] iArr, byte[] bArr, int i, boolean z, int i2, byte b) {
        super(new BufferedInputStream(inputStream, 4096));
        this.AuthenticationRequestParameters = 1;
        this.ChallengeResultCompleted = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int iMin = Math.min(Math.max(i, 3), 16);
        this.getSDKTransactionID = iMin;
        this.BuildConfig = new byte[8];
        byte[] bArr2 = new byte[8];
        this.getSDKEphemeralPublicKey = bArr2;
        this.getMessageVersion = new byte[8];
        this.ChallengeResultCancelled = new int[2];
        this.ChallengeResult = 8;
        this.getTransactionStatus = 8;
        this.ChallengeResultTimeout = i2;
        if (i2 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.getSDKReferenceNumber = new getSDKReferenceNumber(iArr, iMin, true, z);
        this.getDeviceData = 100;
        this.getSDKAppID = 100;
    }

    private void getSDKAppID() {
        if (this.ChallengeResultTimeout == 2) {
            byte[] bArr = this.BuildConfig;
            System.arraycopy(bArr, 0, this.getMessageVersion, 0, bArr.length);
        }
        byte[] bArr2 = this.BuildConfig;
        int i = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i2 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i3 = this.getSDKTransactionID;
        getSDKReferenceNumber getsdkreferencenumber = this.getSDKReferenceNumber;
        getSDKAppID.AuthenticationRequestParameters(i, i2, false, i3, getsdkreferencenumber.getDeviceData, getsdkreferencenumber.getSDKReferenceNumber, this.ChallengeResultCancelled);
        int[] iArr = this.ChallengeResultCancelled;
        int i4 = iArr[0];
        int i5 = iArr[1];
        byte[] bArr3 = this.BuildConfig;
        bArr3[0] = (byte) (i4 >> 24);
        bArr3[1] = (byte) (i4 >> 16);
        bArr3[2] = (byte) (i4 >> 8);
        bArr3[3] = (byte) i4;
        bArr3[4] = (byte) (i5 >> 24);
        bArr3[5] = (byte) (i5 >> 16);
        bArr3[6] = (byte) (i5 >> 8);
        bArr3[7] = (byte) i5;
        if (this.ChallengeResultTimeout == 2) {
            for (int i6 = 0; i6 < 8; i6++) {
                byte[] bArr4 = this.BuildConfig;
                bArr4[i6] = (byte) (bArr4[i6] ^ this.getSDKEphemeralPublicKey[i6]);
            }
            byte[] bArr5 = this.getMessageVersion;
            System.arraycopy(bArr5, 0, this.getSDKEphemeralPublicKey, 0, bArr5.length);
        }
    }

    private int getSDKTransactionID() throws IOException {
        if (this.ChallengeResultCompleted == Integer.MAX_VALUE) {
            this.ChallengeResultCompleted = ((FilterInputStream) this).in.read();
        }
        if (this.ChallengeResult == 8) {
            byte[] bArr = this.BuildConfig;
            int i = this.ChallengeResultCompleted;
            bArr[0] = (byte) i;
            if (i < 0) {
                l1.a("unexpected block size");
                return 0;
            }
            int i2 = 1;
            do {
                int i3 = ((FilterInputStream) this).in.read(this.BuildConfig, i2, 8 - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            } while (i2 < 8);
            if (i2 < 8) {
                l1.a("unexpected block size");
                return 0;
            }
            int i4 = this.getDeviceData;
            if (i4 == this.getSDKAppID) {
                getSDKAppID();
            } else {
                if (this.AuthenticationRequestParameters <= i4) {
                    getSDKAppID();
                }
                int i5 = this.AuthenticationRequestParameters;
                if (i5 < this.getSDKAppID) {
                    this.AuthenticationRequestParameters = i5 + 1;
                } else {
                    this.AuthenticationRequestParameters = 1;
                }
            }
            int i6 = ((FilterInputStream) this).in.read();
            this.ChallengeResultCompleted = i6;
            this.ChallengeResult = 0;
            this.getTransactionStatus = i6 < 0 ? 8 - (this.BuildConfig[7] & 255) : 8;
        }
        return this.getTransactionStatus;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getSDKTransactionID();
        return this.getTransactionStatus - this.ChallengeResult;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            getSDKTransactionID();
            int i5 = this.ChallengeResult;
            if (i5 >= this.getTransactionStatus) {
                if (i4 == i) {
                    return -1;
                }
                return i2 - (i3 - i4);
            }
            byte[] bArr2 = this.BuildConfig;
            this.ChallengeResult = i5 + 1;
            bArr[i4] = bArr2[i5];
        }
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        long j2 = 0;
        while (j2 < j && read() != -1) {
            j2++;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        getSDKTransactionID();
        int i = this.ChallengeResult;
        if (i >= this.getTransactionStatus) {
            return -1;
        }
        byte[] bArr = this.BuildConfig;
        this.ChallengeResult = i + 1;
        return bArr[i] & 255;
    }

    public AuthenticationRequestParameters(InputStream inputStream, int[] iArr, byte[] bArr, int i, boolean z, int i2) {
        this(inputStream, iArr, bArr, i, z, i2, (byte) 0);
    }
}
