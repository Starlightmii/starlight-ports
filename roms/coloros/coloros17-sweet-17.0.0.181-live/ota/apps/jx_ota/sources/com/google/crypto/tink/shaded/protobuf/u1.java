package com.google.crypto.tink.shaded.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends w1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6886b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(Unsafe unsafe, int i9) {
        super(unsafe);
        this.f6886b = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final void c(long j2, byte[] bArr, long j3) {
        switch (this.f6886b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final boolean d(Object obj, long j2) {
        switch (this.f6886b) {
            case 0:
                if (x1.f6911i) {
                    if (x1.g(obj, j2) == 0) {
                        return false;
                    }
                } else if (x1.h(obj, j2) == 0) {
                    return false;
                }
                return true;
            default:
                if (x1.f6911i) {
                    if (x1.g(obj, j2) == 0) {
                        return false;
                    }
                } else if (x1.h(obj, j2) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final byte e(long j2) {
        switch (this.f6886b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final byte f(Object obj, long j2) {
        switch (this.f6886b) {
            case 0:
                return x1.f6911i ? x1.g(obj, j2) : x1.h(obj, j2);
            default:
                return x1.f6911i ? x1.g(obj, j2) : x1.h(obj, j2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final double g(Object obj, long j2) {
        switch (this.f6886b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(k(obj, j2));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final float h(Object obj, long j2) {
        switch (this.f6886b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(i(obj, j2));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final long j(long j2) {
        switch (this.f6886b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final void n(Object obj, long j2, boolean z10) {
        switch (this.f6886b) {
            case 0:
                if (!x1.f6911i) {
                    x1.p(obj, j2, z10 ? (byte) 1 : (byte) 0);
                } else {
                    x1.o(obj, j2, z10 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!x1.f6911i) {
                    x1.p(obj, j2, z10 ? (byte) 1 : (byte) 0);
                } else {
                    x1.o(obj, j2, z10 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final void o(Object obj, long j2, byte b4) {
        switch (this.f6886b) {
            case 0:
                if (!x1.f6911i) {
                    x1.p(obj, j2, b4);
                } else {
                    x1.o(obj, j2, b4);
                }
                break;
            default:
                if (!x1.f6911i) {
                    x1.p(obj, j2, b4);
                } else {
                    x1.o(obj, j2, b4);
                }
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final void p(Object obj, long j2, double d) {
        switch (this.f6886b) {
            case 0:
                s(obj, j2, Double.doubleToLongBits(d));
                break;
            default:
                s(obj, j2, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w1
    public final void q(Object obj, long j2, float f3) {
        switch (this.f6886b) {
            case 0:
                r(obj, Float.floatToIntBits(f3), j2);
                break;
            default:
                r(obj, Float.floatToIntBits(f3), j2);
                break;
        }
    }
}
