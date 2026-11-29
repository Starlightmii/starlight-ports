package com.oplus.ota.util.livenotice;

import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class SpanAttr {

    @o7.b(AcTraceConstant.EVENT_END)
    private final int mEnd;

    @o7.b("flag")
    private final int mFlag;

    @o7.b(AcTraceConstant.EVENT_START)
    private final int mStart;

    public SpanAttr(int i9, int i10, int i11) {
        this.mStart = i9;
        this.mEnd = i10;
        this.mFlag = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpanAttr spanAttr = (SpanAttr) obj;
        return this.mStart == spanAttr.mStart && this.mEnd == spanAttr.mEnd && this.mFlag == spanAttr.mFlag;
    }

    public int getEnd() {
        return this.mEnd;
    }

    public int getFlag() {
        return this.mFlag;
    }

    public int getStart() {
        return this.mStart;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mStart), Integer.valueOf(this.mEnd), Integer.valueOf(this.mFlag));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpanAttr{start=");
        sb2.append(this.mStart);
        sb2.append(", end=");
        sb2.append(this.mEnd);
        sb2.append(", flag=");
        return dc.a.g(sb2, this.mFlag, '}');
    }

    public SpanAttr(int i9, int i10) {
        this(i9, i10, 0);
    }
}
