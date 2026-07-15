package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends d {
    public final int e;
    public final byte[] f;
    public final DatagramPacket g;
    public Uri h;
    public DatagramSocket i;
    public MulticastSocket j;
    public InetAddress k;
    public InetSocketAddress l;
    public boolean m;
    public int n;

    public x() {
        super(true);
        this.e = 8000;
        byte[] bArr = new byte[AdError.SERVER_ERROR_CODE];
        this.f = bArr;
        this.g = new DatagramPacket(bArr, 0, AdError.SERVER_ERROR_CODE);
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public final void close() {
        this.h = null;
        MulticastSocket multicastSocket = this.j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.k);
            } catch (IOException unused) {
            }
            this.j = null;
        }
        DatagramSocket datagramSocket = this.i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.i = null;
        }
        this.k = null;
        this.l = null;
        this.n = 0;
        if (this.m) {
            this.m = false;
            l();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public final Uri getUri() {
        return this.h;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public final long k(com.google.android.exoplayer2.extractor.g gVar) throws UdpDataSource$UdpDataSourceException {
        Uri uri = (Uri) gVar.g;
        this.h = uri;
        String host = uri.getHost();
        int port = this.h.getPort();
        n();
        try {
            this.k = InetAddress.getByName(host);
            this.l = new InetSocketAddress(this.k, port);
            if (this.k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.l);
                this.j = multicastSocket;
                multicastSocket.joinGroup(this.k);
                this.i = this.j;
            } else {
                this.i = new DatagramSocket(this.l);
            }
            this.i.setSoTimeout(this.e);
            this.m = true;
            p(gVar);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSource$UdpDataSourceException(AdError.INTERNAL_ERROR_CODE, e);
        } catch (SecurityException e2) {
            throw new UdpDataSource$UdpDataSourceException(AdError.INTERNAL_ERROR_2006, e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.f
    public final int read(byte[] bArr, int i, int i2) throws UdpDataSource$UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.n;
        DatagramPacket datagramPacket = this.g;
        if (i3 == 0) {
            try {
                this.i.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.n = length;
                h(length);
            } catch (SocketTimeoutException e) {
                throw new UdpDataSource$UdpDataSourceException(AdError.CACHE_ERROR_CODE, e);
            } catch (IOException e2) {
                throw new UdpDataSource$UdpDataSourceException(AdError.INTERNAL_ERROR_CODE, e2);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.n;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.f, length2 - i4, bArr, i, iMin);
        this.n -= iMin;
        return iMin;
    }
}
