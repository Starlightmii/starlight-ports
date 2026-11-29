package com.squareup.wire;

import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8462a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(FieldEncoding fieldEncoding, Class cls, int i9) {
        super(fieldEncoding, cls);
        this.f8462a = i9;
    }

    @Override // com.squareup.wire.h
    public final Object decode(i iVar) throws IOException {
        switch (this.f8462a) {
            case 0:
                return Float.valueOf(Float.intBitsToFloat(iVar.g()));
            case 1:
                return Double.valueOf(Double.longBitsToDouble(iVar.h()));
            case 2:
                return iVar.f8467a.readUtf8(iVar.b());
            case 3:
                return iVar.f8467a.readByteString(iVar.b());
            case 4:
                int i9 = iVar.i();
                if (i9 == 0) {
                    return Boolean.FALSE;
                }
                if (i9 == 1) {
                    return Boolean.TRUE;
                }
                throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(i9)));
            case 5:
                return Integer.valueOf(iVar.i());
            case 6:
                return Integer.valueOf(iVar.i());
            case 7:
                int i10 = iVar.i();
                return Integer.valueOf((-(i10 & 1)) ^ (i10 >>> 1));
            case 8:
                return Integer.valueOf(iVar.g());
            case 9:
                return Long.valueOf(iVar.j());
            case 10:
                return Long.valueOf(iVar.j());
            case 11:
                long j2 = iVar.j();
                return Long.valueOf((-(j2 & 1)) ^ (j2 >>> 1));
            default:
                return Long.valueOf(iVar.h());
        }
    }

    @Override // com.squareup.wire.h
    public final void encode(j jVar, Object obj) throws IOException {
        switch (this.f8462a) {
            case 0:
                jVar.f8473a.writeIntLe(Float.floatToIntBits(((Float) obj).floatValue()));
                break;
            case 1:
                jVar.f8473a.writeLongLe(Double.doubleToLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                jVar.f8473a.writeUtf8((String) obj);
                break;
            case 3:
                jVar.c((ByteString) obj);
                break;
            case 4:
                jVar.d(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue < 0) {
                    jVar.e(iIntValue);
                } else {
                    jVar.d(iIntValue);
                }
                break;
            case 6:
                jVar.d(((Integer) obj).intValue());
                break;
            case 7:
                int iIntValue2 = ((Integer) obj).intValue();
                jVar.d((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                break;
            case 8:
                jVar.f8473a.writeIntLe(((Integer) obj).intValue());
                break;
            case 9:
                jVar.e(((Long) obj).longValue());
                break;
            case 10:
                jVar.e(((Long) obj).longValue());
                break;
            case 11:
                long jLongValue = ((Long) obj).longValue();
                jVar.e((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            default:
                jVar.f8473a.writeLongLe(((Long) obj).longValue());
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    @Override // com.squareup.wire.h
    public final int encodedSize(Object obj) {
        int i9;
        switch (this.f8462a) {
            case 0:
                return 4;
            case 1:
                return 8;
            case 2:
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
            case 3:
                return ((ByteString) obj).size();
            case 4:
                return 1;
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue >= 0) {
                    return j.a(iIntValue);
                }
                return 10;
            case 6:
                return j.a(((Integer) obj).intValue());
            case 7:
                int iIntValue2 = ((Integer) obj).intValue();
                return j.a((iIntValue2 >> 31) ^ (iIntValue2 << 1));
            case 8:
                return 4;
            case 9:
                return j.b(((Long) obj).longValue());
            case 10:
                return j.b(((Long) obj).longValue());
            case 11:
                long jLongValue = ((Long) obj).longValue();
                return j.b((jLongValue >> 63) ^ (jLongValue << 1));
            default:
                return 8;
        }
    }
}
