package tOiYJeZvj;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import tOiYJeZvj.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
public class CRrlJg {
    public static int KaJ = 8711;
    public static int VZM = 4896;
    private final Map<String, Socket> ElBHjr = new ConcurrentHashMap();
    private static final CRrlJg LcQger = new CRrlJg();
    private static final int kiHfFm = 65535;
    private static int tDgDDp = (IuCfVI.GmfgRN.SwuLjU & kiHfFm) ^ 47350;

    private CRrlJg() {
    }

    public static CRrlJg tSidvx() {
        return LcQger;
    }

    public Socket DWhhct(String str, int i) throws IOException {
        Socket socket = this.ElBHjr.get(str + i);
        if (socket != null) {
            return socket;
        }
        Socket socket2 = new Socket();
        socket2.connect(new InetSocketAddress(str, i), tDgDDp);
        socket2.setSoTimeout(tDgDDp);
        this.ElBHjr.put(str + i, socket2);
        return socket2;
    }

    public void bIwQIP(String str, int i, Socket socket) {
        this.ElBHjr.put(str + i, socket);
    }

    public synchronized void closeSocket(String str, int i) {
        Socket socket = this.ElBHjr.get(str + i);
        if (socket == null) {
            return;
        }
        try {
            socket.close();
        } catch (IOException unused) {
        }
        this.ElBHjr.remove(str + i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[Catch: all -> 0x0049, IOException -> 0x005a, UnknownHostException -> 0x0065, IllegalArgumentException -> 0x008e, TRY_LEAVE, TryCatch #3 {UnknownHostException -> 0x0065, blocks: (B:6:0x0014, B:13:0x0023, B:15:0x0030, B:18:0x004c, B:19:0x0052), top: B:70:0x0014, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void sendSocketRequest(java.lang.String r7, int r8, byte[] r9, boolean r10, com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface.TMXCallback r11) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tOiYJeZvj.CRrlJg.sendSocketRequest(java.lang.String, int, byte[], boolean, com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface$TMXCallback):void");
    }
}
