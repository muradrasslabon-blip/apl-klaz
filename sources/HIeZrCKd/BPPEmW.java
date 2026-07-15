package HIeZrCKd;

import androidx.camera.camera2.adapter.b0;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.behaviosec.android.IBehavioSecFieldCallback;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BPPEmW {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DRdETw = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DchmpF = null;
    public static int Dvr = 8806;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String GlFQGk = null;
    static String JHCUGu = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LczaAD = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LnlAZr = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RTeQad = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RTrrCR = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RfENEZ = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String YEMFQC = null;
    static String bVMQEZ = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String bvFrCL = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cSCngc = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String ceCYYf = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kmUBHu = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kmpMVu = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mRLDqm = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mfTIee = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mnTlQY = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mpAKrU = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String nMrssu = null;
    public static int rCOeqb = 0;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tcIDtf = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tepVAc = null;
    public static int zfV = 3727;

    static {
        UVl(false);
        rCOeqb = NBbHau(-1732111304);
        bVMQEZ = mnTlQY;
        JHCUGu = RTrrCR;
    }

    private BPPEmW() {
    }

    private static void DHDbXk(JSONArray jSONArray, String str) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i);
            String strOptString = jSONArray2.optString(0);
            if (strOptString.equals(ApsMetricsDataMap.APSMETRICS_FIELD_NAME.intern()) || strOptString.equals("U".intern())) {
                jSONArray2.put(2, String.format(bVMQEZ, str, jSONArray2.getString(2)));
            }
        }
    }

    public static JSONArray DvMQws(List<String> list, String str, boolean z) {
        return null;
    }

    private static JSONArray EYtDPe(JSONArray jSONArray, String str) throws JSONException {
        int i;
        int i2;
        int i3 = 0;
        do {
            int length = jSONArray.length();
            if ((Dvr ^ 8806) != 0) {
                while (true) {
                    int i4 = Dvr;
                    int i5 = i4 + 130;
                    if (i5 == 19) {
                        i2 = (i4 >> 14) * 16;
                        break;
                    }
                    if (i5 == 175) {
                        Dvr = (i4 >> 48) % 49;
                        break;
                    }
                    if (i5 != 347) {
                        if (i5 == 501) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                Dvr = (Dvr % 22) * FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
                i2 = (Dvr >> 56) % 122;
                Dvr = i2;
            }
            if (i3 >= length) {
                return null;
            }
            JSONArray jSONArray2 = jSONArray.getJSONArray(i3);
            if (str.equals(jSONArray2.getString(0))) {
                return jSONArray2;
            }
            i3++;
        } while (zfV > 3726);
        if (Dvr > 8805) {
            while (true) {
                int i6 = zfV;
                int i7 = i6 + 39;
                if (i7 != 83) {
                    if (i7 == 108) {
                        do {
                            zfV = (zfV ^ 1086) * 57;
                        } while ((Dvr ^ 8806) == 0);
                        while (true) {
                            int i8 = Dvr;
                            int i9 = i8 + 78;
                            if (i9 == 11) {
                                Dvr = ((i8 % 10) ^ 3544) * 59;
                                break;
                            }
                            if (i9 == 14) {
                                Dvr = (i8 * 19) + i8;
                                break;
                            }
                            if (i9 == 210) {
                                break;
                            }
                        }
                        while (true) {
                            Dvr = (Dvr ^ 4796) * 86;
                        }
                    } else if (i7 == 299) {
                        zfV = (i6 ^ 4357) * 113;
                    } else if (i7 == 332) {
                        do {
                            zfV ^= 4376;
                        } while (Dvr > 8805);
                        while (true) {
                            int i10 = Dvr;
                            if (i10 + 104 == 79) {
                                Dvr = (i10 + i10) % 27;
                            }
                        }
                    }
                }
                zfV = (zfV >> 15) * 3;
                if ((Dvr ^ 8806) != 0) {
                    break;
                }
            }
        }
        do {
            int i11 = Dvr;
            i = i11 + 52;
            if (i == 56) {
                while (true) {
                    Dvr = (Dvr >> 19) + i11;
                }
            }
        } while (i != 245);
        while (true) {
            Dvr = (Dvr >> 63) ^ 4741;
        }
    }

    private static JSONArray EbWOKF(Map<String, JSONArray> map, String str) throws JSONException {
        StringBuilder sbF = b0.f(str);
        sbF.append(RTeQad);
        String string = sbF.toString();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(map.get(RfENEZ.intern()));
        JSONArray jSONArray2 = map.get(DRdETw.intern());
        if (jSONArray2 != null) {
            jSONArray.put(jSONArray2);
        }
        JSONArray jSONArray3 = map.get(LnlAZr.intern());
        if (jSONArray3 != null) {
            jSONArray.put(jSONArray3);
        }
        JSONArray jSONArray4 = map.get(YEMFQC.intern());
        if (jSONArray4 != null) {
            jSONArray.put(jSONArray4);
        }
        JSONArray jSONArray5 = map.get("b".intern());
        if (jSONArray5 != null) {
            jSONArray.put(jSONArray5);
        }
        JSONArray jSONArray6 = map.get("w".intern());
        if (jSONArray6 != null) {
            jSONArray.put(jSONArray6);
            jSONArray6.put(2, string);
        }
        JSONArray jSONArray7 = map.get(cSCngc.intern());
        if (jSONArray7 != null) {
            jSONArray.put(jSONArray7);
        }
        JSONArray jSONArray8 = map.get(mRLDqm.intern());
        if (jSONArray8 != null) {
            jSONArray.put(jSONArray8);
        }
        JSONArray jSONArray9 = map.get(DchmpF.intern());
        if (jSONArray9 != null) {
            jSONArray.put(jSONArray9);
            jSONArray9.getJSONObject(1).put(GlFQGk, string);
        }
        JSONArray jSONArray10 = map.get(IBehavioSecFieldCallback.NORMAL_COLLECTION.intern());
        if (jSONArray10 != null) {
            kMciYF(jSONArray, jSONArray10);
        }
        JSONArray jSONArray11 = map.get(ceCYYf.intern());
        if (jSONArray11 != null) {
            kMciYF(jSONArray, jSONArray11);
        }
        JSONArray jSONArray12 = map.get(mfTIee.intern());
        if (jSONArray12 != null) {
            kMciYF(jSONArray, jSONArray12);
        }
        return jSONArray;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void GZYzhq(org.json.JSONArray r4, org.json.JSONArray r5, java.lang.String r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.GZYzhq(org.json.JSONArray, org.json.JSONArray, java.lang.String, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if ((HIeZrCKd.BPPEmW.Dvr ^ 8806) != 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        r2 = HIeZrCKd.BPPEmW.zfV;
        r4 = r2 + 39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r4 == 37) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (r4 == 234) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        if (r4 == 251) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        HIeZrCKd.BPPEmW.zfV = (r2 + r2) % 60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
    
        HIeZrCKd.BPPEmW.zfV = (r2 ^ 5060) % 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008b, code lost:
    
        if ((HIeZrCKd.BPPEmW.Dvr ^ 8806) == 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        r4 = HIeZrCKd.BPPEmW.Dvr;
        r5 = r4 + 65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
    
        if (r5 == 37) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        if (r5 == 140) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0098, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = (r4 * 82) % 61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009e, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = (HIeZrCKd.BPPEmW.Dvr * 114) + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a6, code lost:
    
        r4 = HIeZrCKd.BPPEmW.zfV;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        if ((HIeZrCKd.BPPEmW.Dvr ^ 8806) == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        r5 = HIeZrCKd.BPPEmW.Dvr;
        r6 = r5 + 117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b4, code lost:
    
        if (r6 == 20) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b8, code lost:
    
        if (r6 == 47) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bc, code lost:
    
        if (r6 == 219) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c0, code lost:
    
        if (r6 == 226) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = ((r5 % 25) >> 62) * 119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cc, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = (r5 + r5) % 61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d1, code lost:
    
        r5 = (HIeZrCKd.BPPEmW.Dvr ^ 1984) % 51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d7, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00da, code lost:
    
        r5 = r5 * 3456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00dd, code lost:
    
        HIeZrCKd.BPPEmW.zfV = ((r4 ^ 2521) + r2) + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e7, code lost:
    
        if ((HIeZrCKd.BPPEmW.Dvr ^ 8806) == 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e9, code lost:
    
        r4 = HIeZrCKd.BPPEmW.Dvr;
        r5 = r4 + 78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ee, code lost:
    
        if (r5 == 4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f0, code lost:
    
        if (r5 == 60) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f3, code lost:
    
        HIeZrCKd.BPPEmW.Dvr ^= 440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00fa, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = ((r4 * 17) >> 31) + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x006b, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = (HIeZrCKd.BPPEmW.Dvr * 114) + r4;
     */
    /* JADX WARN: Path cross not found for [B:106:?, B:104:?], limit reached: 123 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int LxeOeL(java.util.Map<java.lang.String, java.lang.Integer> r4, java.lang.String r5, boolean r6) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.LxeOeL(java.util.Map, java.lang.String, boolean):int");
    }

    private static boolean LzZkPB(Map<String, Boolean> map, String str) {
        if (map.containsKey(str)) {
            return true;
        }
        map.put(str, Boolean.TRUE);
        return false;
    }

    public static int NBbHau(int i) {
        int i2;
        int i3 = i - 15029;
        int i4 = Dvr;
        if (i4 <= 8805) {
            while (Dvr + 26 != 6) {
            }
            while (true) {
                Dvr = (Dvr >> 30) * 42;
            }
        } else {
            int i5 = i3 ^ 6821;
            if ((i4 ^ 8806) == 0) {
                return ((i5 - 38726) ^ 3947) + 23527;
            }
            do {
                i2 = Dvr;
            } while (i2 + 13 != 78);
            while (true) {
                Dvr = (Dvr + i2) % 10;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d6, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = (HIeZrCKd.BPPEmW.Dvr ^ 2173) >> 80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void UVl(boolean r7) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.UVl(boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c4, code lost:
    
        HIeZrCKd.BPPEmW.Dvr = (HIeZrCKd.BPPEmW.Dvr ^ 3343) >> 17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.JSONObject YGETOx(org.json.JSONArray r5, java.lang.String r6) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.YGETOx(org.json.JSONArray, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ad A[EDGE_INSN: B:52:0x00ad->B:35:0x00ad BREAK  A[LOOP:4: B:29:0x0097->B:53:0x0097], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void bSGGDi(org.json.JSONObject r3, org.json.JSONObject r4) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.bSGGDi(org.json.JSONObject, org.json.JSONObject):void");
    }

    private static void bZOiWh(JSONArray jSONArray, String str, int i, boolean z) throws JSONException {
        int i2;
        int i3;
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(bfEGDI(next, str, i, z), jSONObject.get(next));
                if ((zfV ^ 3727) != 0) {
                    if (Dvr <= 8805) {
                        while (true) {
                            int i5 = Dvr;
                            int i6 = i5 + 52;
                            if (i6 == 45) {
                                Dvr = ((i5 + i5) ^ 5300) % 120;
                                break;
                            }
                            if (i6 != 57) {
                                if (i6 == 74) {
                                    break;
                                } else if (i6 == 201) {
                                    Dvr = (i5 * 14) ^ 3314;
                                }
                            }
                            Dvr = ((Dvr ^ 4663) * 78) >> 66;
                        }
                        while (true) {
                            Dvr = (Dvr ^ 7071) >> 51;
                        }
                    } else {
                        do {
                            i2 = zfV;
                        } while (i2 + 39 != 70);
                        zfV = (i2 ^ 3671) + i2 + i2;
                        if ((Dvr ^ 8806) != 0) {
                            do {
                                i3 = Dvr;
                            } while (i3 + 39 != 58);
                            Dvr = (i3 >> FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD) + i3;
                        }
                    }
                }
            }
            jSONArray.put(i4, jSONObject2);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String bfEGDI(java.lang.String r10, java.lang.String r11, int r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.bfEGDI(java.lang.String, java.lang.String, int, boolean):java.lang.String");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x002e -> B:21:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void craYWM(org.json.JSONArray r10, org.json.JSONArray r11, java.lang.String r12, int r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.craYWM(org.json.JSONArray, org.json.JSONArray, java.lang.String, int, boolean, boolean):void");
    }

    private static void kMciYF(JSONArray jSONArray, JSONArray jSONArray2) {
        int i;
        int i2;
        int i3 = 0;
        while (i3 < jSONArray2.length()) {
            jSONArray.put(jSONArray2.get(i3));
            i3++;
            if (zfV <= 3726) {
                if (Dvr <= 8805) {
                    while (true) {
                        int i4 = Dvr;
                        int i5 = i4 + 39;
                        if (i5 == 70) {
                            Dvr = (i4 >> 77) * 3;
                        } else if (i5 != 82) {
                        }
                        Dvr = (Dvr + i4) % 125;
                    }
                } else {
                    do {
                        i = zfV;
                    } while (i + 26 != 67);
                    zfV = (i % 102) * 16;
                    if (Dvr <= 8805) {
                        do {
                            int i6 = Dvr;
                            i2 = i6 + 65;
                            if (i2 == 14) {
                                while (true) {
                                    Dvr = ((Dvr >> 13) + i6) >> 16;
                                }
                            }
                        } while (i2 != 37);
                        while (true) {
                            Dvr = ((Dvr ^ 2509) >> FacebookMediationAdapter.ERROR_NULL_CONTEXT) >> 55;
                        }
                    }
                }
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static boolean msLdHk(org.json.JSONArray r5) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.msLdHk(org.json.JSONArray):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:235:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:185:0x03bd -> B:183:0x03a9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x03e0 -> B:183:0x03a9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.Map<java.lang.String, org.json.JSONArray> nAwIOG(java.util.List<java.lang.String> r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 1036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: HIeZrCKd.BPPEmW.nAwIOG(java.util.List, boolean):java.util.Map");
    }

    private static boolean tLrnGQ(JSONArray jSONArray) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        do {
            int length = jSONArray.length();
            if ((Dvr ^ 8806) != 0) {
                do {
                    int i7 = Dvr;
                    i5 = i7 + 182;
                    if (i5 == 52) {
                        Dvr = (i7 >> 41) * 85;
                    } else if (i5 == 171) {
                        Dvr = ((i7 >> 49) ^ 4019) + i7;
                    }
                } while (i5 != 310);
                while (true) {
                    Dvr = (Dvr >> 115) % 36;
                }
            }
            if (i6 >= length) {
                return false;
            }
            String string = jSONArray.getJSONArray(i6).getString(0);
            if ((zfV ^ 3727) != 0) {
                if ((Dvr ^ 8806) != 0) {
                    do {
                        i2 = Dvr;
                    } while (i2 + 78 != 36);
                    while (true) {
                        Dvr = (Dvr >> 15) + i2;
                    }
                } else {
                    do {
                        i3 = zfV;
                        i4 = i3 + 65;
                        if (i4 == 1) {
                            int i8 = (i3 + i3) * FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD;
                            if ((Dvr ^ 8806) != 0) {
                                while (true) {
                                    int i9 = Dvr;
                                    int i10 = i9 + 221;
                                    if (i10 == 76) {
                                        Dvr = ((i9 >> 49) ^ 3901) >> 21;
                                    } else if (i10 == 127) {
                                        Dvr = b0.a(Dvr, i9, 25, 86);
                                    } else if (i10 != 151) {
                                    }
                                    Dvr = ((Dvr + i9) * 53) >> 36;
                                    Dvr = b0.a(Dvr, i9, 25, 86);
                                }
                            } else {
                                zfV = i8 % 121;
                            }
                        } else if (i4 != 69) {
                        }
                        while (true) {
                            zfV = (zfV * 116) % 24;
                        }
                    } while (i4 != 215);
                    zfV = (i3 + i3) ^ 652;
                }
            }
            if (!string.equals(IBehavioSecFieldCallback.NORMAL_COLLECTION.intern())) {
                if ((Dvr ^ 8806) != 0) {
                    while (true) {
                        i = Dvr;
                        int i11 = i + 195;
                        if (i11 == 57) {
                            Dvr = ((i * 69) ^ 3255) % 17;
                            break;
                        }
                        if (i11 == 172) {
                            break;
                        }
                    }
                    Dvr = ((Dvr + i) >> 104) * 6;
                }
                boolean zEquals = string.equals(ceCYYf.intern());
                if (Dvr <= 8805) {
                    while (true) {
                        int i12 = Dvr;
                        int i13 = i12 + 65;
                        if (i13 == 25) {
                            while (true) {
                                Dvr = ((Dvr + i12) ^ 3332) + i12;
                            }
                        } else if (i13 == 161) {
                            Dvr = (i12 * 60) + i12;
                        } else {
                            if (i13 == 278) {
                                Dvr = (i12 % FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE) % 62;
                                break;
                            }
                            if (i13 == 432) {
                                break;
                            }
                        }
                    }
                    while (true) {
                        Dvr = (Dvr ^ 5406) >> 9;
                    }
                } else if (!zEquals && !string.equals(mfTIee.intern())) {
                    i6++;
                }
            }
            return true;
        } while ((Dvr ^ 8806) == 0);
        while (Dvr + 39 != 42) {
        }
        while (true) {
            Dvr = ((Dvr % 98) * 26) >> 60;
        }
    }

    private static void txaNYK(JSONArray jSONArray, JSONArray jSONArray2, String str, long j) throws JSONException {
        DHDbXk(jSONArray2, str);
        if (jSONArray2.length() <= 1 || j <= 0) {
            return;
        }
        int i = 0;
        while (i < jSONArray2.length()) {
            JSONArray jSONArray3 = jSONArray2.getJSONArray(i);
            String string = jSONArray3.getString(0);
            if (ApsMetricsDataMap.APSMETRICS_FIELD_VERSION.intern().equals(string) || ApsMetricsDataMap.APSMETRICS_FIELD_RESULT.intern().equals(string) || ApsMetricsDataMap.APSMETRICS_FIELD_NAME.intern().equals(string) || "U".intern().equals(string)) {
                jSONArray3.put(1, jSONArray3.getLong(1) + j);
                jSONArray.put(jSONArray3);
            }
            i++;
            if (Dvr <= 8805) {
                while (true) {
                    int i2 = Dvr;
                    if (i2 + 52 == 56) {
                        Dvr = b0.w(i2, 38, i2, 57);
                    }
                }
            }
        }
    }
}
