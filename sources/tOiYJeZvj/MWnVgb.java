package tOiYJeZvj;

import androidx.camera.camera2.adapter.b0;
import com.facebook.ads.AdError;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import tOiYJeZvj.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
class MWnVgb extends SSLSocketFactory {
    static String AEQNS = null;
    public static int FRX = 1227;
    static String RwTeYU = null;
    public static int cPp = 2003;
    static String cpbYVX;
    static String kvxrkA;
    private static String mhfEnr;
    private SSLSocketFactory RLUkEN;

    static {
        Upa(false);
        mhfEnr = IuCfVI.RLBXJd(MWnVgb.class);
    }

    public MWnVgb() {
        try {
            SSLContext sSLContext = SSLContext.getInstance(RwTeYU.intern());
            sSLContext.init(null, null, null);
            this.RLUkEN = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException unused) {
            IuCfVI.GmfgRN.DpdORI(mhfEnr, cpbYVX.intern());
        }
    }

    private Socket LHFBYA(Socket socket) {
        if (socket instanceof SSLSocket) {
            try {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{kvxrkA.intern()});
                return socket;
            } catch (IllegalArgumentException unused) {
                IuCfVI.GmfgRN.nQYnmM(mhfEnr, AEQNS.intern());
            }
        }
        return socket;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if ((tOiYJeZvj.MWnVgb.cPp ^ com.facebook.ads.AdError.INTERNAL_ERROR_2003) != 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        r7 = tOiYJeZvj.MWnVgb.FRX;
        r0 = r7 + 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (r0 == 56) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r0 == 166) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        tOiYJeZvj.MWnVgb.FRX = (r7 + r7) % 76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        if (tOiYJeZvj.MWnVgb.cPp > 2002) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
    
        r7 = tOiYJeZvj.MWnVgb.cPp + 52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r7 == 67) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        if (r7 == 227) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (tOiYJeZvj.MWnVgb.cPp % com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % 75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (tOiYJeZvj.MWnVgb.cPp % 60) ^ 2099;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
    
        r0 = tOiYJeZvj.MWnVgb.FRX ^ 1131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009b, code lost:
    
        if (tOiYJeZvj.MWnVgb.cPp > 2002) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        r1 = tOiYJeZvj.MWnVgb.cPp;
        r5 = r1 + 65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a3, code lost:
    
        if (r5 == 38) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a7, code lost:
    
        if (r5 == 172) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ab, code lost:
    
        if (r5 == 369) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = ((tOiYJeZvj.MWnVgb.cPp * com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_NULL_CONTEXT) ^ 4591) + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b8, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (r1 ^ 4292) * 7749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bf, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (tOiYJeZvj.MWnVgb.cPp * 2130) + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c7, code lost:
    
        tOiYJeZvj.MWnVgb.FRX = (r0 * 70) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d0, code lost:
    
        if ((tOiYJeZvj.MWnVgb.cPp ^ com.facebook.ads.AdError.INTERNAL_ERROR_2003) == 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d2, code lost:
    
        r7 = tOiYJeZvj.MWnVgb.cPp;
        r0 = r7 + 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d8, code lost:
    
        if (r0 == 61) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00dc, code lost:
    
        if (r0 == 134) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e0, code lost:
    
        if (r0 == 277) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e3, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (r7 + r7) ^ 2424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e9, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (tOiYJeZvj.MWnVgb.cPp >> 84) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ef, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (tOiYJeZvj.MWnVgb.cPp % 58) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0062, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (tOiYJeZvj.MWnVgb.cPp % 58) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x008c, code lost:
    
        tOiYJeZvj.MWnVgb.cPp = (tOiYJeZvj.MWnVgb.cPp % 60) ^ 2099;
     */
    /* JADX WARN: Path cross not found for [B:97:?, B:94:?], limit reached: 107 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Upa(boolean r7) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tOiYJeZvj.MWnVgb.Upa(boolean):void");
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        int i2;
        int i3;
        int i4;
        SSLSocketFactory sSLSocketFactory = this.RLUkEN;
        int i5 = FRX;
        int i6 = cPp;
        if ((i6 ^ AdError.INTERNAL_ERROR_2003) != 0) {
            while (cPp + 13 != 69) {
            }
            while (true) {
                cPp = (cPp * 630) >> 73;
            }
        } else {
            if (i5 > 1226) {
                return LHFBYA(sSLSocketFactory.createSocket(inetAddress, i));
            }
            if ((i6 ^ AdError.INTERNAL_ERROR_2003) == 0) {
                while (true) {
                    int i7 = FRX;
                    int i8 = cPp;
                    if (i8 <= 2002) {
                        while (true) {
                            int i9 = cPp;
                            if (i9 + 91 == 34) {
                                cPp = ((i9 + i9) + i9) >> 29;
                            }
                        }
                    } else {
                        int i10 = i7 + 13;
                        if (i10 == 78) {
                            do {
                                int i11 = FRX;
                                i2 = cPp;
                                if (i2 <= 2002) {
                                    while (true) {
                                        i3 = cPp;
                                        int i12 = i3 + 65;
                                        if (i12 == 36) {
                                            while (true) {
                                                cPp *= 130;
                                            }
                                        } else if (i12 != 170) {
                                            if (i12 == 298) {
                                                cPp = ((i3 >> 63) % 114) + i3;
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    while (true) {
                                        cPp = b0.i(cPp, i3, 54, FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE);
                                    }
                                } else {
                                    FRX = (i11 * 1536) >> 73;
                                }
                            } while ((i2 ^ AdError.INTERNAL_ERROR_2003) == 0);
                            do {
                                i4 = cPp;
                            } while (i4 + 39 != 73);
                            while (true) {
                                cPp = (cPp >> FacebookMediationAdapter.ERROR_NULL_CONTEXT) + i4;
                            }
                        } else if (i10 == 162) {
                            FRX = (i7 >> 102) % 30;
                            if (i8 <= 2002) {
                                break;
                            }
                        }
                    }
                }
            }
            while (true) {
                int i13 = cPp;
                int i14 = i13 + 26;
                if (i14 != 43) {
                    if (i14 != 120) {
                        if (i14 == 149) {
                            break;
                        }
                        if (i14 == 266) {
                            cPp = (i13 ^ 1594) >> 56;
                        }
                    } else {
                        cPp = (cPp ^ 877) % 121;
                    }
                }
                cPp = (cPp + i13) % 33;
                cPp = (cPp ^ 877) % 121;
            }
            while (true) {
                cPp = ((cPp * 70) >> 89) % 85;
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.RLUkEN.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.RLUkEN.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        int i3;
        int i4;
        SSLSocketFactory sSLSocketFactory = this.RLUkEN;
        if ((cPp ^ AdError.INTERNAL_ERROR_2003) == 0) {
            if (FRX <= 1226) {
                do {
                    i3 = FRX;
                } while (i3 + 13 != 38);
                FRX = (i3 % 47) * 58;
                if (cPp <= 2002) {
                    while (true) {
                        i4 = cPp;
                        int i5 = i4 + 13;
                        if (i5 == 50) {
                            break;
                        }
                        if (i5 == 206) {
                            while (true) {
                                cPp = (cPp >> 68) * 102;
                            }
                        } else if (i5 == 285) {
                            cPp = b0.r(i4, i4, i4, i4);
                            break;
                        }
                    }
                    while (true) {
                        cPp = ((cPp + i4) >> 12) * 24;
                    }
                }
            }
            return LHFBYA(sSLSocketFactory.createSocket(str, i, inetAddress, i2));
        }
        while (true) {
            int i6 = cPp;
            int i7 = i6 + 52;
            if (i7 == 45) {
                cPp = b0.q(i6, 11, i6, 58);
            } else if (i7 == 106) {
                break;
            }
        }
        while (true) {
            cPp = ((cPp * 89) ^ 1894) % 11;
        }
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        SSLSocketFactory sSLSocketFactory = this.RLUkEN;
        if ((cPp ^ AdError.INTERNAL_ERROR_2003) == 0) {
            return LHFBYA(sSLSocketFactory.createSocket(str, i));
        }
        while (true) {
            int i2 = cPp;
            int i3 = i2 + 13;
            if (i3 != 13) {
                if (i3 != 123) {
                    if (i3 == 181) {
                        cPp = ((i2 + i2) >> 91) % 10;
                    }
                }
                cPp = (cPp + i2) * 1092;
            }
            cPp = (cPp * 56) + i2;
        }
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        int i3;
        SSLSocketFactory sSLSocketFactory = this.RLUkEN;
        if ((cPp ^ AdError.INTERNAL_ERROR_2003) == 0) {
            return LHFBYA(sSLSocketFactory.createSocket(inetAddress, i, inetAddress2, i2));
        }
        do {
            i3 = cPp + 13;
            if (i3 == 34) {
                while (true) {
                    cPp = ((cPp % 83) >> 122) % 19;
                }
            }
        } while (i3 != 141);
        while (true) {
            cPp = (cPp ^ 2453) >> 124;
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) {
        int i2;
        SSLSocketFactory sSLSocketFactory = this.RLUkEN;
        if (cPp <= 2002) {
            while (true) {
                i2 = cPp;
                int i3 = i2 + 13;
                if (i3 == 8) {
                    while (true) {
                        cPp = (cPp * 122) >> 118;
                    }
                } else if (i3 != 57) {
                    if (i3 != 219) {
                        if (i3 == 284) {
                            cPp = ((i2 % 40) + i2) ^ 3373;
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
            cPp = ((cPp % 68) >> 59) * 36;
            cPp = (cPp % 15) + i2;
        }
        return LHFBYA(sSLSocketFactory.createSocket(socket, str, i, z));
    }
}
