package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends r {
    public static final ConcurrentHashMap c;
    public final byte[] a;
    public String b;

    static {
        new a(n.class, 3);
        c = new ConcurrentHashMap();
    }

    public n(String str) {
        char cCharAt;
        String strSubstring;
        int i;
        String strSubstring2;
        String strSubstring3;
        if (str.length() > 16385) {
            com.google.gson.internal.b.n("exceeded OID contents length limit");
            throw null;
        }
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2' || !s.s(2, str) || !(cCharAt == '2' || str.length() == 3 || str.charAt(3) == '.' || ((str.length() == 4 || str.charAt(4) == '.') && str.charAt(2) < '4'))) {
            com.google.gson.internal.b.n(androidx.appcompat.app.s.s("string ", str, " not a valid OID"));
            throw null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iIndexOf = str.indexOf(46, 0);
        if (iIndexOf == -1) {
            strSubstring = str.substring(0);
            i = -1;
        } else {
            strSubstring = str.substring(0, iIndexOf);
            i = iIndexOf + 1;
        }
        int i2 = Integer.parseInt(strSubstring) * 40;
        if (i == -1) {
            strSubstring2 = null;
        } else {
            int iIndexOf2 = str.indexOf(46, i);
            if (iIndexOf2 == -1) {
                strSubstring2 = str.substring(i);
                i = -1;
            } else {
                String strSubstring4 = str.substring(i, iIndexOf2);
                i = 1 + iIndexOf2;
                strSubstring2 = strSubstring4;
            }
        }
        if (strSubstring2.length() <= 18) {
            s.t(byteArrayOutputStream, Long.parseLong(strSubstring2) + ((long) i2));
        } else {
            s.u(byteArrayOutputStream, new BigInteger(strSubstring2).add(BigInteger.valueOf(i2)));
        }
        while (i != -1) {
            if (i == -1) {
                strSubstring3 = null;
            } else {
                int iIndexOf3 = str.indexOf(46, i);
                if (iIndexOf3 == -1) {
                    strSubstring3 = str.substring(i);
                    i = -1;
                } else {
                    String strSubstring5 = str.substring(i, iIndexOf3);
                    i = iIndexOf3 + 1;
                    strSubstring3 = strSubstring5;
                }
            }
            if (strSubstring3.length() <= 18) {
                s.t(byteArrayOutputStream, Long.parseLong(strSubstring3));
            } else {
                s.u(byteArrayOutputStream, new BigInteger(strSubstring3));
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        r(byteArray.length);
        this.a = byteArray;
        this.b = str;
    }

    public static void r(int i) {
        if (i <= 4096) {
            return;
        }
        com.google.gson.internal.b.n("exceeded OID contents length limit");
    }

    public static n s(byte[] bArr, boolean z) {
        r(bArr.length);
        n nVar = (n) c.get(new m(bArr));
        if (nVar != null) {
            return nVar;
        }
        if (!s.r(bArr)) {
            com.google.gson.internal.b.n("invalid OID contents");
            return null;
        }
        if (z) {
            bArr = org.bouncycastle.util.d.b(bArr);
        }
        return new n(null, bArr);
    }

    public static String w(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        BigInteger bigIntegerShiftLeft = null;
        long j = 0;
        for (int i = 0; i != bArr.length; i++) {
            byte b = bArr[i];
            if (j <= 72057594037927808L) {
                long j2 = j + ((long) (b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        if (j2 < 40) {
                            sb.append('0');
                        } else if (j2 < 80) {
                            sb.append('1');
                            j2 -= 40;
                        } else {
                            sb.append('2');
                            j2 -= 80;
                        }
                        z = false;
                    }
                    sb.append('.');
                    sb.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        sb.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z = false;
                    }
                    sb.append('.');
                    sb.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb.toString();
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.k
    public final int hashCode() {
        return org.bouncycastle.util.d.i(this.a);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean i(r rVar) {
        if (this == rVar) {
            return true;
        }
        if (rVar instanceof n) {
            return Arrays.equals(this.a, ((n) rVar).a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final void j(q qVar, boolean z) {
        qVar.m(this.a, 6, z);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean k() {
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final int l(boolean z) {
        return q.g(this.a.length, z);
    }

    public final n q(String str) {
        String strS;
        byte[] bArrD;
        String strSubstring;
        ConcurrentHashMap concurrentHashMap = s.c;
        if (str.length() <= 16383) {
            int i = 0;
            if (s.s(0, str)) {
                int length = str.length();
                byte[] bArr = this.a;
                if (length <= 2) {
                    r(bArr.length + 1);
                    int iCharAt = str.charAt(0) - '0';
                    if (str.length() == 2) {
                        iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
                    }
                    int length2 = bArr.length;
                    bArrD = new byte[length2 + 1];
                    System.arraycopy(bArr, 0, bArrD, 0, length2);
                    bArrD[length2] = (byte) iCharAt;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i2 = -1;
                        if (i == -1) {
                            break;
                        }
                        if (i == -1) {
                            i2 = i;
                            strSubstring = null;
                        } else {
                            int iIndexOf = str.indexOf(46, i);
                            if (iIndexOf == -1) {
                                strSubstring = str.substring(i);
                            } else {
                                strSubstring = str.substring(i, iIndexOf);
                                i2 = iIndexOf + 1;
                            }
                        }
                        if (strSubstring.length() <= 18) {
                            s.t(byteArrayOutputStream, Long.parseLong(strSubstring));
                        } else {
                            s.u(byteArrayOutputStream, new BigInteger(strSubstring));
                        }
                        i = i2;
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    r(bArr.length + byteArray.length);
                    bArrD = org.bouncycastle.util.d.d(bArr, byteArray);
                }
                return new n(androidx.camera.camera2.pipe.g1.q(t(), ".", str), bArrD);
            }
            strS = androidx.appcompat.app.s.s("string ", str, " not a valid relative OID");
        } else {
            strS = "exceeded relative OID contents length limit";
        }
        com.google.gson.internal.b.n(strS);
        return null;
    }

    public final synchronized String t() {
        try {
            if (this.b == null) {
                this.b = w(this.a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public final String toString() {
        return t();
    }

    public final n u() {
        m mVar = new m(this.a);
        ConcurrentHashMap concurrentHashMap = c;
        n nVar = (n) concurrentHashMap.get(mVar);
        if (nVar != null) {
            return nVar;
        }
        synchronized (concurrentHashMap) {
            try {
                if (concurrentHashMap.containsKey(mVar)) {
                    this = (n) concurrentHashMap.get(mVar);
                } else {
                    concurrentHashMap.put(mVar, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public final boolean v(n nVar) {
        byte[] bArr = nVar.a;
        int length = bArr.length;
        byte[] bArr2 = this.a;
        if (bArr2.length > length) {
            for (int i = 0; i < length; i++) {
                if (bArr2[i] == bArr[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public n(String str, byte[] bArr) {
        this.a = bArr;
        this.b = str;
    }
}
