package t0;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteOrder f9324e = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteOrder f9325f = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataInputStream f9326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteOrder f9327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9328c;
    public byte[] d;

    public b(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this(byteArrayInputStream, 0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f9326a.available();
    }

    public final void b(int i7) throws IOException {
        int i10 = 0;
        while (i10 < i7) {
            DataInputStream dataInputStream = this.f9326a;
            int i11 = i7 - i10;
            int iSkip = (int) dataInputStream.skip(i11);
            if (iSkip <= 0) {
                if (this.d == null) {
                    this.d = new byte[8192];
                }
                iSkip = dataInputStream.read(this.d, 0, Math.min(8192, i11));
                if (iSkip == -1) {
                    throw new EOFException(a0.c.l("Reached EOF while skipping ", i7, " bytes."));
                }
            }
            i10 += iSkip;
        }
        this.f9328c += i10;
    }

    @Override // java.io.InputStream
    public final void mark(int i7) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f9328c++;
        return this.f9326a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f9328c++;
        return this.f9326a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f9328c++;
        int i7 = this.f9326a.read();
        if (i7 >= 0) {
            return (byte) i7;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f9328c += 2;
        return this.f9326a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i7, int i10) throws IOException {
        this.f9328c += i10;
        this.f9326a.readFully(bArr, i7, i10);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f9328c += 4;
        DataInputStream dataInputStream = this.f9326a;
        int i7 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        if ((i7 | i10 | i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9327b;
        if (byteOrder == f9324e) {
            return (i12 << 24) + (i11 << 16) + (i10 << 8) + i7;
        }
        if (byteOrder == f9325f) {
            return (i7 << 24) + (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IOException("Invalid byte order: " + this.f9327b);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        this.f9328c += 8;
        DataInputStream dataInputStream = this.f9326a;
        int i7 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        int i14 = dataInputStream.read();
        int i15 = dataInputStream.read();
        int i16 = dataInputStream.read();
        if ((i7 | i10 | i11 | i12 | i13 | i14 | i15 | i16) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9327b;
        if (byteOrder == f9324e) {
            return (((long) i16) << 56) + (((long) i15) << 48) + (((long) i14) << 40) + (((long) i13) << 32) + (((long) i12) << 24) + (((long) i11) << 16) + (((long) i10) << 8) + ((long) i7);
        }
        if (byteOrder == f9325f) {
            return (((long) i7) << 56) + (((long) i10) << 48) + (((long) i11) << 40) + (((long) i12) << 32) + (((long) i13) << 24) + (((long) i14) << 16) + (((long) i15) << 8) + ((long) i16);
        }
        throw new IOException("Invalid byte order: " + this.f9327b);
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        int i7;
        this.f9328c += 2;
        DataInputStream dataInputStream = this.f9326a;
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        if ((i10 | i11) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9327b;
        if (byteOrder == f9324e) {
            i7 = (i11 << 8) + i10;
        } else {
            if (byteOrder != f9325f) {
                throw new IOException("Invalid byte order: " + this.f9327b);
            }
            i7 = (i10 << 8) + i11;
        }
        return (short) i7;
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f9328c += 2;
        return this.f9326a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f9328c++;
        return this.f9326a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f9328c += 2;
        DataInputStream dataInputStream = this.f9326a;
        int i7 = dataInputStream.read();
        int i10 = dataInputStream.read();
        if ((i7 | i10) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9327b;
        if (byteOrder == f9324e) {
            return (i10 << 8) + i7;
        }
        if (byteOrder == f9325f) {
            return (i7 << 8) + i10;
        }
        throw new IOException("Invalid byte order: " + this.f9327b);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i7) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    public b(InputStream inputStream, int i7) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f9327b = byteOrder;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f9326a = dataInputStream;
        dataInputStream.mark(0);
        this.f9328c = 0;
        this.f9327b = byteOrder;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i10) throws IOException {
        int i11 = this.f9326a.read(bArr, i7, i10);
        this.f9328c += i11;
        return i11;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f9328c += bArr.length;
        this.f9326a.readFully(bArr);
    }
}
