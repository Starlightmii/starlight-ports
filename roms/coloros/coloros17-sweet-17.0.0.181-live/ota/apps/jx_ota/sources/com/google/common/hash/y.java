package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class y extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6622n;

    @Override // com.google.common.hash.c
    public final j f0() {
        long j2 = this.f6620l;
        long j3 = this.f6622n;
        long j4 = j2 ^ j3;
        long j10 = j3 ^ this.f6621m;
        long j11 = j4 + j10;
        long j12 = j10 + j11;
        long j13 = (j11 ^ (j11 >>> 33)) * (-49064778989728563L);
        long j14 = (j13 ^ (j13 >>> 33)) * (-4265267296055464877L);
        long j15 = (j12 ^ (j12 >>> 33)) * (-49064778989728563L);
        long j16 = (j15 ^ (j15 >>> 33)) * (-4265267296055464877L);
        long j17 = j16 ^ (j16 >>> 33);
        long j18 = (j14 ^ (j14 >>> 33)) + j17;
        this.f6620l = j18;
        this.f6621m = j17 + j18;
        return j.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f6620l).putLong(this.f6621m).array());
    }

    @Override // com.google.common.hash.c
    public final void i0(ByteBuffer byteBuffer) {
        long j2 = byteBuffer.getLong();
        long j3 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
        this.f6620l = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j4 = this.f6621m;
        this.f6620l = ((jRotateLeft2 + j4) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j4;
        this.f6621m = jRotateLeft3;
        this.f6621m = ((Long.rotateLeft(jRotateLeft3, 31) + this.f6620l) * 5) + 944331445;
        this.f6622n += 16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.common.hash.c
    public final void j0(ByteBuffer byteBuffer) {
        long unsignedInt;
        long unsignedInt2;
        long unsignedInt3;
        long unsignedInt4;
        long unsignedInt5;
        long unsignedInt6;
        long unsignedInt7;
        this.f6622n = byteBuffer.remaining() + this.f6622n;
        long unsignedInt8 = 0;
        switch (byteBuffer.remaining()) {
            case 1:
                unsignedInt = 0;
                unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 2:
                unsignedInt2 = 0;
                unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 3:
                unsignedInt3 = 0;
                unsignedInt2 = (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16) ^ unsignedInt3;
                unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 4:
                unsignedInt4 = 0;
                unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                unsignedInt2 = (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16) ^ unsignedInt3;
                unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 5:
                unsignedInt5 = 0;
                unsignedInt4 = unsignedInt5 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(4))) << 32);
                unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                unsignedInt2 = (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16) ^ unsignedInt3;
                unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 6:
                unsignedInt6 = 0;
                unsignedInt5 = (((long) Byte.toUnsignedInt(byteBuffer.get(5))) << 40) ^ unsignedInt6;
                unsignedInt4 = unsignedInt5 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(4))) << 32);
                unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                unsignedInt2 = (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16) ^ unsignedInt3;
                unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 7:
                unsignedInt6 = ((long) Byte.toUnsignedInt(byteBuffer.get(6))) << 48;
                unsignedInt5 = (((long) Byte.toUnsignedInt(byteBuffer.get(5))) << 40) ^ unsignedInt6;
                unsignedInt4 = unsignedInt5 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(4))) << 32);
                unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                unsignedInt2 = (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16) ^ unsignedInt3;
                unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 8:
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 9:
                unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 10:
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 11:
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 12:
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 13:
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(12))) << 32;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 14:
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(13))) << 40;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(12))) << 32;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 15:
                unsignedInt8 = ((long) Byte.toUnsignedInt(byteBuffer.get(14))) << 48;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(13))) << 40;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(12))) << 32;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                unsignedInt7 = byteBuffer.getLong();
                this.f6620l = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f6620l;
                this.f6621m ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            default:
                throw new AssertionError("Should never get here.");
        }
    }
}
