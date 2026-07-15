package tnFwLsIKi;

import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.lexisnexisrisk.threatmetrix.UpabuO;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import tnFwLsIKi.BQNfnV;
import tnFwLsIKi.PhQlR;

/* JADX INFO: loaded from: classes5.dex */
final class KqfbaD {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DnVSJH = null;
    public static int IAv = 2724;
    private static final char[] JSfkPE;
    public static int XHA = 6342;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String YngwZb;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String bFzekr;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kpHYfE;
    private static String mhfEnr;

    static {
        DsC(false);
        mhfEnr = PhQlR.RLBXJd(KqfbaD.class);
        if ((IAv ^ 2724) == 0) {
            JSfkPE = YngwZb.intern().toCharArray();
        } else {
            while (IAv + 13 != 62) {
            }
            while (true) {
                IAv = ((IAv * FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) >> 86) >> FacebookMediationAdapter.ERROR_NULL_CONTEXT;
            }
        }
    }

    private KqfbaD() {
    }

    public static /* synthetic */ void DsC(boolean z) {
        int i;
        int i2;
        YngwZb = UpabuO.TGERnz("(\u00803U{\u008b\u009b\u008cø0\u0088\u008c4²@Õ", 32);
        int i3 = BQNfnV.WATvjz.rVXBUq >>> 16;
        if (IAv <= 2723) {
            while (true) {
                int i4 = IAv;
                if (i4 + 13 == 21) {
                    IAv = ((i4 % 66) >> 123) + i4;
                }
            }
        } else {
            kpHYfE = UpabuO.TGERnz("\u008d|¥^ö\u008dÞ\u0012´yãÝ\u007fB©\u008bûí", (i3 & 65535) ^ 2878);
            if ((XHA ^ 6342) == 0) {
                DnVSJH = UpabuO.TGERnz("\u008e xú\u009aÊÝ^bÕyûi\u0005\u009aG±\u009f&", 80);
                int i5 = BQNfnV.WATvjz.rVXBUq;
                if ((IAv ^ 2724) != 0) {
                    do {
                        i = IAv;
                        i2 = i + 65;
                        if (i2 == 32) {
                            while (true) {
                                IAv ^= 311;
                            }
                        } else if (i2 == 142) {
                            while (true) {
                                IAv = ((IAv * 80) >> 40) * 113;
                            }
                        }
                    } while (i2 != 269);
                    IAv = (i ^ 5300) >> 85;
                }
                bFzekr = UpabuO.TGERnz("+¹½-ñ", ((i5 >>> 16) & 65535) ^ 2926);
                return;
            }
            if ((IAv ^ 2724) != 0) {
                while (true) {
                    int i6 = IAv;
                    int i7 = i6 + 26;
                    if (i7 == 80) {
                        IAv = ((i6 ^ 5141) % 115) ^ 3195;
                    } else if (i7 != 257) {
                        if (i7 == 352) {
                            IAv = (IAv ^ 3773) + i6;
                        }
                    }
                    IAv = ((IAv * 74) >> 74) ^ 4699;
                    IAv = (IAv ^ 3773) + i6;
                }
            } else {
                while (XHA + 13 != 74) {
                }
                do {
                    XHA = (XHA * 23) >> 87;
                } while ((IAv ^ 2724) == 0);
                while (true) {
                    int i8 = IAv;
                    int i9 = i8 + 39;
                    if (i9 != 46) {
                        if (i9 == 221) {
                            IAv = ((i8 >> 3) + i8) % 79;
                        } else if (i9 == 326) {
                            IAv = b0.t(IAv, 67, 1, i8);
                        }
                    }
                    IAv = (IAv ^ 4589) >> 91;
                    IAv = b0.t(IAv, 67, 1, i8);
                }
            }
        }
    }

    public static boolean DukHDY(String str) {
        int i;
        if (str != null && !str.isEmpty()) {
            return false;
        }
        if ((IAv ^ 2724) == 0) {
            return true;
        }
        while (true) {
            i = IAv;
            int i2 = i + 39;
            if (i2 == 58) {
                IAv = i + i;
            } else if (i2 != 237) {
                if (i2 == 257) {
                    IAv = ((i >> 56) * 38) % 74;
                    break;
                }
            } else {
                break;
            }
        }
        IAv = (IAv * 544) + i;
        return true;
    }

    public static byte[] EMlOfv(String str) throws IOException {
        int i;
        int i2;
        int i3;
        if (DukHDY(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            if (XHA > 6341) {
                return byteArrayOutputStream.toByteArray();
            }
            if ((IAv ^ 2724) != 0) {
                while (true) {
                    i3 = IAv;
                    int i4 = i3 + 39;
                    if (i4 == 75) {
                        break;
                    }
                    if (i4 == 209) {
                        IAv = (i3 % 53) % FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD;
                    }
                }
                while (true) {
                    IAv = (IAv * 92) + i3;
                }
            } else {
                do {
                    i = XHA + 26;
                    if (i == 93) {
                        while (true) {
                            XHA = (XHA % 98) ^ 2499;
                        }
                    }
                } while (i != 238);
                while (true) {
                    XHA = (XHA ^ 1811) % 123;
                    if ((IAv ^ 2724) != 0) {
                        do {
                            i2 = IAv;
                        } while (i2 + 78 != 22);
                        IAv = (i2 + i2) ^ 1085;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean GRknAS(String str) {
        int i;
        if (str == null || str.isEmpty()) {
            return false;
        }
        if ((IAv ^ 2724) == 0) {
            return true;
        }
        do {
            i = IAv;
        } while (i + 26 != 88);
        while (true) {
            IAv = b0.y(IAv, i, 88, i);
        }
    }

    public static String JuHjHt(String str, String str2) {
        int i;
        if (str == null || str2 == null) {
            return null;
        }
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        byte[] bytes2 = str2.getBytes(charset);
        byte[] bytes3 = (bytes.length + "&".intern()).getBytes(charset);
        byte[] bArr = new byte[bytes.length + bytes3.length];
        int length = bytes2.length;
        int length2 = bytes3.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length2) {
            int i5 = i3 + 1;
            int i6 = i4 + 1;
            bArr[i3] = (byte) ((bytes2[i4] & (((BQNfnV.WATvjz.rVXBUq >>> 24) & 255) ^ 1)) ^ bytes3[i2]);
            i4 = i6 >= length ? 0 : i6;
            i2++;
            i3 = i5;
        }
        int length3 = bytes.length;
        int i7 = 0;
        while (i7 < length3) {
            int i8 = i3 + 1;
            int i9 = i4 + 1;
            bArr[i3] = (byte) (bytes[i7] ^ (bytes2[i4] & (((BQNfnV.WATvjz.rVXBUq >>> 24) & 255) ^ 1)));
            i4 = i9 >= length ? 0 : i9;
            i7++;
            if ((IAv ^ 2724) != 0) {
                while (true) {
                    i = IAv;
                    int i10 = i + 104;
                    if (i10 == 28) {
                        while (true) {
                            IAv = (IAv >> 72) + i;
                        }
                    } else if (i10 == 206) {
                        IAv = ((i >> 96) * 118) + i;
                    } else {
                        if (i10 == 312) {
                            IAv = (i >> 9) * 125;
                            break;
                        }
                        if (i10 == 470) {
                            break;
                        }
                    }
                }
                IAv = ((IAv + i) % 42) >> 126;
            }
            i3 = i8;
        }
        return LFgMiS(bArr);
    }

    private static String LFgMiS(byte[] bArr) {
        int i;
        int iZ;
        int i2;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        while (i3 < bArr.length) {
            byte b = bArr[i3];
            int i4 = i3 * 2;
            char[] cArr2 = JSfkPE;
            cArr[i4] = cArr2[(b & 255) >>> 4];
            cArr[i4 + 1] = cArr2[b & 15];
            i3++;
            if ((XHA ^ 6342) != 0) {
                while (true) {
                    i = XHA;
                    int i5 = i + 26;
                    if (i5 == 24) {
                        do {
                            XHA = (XHA % 19) ^ 5359;
                        } while ((IAv ^ 2724) == 0);
                        while (true) {
                            int i6 = IAv;
                            int i7 = i6 + 52;
                            if (i7 != 90) {
                                if (i7 == 204) {
                                    IAv = (i6 + i6) % 14;
                                } else if (i7 == 328) {
                                    break;
                                }
                            }
                            IAv = (IAv >> 5) * 21;
                        }
                        while (true) {
                            IAv = ((IAv * 53) >> 68) * 3;
                        }
                    } else if (i5 == 44) {
                        XHA = b0.z(i, 87, i, i);
                        if (IAv <= 2723) {
                            do {
                                i2 = IAv;
                            } while (i2 + 39 != 86);
                            while (true) {
                                IAv = (IAv + i2) ^ 4313;
                            }
                        }
                    } else if (i5 == 132) {
                        XHA = (i * 67) ^ 1452;
                        if ((IAv ^ 2724) != 0) {
                            while (true) {
                                int i8 = IAv;
                                int i9 = i8 + 91;
                                if (i9 == 37) {
                                    break;
                                }
                                if (i9 == 172) {
                                    iZ = (i8 * 13) ^ 1939;
                                } else if (i9 == 217) {
                                    iZ = b0.z(i8, 125, i8, i8);
                                }
                                IAv = iZ;
                            }
                            while (true) {
                                IAv = (IAv * 49) % 33;
                            }
                        }
                    } else if (i5 == 282) {
                        break;
                    }
                }
                XHA = (XHA % 83) + i;
            }
        }
        return new String(cArr);
    }

    public static String cDvQkA(String str) {
        if (DukHDY(str)) {
            return null;
        }
        try {
            return URLEncoder.encode(str, bFzekr.intern());
        } catch (UnsupportedEncodingException e) {
            PhQlR.GmfgRN.e(mhfEnr, DnVSJH.intern(), e);
            return null;
        }
    }

    public static byte[] kdEFaM(Map<String, String> map, boolean z) {
        byte[] bArrEMlOfv = null;
        if (map == null || map.isEmpty()) {
            return null;
        }
        String strKzrHMR = kzrHMR(map);
        try {
            bArrEMlOfv = EMlOfv(strKzrHMR);
        } catch (IOException e) {
            PhQlR.GmfgRN.e(mhfEnr, kpHYfE.intern(), e);
        }
        return (bArrEMlOfv == null && z) ? strKzrHMR.getBytes(StandardCharsets.UTF_8) : bArrEMlOfv;
    }

    public static String kzrHMR(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strCDvQkA = cDvQkA(entry.getValue());
            String strCDvQkA2 = cDvQkA(entry.getKey());
            if (GRknAS(strCDvQkA2) && GRknAS(strCDvQkA)) {
                if (sb.length() > 0) {
                    sb.append("&".intern());
                }
                sb.append(strCDvQkA2);
                sb.append("=".intern());
                sb.append(strCDvQkA);
            }
            if ((XHA ^ 6342) != 0) {
                if (IAv <= 2723) {
                    while (IAv + 91 != 13) {
                    }
                    while (true) {
                        IAv = (IAv >> 29) >> FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS;
                    }
                } else {
                    while (true) {
                        int i = XHA;
                        int i2 = i + 78;
                        if (i2 == 27) {
                            XHA = ((i >> 69) + i) >> 121;
                        } else if (i2 == 161) {
                            while (true) {
                                XHA = ((XHA >> 3) * 100) + i;
                            }
                        } else if (i2 == 287) {
                            do {
                                XHA = ((XHA % 69) ^ 2082) + i;
                            } while ((IAv ^ 2724) == 0);
                            while (true) {
                                int i3 = IAv;
                                if (i3 + 130 == 88) {
                                    IAv = (i3 * 19) ^ 147;
                                }
                            }
                        }
                    }
                }
            }
        }
        return sb.toString();
    }

    public static Set<String> tZgWgG(Set set) {
        if (set == null || set.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet(set.size());
        for (Object obj : set) {
            if (obj instanceof String) {
                hashSet.add(((String) obj).trim());
            }
        }
        return hashSet;
    }
}
