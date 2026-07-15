package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y1 {
    public static final k1 b = new k1();
    public static final l1 c = new l1();
    public final /* synthetic */ int a;

    public static String b(g gVar) {
        StringBuilder sb = new StringBuilder(gVar.size());
        for (int i = 0; i < gVar.size(); i++) {
            byte b2 = gVar.b(i);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static int d(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            y1 y1Var = a2.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return a2.c(i, x1.g(bArr, j));
        }
        if (i2 == 2) {
            return a2.d(i, x1.g(bArr, j), x1.g(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(int r25, int r26, java.lang.String r27, byte[] r28) {
        /*
            Method dump skipped, instruction units count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.y1.a(int, int, java.lang.String, byte[]):int");
    }

    public final int c(int i, int i2, byte[] bArr) {
        long j;
        int i3;
        long j2;
        int i4 = i;
        switch (this.a) {
            case 0:
                break;
            default:
                if ((i4 | i2 | (bArr.length - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i2)));
                }
                long j3 = i4;
                int i5 = (int) (((long) i2) - j3);
                long j4 = 1;
                if (i5 < 16) {
                    j = j3;
                    j2 = 1;
                    i3 = 0;
                } else {
                    int i6 = 8 - (((int) j3) & 7);
                    j = j3;
                    i3 = 0;
                    long j5 = j;
                    while (true) {
                        if (i3 < i6) {
                            long j6 = j5 + 1;
                            if (x1.g(bArr, j5) < 0) {
                                j2 = 1;
                            } else {
                                i3++;
                                j5 = j6;
                            }
                        } else {
                            while (true) {
                                int i7 = i3 + 8;
                                if (i7 <= i5) {
                                    j2 = j4;
                                    if ((x1.c.h(x1.f + j5, bArr) & (-9187201950435737472L)) == 0) {
                                        j5 += 8;
                                        j4 = j2;
                                        i3 = i7;
                                    }
                                } else {
                                    j2 = j4;
                                }
                            }
                            while (true) {
                                if (i3 < i5) {
                                    long j7 = j5 + j2;
                                    if (x1.g(bArr, j5) >= 0) {
                                        i3++;
                                        j5 = j7;
                                    }
                                } else {
                                    i3 = i5;
                                }
                            }
                        }
                    }
                }
                int i8 = i5 - i3;
                long j8 = j + ((long) i3);
                while (true) {
                    byte b2 = 0;
                    while (true) {
                        if (i8 > 0) {
                            long j9 = j8 + j2;
                            byte bG = x1.g(bArr, j8);
                            if (bG >= 0) {
                                i8--;
                                j8 = j9;
                                b2 = bG;
                            } else {
                                j8 = j9;
                                b2 = bG;
                            }
                        }
                    }
                    if (i8 == 0) {
                        return 0;
                    }
                    int i9 = i8 - 1;
                    if (b2 < -32) {
                        if (i9 == 0) {
                            return b2;
                        }
                        i8 -= 2;
                        if (b2 < -62) {
                            return -1;
                        }
                        long j10 = j8 + j2;
                        if (x1.g(bArr, j8) > -65) {
                            return -1;
                        }
                        j8 = j10;
                    } else if (b2 < -16) {
                        if (i9 < 2) {
                            return d(j8, bArr, b2, i9);
                        }
                        i8 -= 3;
                        long j11 = j8 + j2;
                        byte bG2 = x1.g(bArr, j8);
                        if (bG2 > -65) {
                            return -1;
                        }
                        if (b2 == -32 && bG2 < -96) {
                            return -1;
                        }
                        if (b2 == -19 && bG2 >= -96) {
                            return -1;
                        }
                        j8 += 2;
                        if (x1.g(bArr, j11) > -65) {
                            return -1;
                        }
                    } else {
                        if (i9 < 3) {
                            return d(j8, bArr, b2, i9);
                        }
                        i8 -= 4;
                        long j12 = j8 + j2;
                        byte bG3 = x1.g(bArr, j8);
                        if (bG3 > -65) {
                            return -1;
                        }
                        if ((((bG3 + 112) + (b2 << 28)) >> 30) != 0) {
                            return -1;
                        }
                        long j13 = j8 + 2;
                        if (x1.g(bArr, j12) > -65) {
                            return -1;
                        }
                        j8 += 3;
                        if (x1.g(bArr, j13) > -65) {
                            return -1;
                        }
                    }
                }
                break;
        }
        while (i4 < i2 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 < i2) {
            while (i4 < i2) {
                int i10 = i4 + 1;
                byte b3 = bArr[i4];
                if (b3 >= 0) {
                    i4 = i10;
                } else if (b3 < -32) {
                    if (i10 >= i2) {
                        return b3;
                    }
                    if (b3 < -62) {
                        return -1;
                    }
                    i4 += 2;
                    if (bArr[i10] > -65) {
                        return -1;
                    }
                } else if (b3 < -16) {
                    if (i10 >= i2 - 1) {
                        return a2.a(i10, i2, bArr);
                    }
                    int i11 = i4 + 2;
                    byte b4 = bArr[i10];
                    if (b4 > -65) {
                        return -1;
                    }
                    if (b3 == -32 && b4 < -96) {
                        return -1;
                    }
                    if (b3 == -19 && b4 >= -96) {
                        return -1;
                    }
                    i4 += 3;
                    if (bArr[i11] > -65) {
                        return -1;
                    }
                } else {
                    if (i10 >= i2 - 2) {
                        return a2.a(i10, i2, bArr);
                    }
                    int i12 = i4 + 2;
                    byte b5 = bArr[i10];
                    if (b5 > -65) {
                        return -1;
                    }
                    if ((((b5 + 112) + (b3 << 28)) >> 30) != 0) {
                        return -1;
                    }
                    int i13 = i4 + 3;
                    if (bArr[i12] > -65) {
                        return -1;
                    }
                    i4 += 4;
                    if (bArr[i13] > -65) {
                        return -1;
                    }
                }
            }
        }
        return 0;
    }
}
