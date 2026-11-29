package com.oplus.nearx.protobuff.wire;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Buffer f7916a;
    public int d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7917b = 0;
    public long c = Long.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7918e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7919f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7920g = -1;

    public h(Buffer buffer) {
        this.f7916a = buffer;
    }

    public final void a(int i9) throws IOException {
        if (this.f7918e != i9) {
            long j2 = this.f7917b;
            long j3 = this.c;
            if (j2 > j3) {
                throw new IOException("Expected to end at " + this.c + " but was " + this.f7917b);
            }
            if (j2 != j3) {
                this.f7918e = 7;
                return;
            } else {
                this.c = this.f7920g;
                this.f7920g = -1L;
            }
        }
        this.f7918e = 6;
    }

    public final long b() {
        if (this.f7918e != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.f7918e);
        }
        long j2 = this.c - this.f7917b;
        this.f7916a.require(j2);
        this.f7918e = 6;
        this.f7917b = this.c;
        this.c = this.f7920g;
        this.f7920g = -1L;
        return j2;
    }

    public final long c() {
        if (this.f7918e != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()");
        }
        int i9 = this.d + 1;
        this.d = i9;
        if (i9 > 65) {
            throw new IOException("Wire recursion limit exceeded");
        }
        long j2 = this.f7920g;
        this.f7920g = -1L;
        this.f7918e = 6;
        return j2;
    }

    public final void d(long j2) {
        if (this.f7918e != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
        int i9 = this.d - 1;
        this.d = i9;
        if (i9 < 0 || this.f7920g != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()");
        }
        if (this.f7917b == this.c || i9 == 0) {
            this.c = j2;
            return;
        }
        throw new IOException("Expected to end at " + this.c + " but was " + this.f7917b);
    }

    public final int e() throws IOException {
        int i9;
        this.f7917b++;
        Buffer buffer = this.f7916a;
        byte b4 = buffer.readByte();
        if (b4 >= 0) {
            return b4;
        }
        int i10 = b4 & 127;
        this.f7917b++;
        byte b6 = buffer.readByte();
        if (b6 >= 0) {
            i9 = b6 << 7;
        } else {
            i10 |= (b6 & 127) << 7;
            this.f7917b++;
            byte b10 = buffer.readByte();
            if (b10 >= 0) {
                i9 = b10 << 14;
            } else {
                i10 |= (b10 & 127) << 14;
                this.f7917b++;
                byte b11 = buffer.readByte();
                if (b11 < 0) {
                    int i11 = i10 | ((b11 & 127) << 21);
                    this.f7917b++;
                    byte b12 = buffer.readByte();
                    int i12 = i11 | (b12 << 28);
                    if (b12 >= 0) {
                        return i12;
                    }
                    for (int i13 = 0; i13 < 5; i13++) {
                        this.f7917b++;
                        if (buffer.readByte() >= 0) {
                            return i12;
                        }
                    }
                    throw new ProtocolException("Malformed VARINT");
                }
                i9 = b11 << 21;
            }
        }
        return i9 | i10;
    }

    public final int f() {
        int i9 = this.f7918e;
        if (i9 == 7) {
            this.f7918e = 2;
            return this.f7919f;
        }
        if (i9 != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.f7917b < this.c && !this.f7916a.exhausted()) {
            int iE = e();
            if (iE == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i10 = iE >> 3;
            this.f7919f = i10;
            int i11 = iE & 7;
            if (i11 == 0) {
                this.f7918e = 0;
                return i10;
            }
            if (i11 == 1) {
                this.f7918e = 1;
                return i10;
            }
            if (i11 == 2) {
                this.f7918e = 2;
                int iE2 = e();
                if (iE2 < 0) {
                    throw new ProtocolException(androidx.view.e.f(iE2, "Negative length: "));
                }
                if (this.f7920g != -1) {
                    throw new IllegalStateException();
                }
                long j2 = this.c;
                this.f7920g = j2;
                long j3 = this.f7917b + ((long) iE2);
                this.c = j3;
                if (j3 <= j2) {
                    return this.f7919f;
                }
                throw new EOFException();
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i11 != 5) {
                    throw new ProtocolException(androidx.view.e.f(i11, "Unexpected field encoding: "));
                }
                this.f7918e = 5;
                return i10;
            }
            k(i10);
        }
        return -1;
    }

    public final int g() throws IOException {
        int i9 = this.f7918e;
        if (i9 != 5 && i9 != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.f7918e);
        }
        Buffer buffer = this.f7916a;
        buffer.require(4L);
        this.f7917b += 4;
        int intLe = buffer.readIntLe();
        a(5);
        return intLe;
    }

    public final long h() throws IOException {
        int i9 = this.f7918e;
        if (i9 != 1 && i9 != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.f7918e);
        }
        Buffer buffer = this.f7916a;
        buffer.require(8L);
        this.f7917b += 8;
        long longLe = buffer.readLongLe();
        a(1);
        return longLe;
    }

    public final int i() {
        int i9 = this.f7918e;
        if (i9 == 0 || i9 == 2) {
            int iE = e();
            a(0);
            return iE;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f7918e);
    }

    public final long j() throws IOException {
        int i9 = this.f7918e;
        if (i9 != 0 && i9 != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f7918e);
        }
        long j2 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            this.f7917b++;
            byte b4 = this.f7916a.readByte();
            j2 |= ((long) (b4 & 127)) << i10;
            if ((b4 & 128) == 0) {
                a(0);
                return j2;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public final void k(int i9) throws IOException {
        while (this.f7917b < this.c) {
            Buffer buffer = this.f7916a;
            if (buffer.exhausted()) {
                break;
            }
            int iE = e();
            if (iE == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i10 = iE >> 3;
            int i11 = iE & 7;
            if (i11 == 0) {
                this.f7918e = 0;
                j();
            } else if (i11 == 1) {
                this.f7918e = 1;
                h();
            } else if (i11 == 2) {
                long jE = e();
                this.f7917b += jE;
                buffer.skip(jE);
            } else if (i11 == 3) {
                k(i10);
            } else if (i11 == 4) {
                if (i10 != i9) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else {
                if (i11 != 5) {
                    throw new ProtocolException(androidx.view.e.f(i11, "Unexpected field encoding: "));
                }
                this.f7918e = 5;
                g();
            }
        }
        throw new EOFException();
    }
}
