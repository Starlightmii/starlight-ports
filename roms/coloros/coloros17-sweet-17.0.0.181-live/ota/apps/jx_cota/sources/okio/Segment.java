package okio;

import java.util.Arrays;
import ka.f;
import ka.i;
import x9.j;

/* JADX INFO: loaded from: classes.dex */
public final class Segment {
    public static final Companion Companion = new Companion(null);
    public static final int SHARE_MINIMUM = 1024;
    public static final int SIZE = 8192;
    public final byte[] data;
    public int limit;
    public Segment next;
    public boolean owner;
    public int pos;
    public Segment prev;
    public boolean shared;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public Segment() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void compact() {
        int i7;
        Segment segment = this.prev;
        if (segment == this) {
            throw new IllegalStateException("cannot compact");
        }
        i.b(segment);
        if (segment.owner) {
            int i10 = this.limit - this.pos;
            Segment segment2 = this.prev;
            i.b(segment2);
            int i11 = 8192 - segment2.limit;
            Segment segment3 = this.prev;
            i.b(segment3);
            if (segment3.shared) {
                i7 = 0;
            } else {
                Segment segment4 = this.prev;
                i.b(segment4);
                i7 = segment4.pos;
            }
            if (i10 > i11 + i7) {
                return;
            }
            Segment segment5 = this.prev;
            i.b(segment5);
            writeTo(segment5, i10);
            pop();
            SegmentPool.recycle(this);
        }
    }

    public final Segment pop() {
        Segment segment = this.next;
        if (segment == this) {
            segment = null;
        }
        Segment segment2 = this.prev;
        i.b(segment2);
        segment2.next = this.next;
        Segment segment3 = this.next;
        i.b(segment3);
        segment3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return segment;
    }

    public final Segment push(Segment segment) {
        i.e(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        Segment segment2 = this.next;
        i.b(segment2);
        segment2.prev = segment;
        this.next = segment;
        return segment;
    }

    public final Segment sharedCopy() {
        this.shared = true;
        return new Segment(this.data, this.pos, this.limit, true, false);
    }

    public final Segment split(int i7) {
        Segment segmentTake;
        if (i7 <= 0 || i7 > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i7 >= 1024) {
            segmentTake = sharedCopy();
        } else {
            segmentTake = SegmentPool.take();
            byte[] bArr = this.data;
            byte[] bArr2 = segmentTake.data;
            int i10 = this.pos;
            j.C(bArr, 0, bArr2, i10, i10 + i7);
        }
        segmentTake.limit = segmentTake.pos + i7;
        this.pos += i7;
        Segment segment = this.prev;
        i.b(segment);
        segment.push(segmentTake);
        return segmentTake;
    }

    public final Segment unsharedCopy() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        i.d(bArrCopyOf, "copyOf(this, size)");
        return new Segment(bArrCopyOf, this.pos, this.limit, false, true);
    }

    public final void writeTo(Segment segment, int i7) {
        i.e(segment, "sink");
        if (!segment.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i10 = segment.limit;
        int i11 = i10 + i7;
        if (i11 > 8192) {
            if (segment.shared) {
                throw new IllegalArgumentException();
            }
            int i12 = segment.pos;
            if (i11 - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = segment.data;
            j.C(bArr, 0, bArr, i12, i10);
            segment.limit -= segment.pos;
            segment.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = segment.data;
        int i13 = segment.limit;
        int i14 = this.pos;
        j.C(bArr2, i13, bArr3, i14, i14 + i7);
        segment.limit += i7;
        this.pos += i7;
    }

    public Segment(byte[] bArr, int i7, int i10, boolean z10, boolean z11) {
        i.e(bArr, "data");
        this.data = bArr;
        this.pos = i7;
        this.limit = i10;
        this.shared = z10;
        this.owner = z11;
    }
}
