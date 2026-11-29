package com.oplus.nearx.protobuff.wire;

import java.io.IOException;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7905k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(FieldEncoding fieldEncoding, Class cls, int i9) {
        super(fieldEncoding, cls);
        this.f7905k = i9;
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final Object b(h hVar) throws IOException {
        switch (this.f7905k) {
            case 0:
                return hVar.f7916a.readUtf8(hVar.b());
            case 1:
                return hVar.f7916a.readByteString(hVar.b());
            case 2:
                int i9 = hVar.i();
                if (i9 == 0) {
                    return Boolean.FALSE;
                }
                if (i9 == 1) {
                    return Boolean.TRUE;
                }
                throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(i9)));
            case 3:
                return Integer.valueOf(hVar.i());
            case 4:
                return Integer.valueOf(hVar.g());
            case 5:
                return Long.valueOf(hVar.j());
            default:
                return Long.valueOf(hVar.h());
        }
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final void d(a0.d dVar, Object obj) throws IOException {
        switch (this.f7905k) {
            case 0:
                ((BufferedSink) dVar.f31a).writeUtf8((String) obj);
                break;
            case 1:
                dVar.t((ByteString) obj);
                break;
            case 2:
                dVar.u(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue < 0) {
                    dVar.v(iIntValue);
                } else {
                    dVar.u(iIntValue);
                }
                break;
            case 4:
                ((BufferedSink) dVar.f31a).writeIntLe(((Integer) obj).intValue());
                break;
            case 5:
                dVar.v(((Long) obj).longValue());
                break;
            default:
                ((BufferedSink) dVar.f31a).writeLongLe(((Long) obj).longValue());
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    @Override // com.oplus.nearx.protobuff.wire.g
    public final int g(Object obj) {
        int i9;
        switch (this.f7905k) {
            case 0:
                String str = (String) obj;
                int length = str.length();
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt < 128) {
                        i11++;
                    } else if (cCharAt < 2048) {
                        i11 += 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i11 += 3;
                    } else if (cCharAt > 56319 || (i9 = i10 + 1) >= length || str.charAt(i9) < 56320 || str.charAt(i9) > 57343) {
                        i11++;
                    } else {
                        i11 += 4;
                        i10 = i9;
                    }
                    i10++;
                }
                return i11;
            case 1:
                return ((ByteString) obj).size();
            case 2:
                return 1;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue >= 0) {
                    return a0.d.s(iIntValue);
                }
                return 10;
            case 4:
                return 4;
            case 5:
                long jLongValue = ((Long) obj).longValue();
                if (((-128) & jLongValue) == 0) {
                    return 1;
                }
                if (((-16384) & jLongValue) == 0) {
                    return 2;
                }
                if (((-2097152) & jLongValue) == 0) {
                    return 3;
                }
                if (((-268435456) & jLongValue) == 0) {
                    return 4;
                }
                if (((-34359738368L) & jLongValue) == 0) {
                    return 5;
                }
                if (((-4398046511104L) & jLongValue) == 0) {
                    return 6;
                }
                if (((-562949953421312L) & jLongValue) == 0) {
                    return 7;
                }
                if (((-72057594037927936L) & jLongValue) == 0) {
                    return 8;
                }
                return (jLongValue & Long.MIN_VALUE) == 0 ? 9 : 10;
            default:
                return 8;
        }
    }
}
