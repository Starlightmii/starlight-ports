package com.heytap.nearx.protobuff.wire;

import androidx.view.e;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class ProtoReader {
    private static final int FIELD_ENCODING_MASK = 7;
    private static final int RECURSION_LIMIT = 65;
    private static final int STATE_END_GROUP = 4;
    private static final int STATE_FIXED32 = 5;
    private static final int STATE_FIXED64 = 1;
    private static final int STATE_LENGTH_DELIMITED = 2;
    private static final int STATE_PACKED_TAG = 7;
    private static final int STATE_START_GROUP = 3;
    private static final int STATE_TAG = 6;
    private static final int STATE_VARINT = 0;
    static final int TAG_FIELD_ENCODING_BITS = 3;
    private FieldEncoding nextFieldEncoding;
    private int recursionDepth;
    private final BufferedSource source;
    private long pos = 0;
    private long limit = Long.MAX_VALUE;
    private int state = 2;
    private int tag = -1;
    private long pushedLimit = -1;

    public ProtoReader(BufferedSource bufferedSource) {
        this.source = bufferedSource;
    }

    private void afterPackableScalar(int i9) throws IOException {
        if (this.state != i9) {
            long j2 = this.pos;
            long j3 = this.limit;
            if (j2 > j3) {
                throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
            }
            if (j2 != j3) {
                this.state = 7;
                return;
            } else {
                this.limit = this.pushedLimit;
                this.pushedLimit = -1L;
            }
        }
        this.state = 6;
    }

    private long beforeLengthDelimitedScalar() throws IOException {
        if (this.state != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.state);
        }
        long j2 = this.limit - this.pos;
        this.source.require(j2);
        this.state = 6;
        this.pos = this.limit;
        this.limit = this.pushedLimit;
        this.pushedLimit = -1L;
        return j2;
    }

    private int internalReadVarint32() throws IOException {
        int i9;
        this.pos++;
        byte b4 = this.source.readByte();
        if (b4 >= 0) {
            return b4;
        }
        int i10 = b4 & 127;
        this.pos++;
        byte b6 = this.source.readByte();
        if (b6 >= 0) {
            i9 = b6 << 7;
        } else {
            i10 |= (b6 & 127) << 7;
            this.pos++;
            byte b10 = this.source.readByte();
            if (b10 >= 0) {
                i9 = b10 << 14;
            } else {
                i10 |= (b10 & 127) << 14;
                this.pos++;
                byte b11 = this.source.readByte();
                if (b11 < 0) {
                    int i11 = i10 | ((b11 & 127) << 21);
                    this.pos++;
                    byte b12 = this.source.readByte();
                    int i12 = i11 | (b12 << 28);
                    if (b12 >= 0) {
                        return i12;
                    }
                    for (int i13 = 0; i13 < 5; i13++) {
                        this.pos++;
                        if (this.source.readByte() >= 0) {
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

    private void skipGroup(int i9) throws IOException {
        while (this.pos < this.limit && !this.source.exhausted()) {
            int iInternalReadVarint32 = internalReadVarint32();
            if (iInternalReadVarint32 == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i10 = iInternalReadVarint32 >> 3;
            int i11 = iInternalReadVarint32 & 7;
            if (i11 == 0) {
                this.state = 0;
                readVarint64();
            } else if (i11 == 1) {
                this.state = 1;
                readFixed64();
            } else if (i11 == 2) {
                long jInternalReadVarint32 = internalReadVarint32();
                this.pos += jInternalReadVarint32;
                this.source.skip(jInternalReadVarint32);
            } else if (i11 == 3) {
                skipGroup(i10);
            } else if (i11 == 4) {
                if (i10 != i9) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else {
                if (i11 != 5) {
                    throw new ProtocolException(e.f(i11, "Unexpected field encoding: "));
                }
                this.state = 5;
                readFixed32();
            }
        }
        throw new EOFException();
    }

    public long beginMessage() throws IOException {
        if (this.state != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()");
        }
        int i9 = this.recursionDepth + 1;
        this.recursionDepth = i9;
        if (i9 > 65) {
            throw new IOException("Wire recursion limit exceeded");
        }
        long j2 = this.pushedLimit;
        this.pushedLimit = -1L;
        this.state = 6;
        return j2;
    }

    public void endMessage(long j2) throws IOException {
        if (this.state != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
        int i9 = this.recursionDepth - 1;
        this.recursionDepth = i9;
        if (i9 < 0 || this.pushedLimit != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()");
        }
        if (this.pos == this.limit || i9 == 0) {
            this.limit = j2;
            return;
        }
        throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
    }

    public int nextTag() throws IOException {
        int i9 = this.state;
        if (i9 == 7) {
            this.state = 2;
            return this.tag;
        }
        if (i9 != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.pos < this.limit && !this.source.exhausted()) {
            int iInternalReadVarint32 = internalReadVarint32();
            if (iInternalReadVarint32 == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i10 = iInternalReadVarint32 >> 3;
            this.tag = i10;
            int i11 = iInternalReadVarint32 & 7;
            if (i11 == 0) {
                this.nextFieldEncoding = FieldEncoding.VARINT;
                this.state = 0;
                return i10;
            }
            if (i11 == 1) {
                this.nextFieldEncoding = FieldEncoding.FIXED64;
                this.state = 1;
                return i10;
            }
            if (i11 == 2) {
                this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
                this.state = 2;
                int iInternalReadVarint33 = internalReadVarint32();
                if (iInternalReadVarint33 < 0) {
                    throw new ProtocolException(e.f(iInternalReadVarint33, "Negative length: "));
                }
                if (this.pushedLimit != -1) {
                    throw new IllegalStateException();
                }
                long j2 = this.limit;
                this.pushedLimit = j2;
                long j3 = this.pos + ((long) iInternalReadVarint33);
                this.limit = j3;
                if (j3 <= j2) {
                    return this.tag;
                }
                throw new EOFException();
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i11 != 5) {
                    throw new ProtocolException(e.f(i11, "Unexpected field encoding: "));
                }
                this.nextFieldEncoding = FieldEncoding.FIXED32;
                this.state = 5;
                return i10;
            }
            skipGroup(i10);
        }
        return -1;
    }

    public FieldEncoding peekFieldEncoding() {
        return this.nextFieldEncoding;
    }

    public ByteString readBytes() throws IOException {
        return this.source.readByteString(beforeLengthDelimitedScalar());
    }

    public int readFixed32() throws IOException {
        int i9 = this.state;
        if (i9 != 5 && i9 != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.require(4L);
        this.pos += 4;
        int intLe = this.source.readIntLe();
        afterPackableScalar(5);
        return intLe;
    }

    public long readFixed64() throws IOException {
        int i9 = this.state;
        if (i9 != 1 && i9 != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.require(8L);
        this.pos += 8;
        long longLe = this.source.readLongLe();
        afterPackableScalar(1);
        return longLe;
    }

    public String readString() throws IOException {
        return this.source.readUtf8(beforeLengthDelimitedScalar());
    }

    public int readVarint32() throws IOException {
        int i9 = this.state;
        if (i9 == 0 || i9 == 2) {
            int iInternalReadVarint32 = internalReadVarint32();
            afterPackableScalar(0);
            return iInternalReadVarint32;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
    }

    public long readVarint64() throws IOException {
        int i9 = this.state;
        if (i9 != 0 && i9 != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
        }
        long j2 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            this.pos++;
            byte b4 = this.source.readByte();
            j2 |= ((long) (b4 & 127)) << i10;
            if ((b4 & 128) == 0) {
                afterPackableScalar(0);
                return j2;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public void skip() throws IOException {
        int i9 = this.state;
        if (i9 == 0) {
            readVarint64();
            return;
        }
        if (i9 == 1) {
            readFixed64();
            return;
        }
        if (i9 == 2) {
            this.source.skip(beforeLengthDelimitedScalar());
        } else {
            if (i9 != 5) {
                throw new IllegalStateException("Unexpected call to skip()");
            }
            readFixed32();
        }
    }
}
