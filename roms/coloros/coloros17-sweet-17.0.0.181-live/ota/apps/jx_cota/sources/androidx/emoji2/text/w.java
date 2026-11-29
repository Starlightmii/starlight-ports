package androidx.emoji2.text;

import java.nio.ByteBuffer;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final ThreadLocal d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1422c = 0;

    public w(t tVar, int i7) {
        this.f1421b = tVar;
        this.f1420a = i7;
    }

    public final int a(int i7) {
        r0.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.d;
        int i10 = iA + aVarB.f6300a;
        return byteBuffer.getInt((i7 * 4) + byteBuffer.getInt(i10) + i10 + 4);
    }

    public final r0.a b() {
        ThreadLocal threadLocal = d;
        r0.a aVar = (r0.a) threadLocal.get();
        if (aVar == null) {
            aVar = new r0.a();
            threadLocal.set(aVar);
        }
        r0.b bVar = (r0.b) this.f1421b.f1413b;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i7 = iA + bVar.f6300a;
            int i10 = (this.f1420a * 4) + ((ByteBuffer) bVar.d).getInt(i7) + i7 + 4;
            int i11 = ((ByteBuffer) bVar.d).getInt(i10) + i10;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.d;
            aVar.d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f6300a = i11;
                int i12 = i11 - byteBuffer.getInt(i11);
                aVar.f6301b = i12;
                aVar.f6302c = ((ByteBuffer) aVar.d).getShort(i12);
                return aVar;
            }
            aVar.f6300a = 0;
            aVar.f6301b = 0;
            aVar.f6302c = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i7;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        r0.a aVarB = b();
        int iA = aVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.d).getInt(iA + aVarB.f6300a) : 0));
        sb.append(", codepoints:");
        r0.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i10 = iA2 + aVarB2.f6300a;
            i7 = ((ByteBuffer) aVarB2.d).getInt(((ByteBuffer) aVarB2.d).getInt(i10) + i10);
        } else {
            i7 = 0;
        }
        for (int i11 = 0; i11 < i7; i11++) {
            sb.append(Integer.toHexString(a(i11)));
            sb.append(StringUtils.SPACE);
        }
        return sb.toString();
    }
}
