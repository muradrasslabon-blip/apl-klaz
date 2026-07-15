package atd.bb;

import com.braze.l1;
import com.google.android.gms.common.api.Api;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKEphemeralPublicKey extends FilterInputStream {
    private static final short getDeviceData = (short) (Math.pow(2.0d, 15.0d) * (Math.sqrt(5.0d) - 1.0d));
    private int AuthenticationRequestParameters;
    private int BuildConfig;
    private int ChallengeResult;
    private int ChallengeResultCancelled;
    private final int ChallengeResultCompleted;
    private int ChallengeResultError;
    private final int ChallengeResultTimeout;
    private int getAdditionalDetails;
    private int getMessageVersion;
    private byte[] getSDKAppID;
    private int getSDKEphemeralPublicKey;
    private byte[] getSDKReferenceNumber;
    private byte[] getSDKTransactionID;
    private int getTransactionStatus;
    private int onCompletion;

    private getSDKEphemeralPublicKey(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3, byte b) {
        super(new BufferedInputStream(inputStream, 4096));
        this.getMessageVersion = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.onCompletion = 1;
        this.getSDKReferenceNumber = new byte[8];
        this.getSDKAppID = new byte[8];
        this.getSDKTransactionID = new byte[8];
        this.AuthenticationRequestParameters = 8;
        this.getSDKEphemeralPublicKey = 8;
        this.ChallengeResult = Math.min(Math.max(i2, 5), 16);
        this.ChallengeResultCancelled = i3;
        if (i3 == 3) {
            System.arraycopy(bArr, 0, this.getSDKAppID, 0, 8);
        }
        long j = (((long) iArr[1]) & 4294967295L) | ((((long) iArr[0]) & 4294967295L) << 32);
        if (i == 0) {
            this.BuildConfig = (int) j;
            long j2 = j >> 3;
            short s = getDeviceData;
            this.getTransactionStatus = (int) ((((long) s) * j2) >> 32);
            this.ChallengeResultError = (int) (j >> 32);
            this.getAdditionalDetails = (int) (j2 + ((long) s));
        } else {
            int i4 = (int) j;
            this.BuildConfig = i4;
            this.getTransactionStatus = i4 * i;
            this.ChallengeResultError = i ^ i4;
            this.getAdditionalDetails = (int) (j >> 32);
        }
        this.ChallengeResultCompleted = 100;
        this.ChallengeResultTimeout = 100;
    }

    private void getSDKAppID() {
        if (this.ChallengeResultCancelled == 3) {
            byte[] bArr = this.getSDKReferenceNumber;
            System.arraycopy(bArr, 0, this.getSDKTransactionID, 0, bArr.length);
        }
        byte[] bArr2 = this.getSDKReferenceNumber;
        boolean z = true;
        char c = 2;
        int i = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i2 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i3 = 0;
        while (true) {
            int i4 = this.ChallengeResult;
            if (i3 >= i4) {
                break;
            }
            short s = getDeviceData;
            i2 -= ((((i4 - i3) * s) + i) ^ ((i << 4) + this.ChallengeResultError)) ^ ((i >>> 5) + this.getAdditionalDetails);
            i -= (((i2 << 4) + this.BuildConfig) ^ (((i4 - i3) * s) + i2)) ^ ((i2 >>> 5) + this.getTransactionStatus);
            i3++;
            c = c;
            z = z;
        }
        byte[] bArr3 = this.getSDKReferenceNumber;
        bArr3[0] = (byte) (i >> 24);
        bArr3[z ? 1 : 0] = (byte) (i >> 16);
        bArr3[c] = (byte) (i >> 8);
        bArr3[3] = (byte) i;
        bArr3[4] = (byte) (i2 >> 24);
        bArr3[5] = (byte) (i2 >> 16);
        bArr3[6] = (byte) (i2 >> 8);
        bArr3[7] = (byte) i2;
        if (this.ChallengeResultCancelled == 3) {
            for (int i5 = 0; i5 < 8; i5++) {
                byte[] bArr4 = this.getSDKReferenceNumber;
                bArr4[i5] = (byte) (bArr4[i5] ^ this.getSDKAppID[i5]);
            }
            byte[] bArr5 = this.getSDKTransactionID;
            System.arraycopy(bArr5, 0, this.getSDKAppID, 0, bArr5.length);
        }
    }

    private int getSDKTransactionID() throws IOException {
        if (this.getMessageVersion == Integer.MAX_VALUE) {
            this.getMessageVersion = ((FilterInputStream) this).in.read();
        }
        if (this.AuthenticationRequestParameters == 8) {
            byte[] bArr = this.getSDKReferenceNumber;
            int i = this.getMessageVersion;
            bArr[0] = (byte) i;
            if (i < 0) {
                l1.a("unexpected block size");
                return 0;
            }
            int i2 = 1;
            do {
                int i3 = ((FilterInputStream) this).in.read(this.getSDKReferenceNumber, i2, 8 - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            } while (i2 < 8);
            if (i2 < 8) {
                l1.a("unexpected block size");
                return 0;
            }
            int i4 = this.ChallengeResultCompleted;
            if (i4 == this.ChallengeResultTimeout) {
                getSDKAppID();
            } else {
                if (this.onCompletion <= i4) {
                    getSDKAppID();
                }
                int i5 = this.onCompletion;
                if (i5 < this.ChallengeResultTimeout) {
                    this.onCompletion = i5 + 1;
                } else {
                    this.onCompletion = 1;
                }
            }
            int i6 = ((FilterInputStream) this).in.read();
            this.getMessageVersion = i6;
            this.AuthenticationRequestParameters = 0;
            this.getSDKEphemeralPublicKey = i6 < 0 ? 8 - (this.getSDKReferenceNumber[7] & 255) : 8;
        }
        return this.getSDKEphemeralPublicKey;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getSDKTransactionID();
        return this.getSDKEphemeralPublicKey - this.AuthenticationRequestParameters;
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
            int i5 = this.AuthenticationRequestParameters;
            if (i5 >= this.getSDKEphemeralPublicKey) {
                if (i4 == i) {
                    return -1;
                }
                return i2 - (i3 - i4);
            }
            byte[] bArr2 = this.getSDKReferenceNumber;
            this.AuthenticationRequestParameters = i5 + 1;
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
        int i = this.AuthenticationRequestParameters;
        if (i >= this.getSDKEphemeralPublicKey) {
            return -1;
        }
        byte[] bArr = this.getSDKReferenceNumber;
        this.AuthenticationRequestParameters = i + 1;
        return bArr[i] & 255;
    }

    public getSDKEphemeralPublicKey(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3) {
        this(inputStream, iArr, i, bArr, i2, i3, (byte) 0);
    }
}
