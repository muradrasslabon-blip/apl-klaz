package UjDApXYJO;

import android.widget.EditText;
import androidx.camera.camera2.adapter.b0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
class UbKqiw {
    public static int Lzk = 5989;
    public static int Mmj = 1523;
    private final HashMap<String, AQQRgx> YQHMeQ = new HashMap<>();
    private final HashMap<EditText, AQQRgx> mAMwr = new HashMap<>();
    private final HashMap<String, AQQRgx> bTgiTL = new HashMap<>();

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public synchronized void DiOkqW() {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.UbKqiw.DiOkqW():void");
    }

    public synchronized Collection<AQQRgx> EkgetQ() {
        LinkedHashSet linkedHashSet;
        linkedHashSet = new LinkedHashSet(this.YQHMeQ.size() + this.mAMwr.size() + this.bTgiTL.size());
        linkedHashSet.addAll(this.YQHMeQ.values());
        linkedHashSet.addAll(this.mAMwr.values());
        linkedHashSet.addAll(this.bTgiTL.values());
        return new ArrayList(linkedHashSet);
    }

    public synchronized void GKOAcb(EditText editText, AQQRgx aQQRgx, String str) {
        int i;
        try {
            this.mAMwr.put(editText, aQQRgx);
            if ((Mmj ^ 1523) != 0) {
                do {
                    i = Mmj;
                } while (i + 13 != 10);
                Mmj = b0.r(i, i, i, i);
            }
            HashMap<String, AQQRgx> map = this.YQHMeQ;
            if (str == null) {
                str = aQQRgx.getName();
            }
            map.put(str, aQQRgx);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized AQQRgx JOWRAY(EditText editText) {
        return this.mAMwr.get(editText);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean RDXigM() {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.UbKqiw.RDXigM():boolean");
    }

    public synchronized void RqlBqI(EditText editText) {
        this.mAMwr.remove(editText);
    }

    public synchronized boolean kABYKa(EditText editText) {
        return this.mAMwr.containsKey(editText);
    }

    public synchronized AQQRgx msrlMA(String str) {
        return this.YQHMeQ.get(str);
    }

    public synchronized void tiuLmR() {
        int i;
        int i2;
        try {
            for (AQQRgx aQQRgx : EkgetQ()) {
                if (aQQRgx != null) {
                    aQQRgx.reset();
                }
                if (Lzk <= 5988) {
                    do {
                        int i3 = Lzk;
                        i = i3 + 39;
                        if (i == 84) {
                            Lzk = (i3 * 2) ^ 4802;
                            if (Mmj <= 1522) {
                                while (true) {
                                    int i4 = Mmj;
                                    int i5 = i4 + 52;
                                    if (i5 == 10) {
                                        Mmj = (i4 % 25) * 25;
                                    } else if (i5 != 142) {
                                        if (i5 != 156) {
                                            if (i5 == 219) {
                                                break;
                                            }
                                        } else {
                                            Mmj = ((i4 + i4) % 80) % 61;
                                        }
                                    }
                                    Mmj = (Mmj * 43) ^ 4317;
                                }
                                while (true) {
                                    Mmj %= 96;
                                }
                            }
                        } else if (i == 133) {
                            while (true) {
                                int i6 = Lzk ^ 2848;
                                if (Mmj <= 1522) {
                                    break;
                                } else {
                                    Lzk = i6 + i3 + i3;
                                }
                            }
                            while (true) {
                                i2 = Mmj;
                                int i7 = i2 + 117;
                                if (i7 == 31) {
                                    break;
                                }
                                if (i7 == 89) {
                                    Mmj = (Mmj >> 90) ^ 4429;
                                    break;
                                }
                            }
                            while (true) {
                                Mmj = ((Mmj ^ 1422) + i2) ^ 3194;
                                Mmj = (Mmj >> 90) ^ 4429;
                            }
                        }
                    } while (i != 155);
                    do {
                        Lzk = (Lzk % 57) >> 77;
                    } while ((Mmj ^ 1523) == 0);
                    while (Mmj + 104 != 63) {
                    }
                    while (true) {
                        Mmj = (Mmj >> 72) >> 88;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean kABYKa(String str) {
        return this.bTgiTL.containsKey(str);
    }

    public synchronized AQQRgx JOWRAY(String str) {
        return this.bTgiTL.get(str);
    }

    public synchronized void GKOAcb(String str, AQQRgx aQQRgx) {
        this.bTgiTL.put(str, aQQRgx);
    }
}
