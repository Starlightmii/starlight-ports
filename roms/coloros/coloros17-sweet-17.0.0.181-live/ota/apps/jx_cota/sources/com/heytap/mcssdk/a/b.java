package com.heytap.mcssdk.a;

import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements BinaryDecoder, BinaryEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4970a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4971b = 76;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4972c = 64;
    protected static final int d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final byte f4973e = 61;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f4974m = 8192;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final byte f4975f = f4973e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final int f4976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected byte[] f4977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f4978i;
    protected boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f4979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f4980l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f4981n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f4982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f4983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4984q;

    public b(int i7, int i10, int i11, int i12) {
        this.f4981n = i7;
        this.f4982o = i10;
        this.f4976g = (i11 <= 0 || i12 <= 0) ? 0 : (i11 / i10) * i10;
        this.f4983p = i12;
    }

    private void a() {
        byte[] bArr = this.f4977h;
        if (bArr == null) {
            this.f4977h = new byte[d()];
            this.f4978i = 0;
            this.f4984q = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f4977h = bArr2;
        }
    }

    private void e() {
        this.f4977h = null;
        this.f4978i = 0;
        this.f4984q = 0;
        this.f4979k = 0;
        this.f4980l = 0;
        this.j = false;
    }

    public abstract void a(byte[] bArr, int i7, int i10);

    public abstract void b(byte[] bArr, int i7, int i10);

    public boolean b() {
        return this.f4977h != null;
    }

    public abstract boolean b(byte b10);

    public int c() {
        if (this.f4977h != null) {
            return this.f4978i - this.f4984q;
        }
        return 0;
    }

    public int d() {
        return 8192;
    }

    @Override // org.apache.commons.codec.Decoder
    public Object decode(Object obj) throws DecoderException {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new DecoderException("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
    }

    public String j(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    public String k(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    public boolean l(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b10 : bArr) {
            if (61 == b10 || b(b10)) {
                return true;
            }
        }
        return false;
    }

    public long m(byte[] bArr) {
        int length = bArr.length;
        int i7 = this.f4981n;
        long j = ((long) (((length + i7) - 1) / i7)) * ((long) this.f4982o);
        int i10 = this.f4976g;
        return i10 > 0 ? ((((((long) i10) + j) - 1) / ((long) i10)) * ((long) this.f4983p)) + j : j;
    }

    public void a(int i7) {
        byte[] bArr = this.f4977h;
        if (bArr == null || bArr.length < this.f4978i + i7) {
            a();
        }
    }

    public boolean b(byte[] bArr, boolean z10) {
        byte b10;
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (!b(bArr[i7]) && (!z10 || ((b10 = bArr[i7]) != 61 && !c(b10)))) {
                return false;
            }
        }
        return true;
    }

    public int c(byte[] bArr, int i7, int i10) {
        if (this.f4977h == null) {
            return this.j ? -1 : 0;
        }
        int iMin = Math.min(c(), i10);
        System.arraycopy(this.f4977h, this.f4984q, bArr, i7, iMin);
        int i11 = this.f4984q + iMin;
        this.f4984q = i11;
        if (i11 >= this.f4978i) {
            this.f4977h = null;
        }
        return iMin;
    }

    public boolean d(String str) {
        return b(StringUtils.getBytesUtf8(str), true);
    }

    @Override // org.apache.commons.codec.BinaryDecoder
    public byte[] decode(byte[] bArr) {
        e();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        b(bArr, 0, bArr.length);
        b(bArr, 0, -1);
        int i7 = this.f4978i;
        byte[] bArr2 = new byte[i7];
        c(bArr2, 0, i7);
        return bArr2;
    }

    @Override // org.apache.commons.codec.BinaryEncoder
    public byte[] encode(byte[] bArr) {
        e();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a(bArr, 0, bArr.length);
        a(bArr, 0, -1);
        int i7 = this.f4978i - this.f4984q;
        byte[] bArr2 = new byte[i7];
        c(bArr2, 0, i7);
        return bArr2;
    }

    public static boolean c(byte b10) {
        return b10 == 9 || b10 == 10 || b10 == 13 || b10 == 32;
    }

    public byte[] c(String str) {
        return decode(StringUtils.getBytesUtf8(str));
    }
}
