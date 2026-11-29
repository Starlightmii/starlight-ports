package androidx.emoji2.text;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final ThreadLocal d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cb.a f1571b;
    public volatile int c = 0;

    public o(cb.a aVar, int i9) {
        this.f1571b = aVar;
        this.f1570a = i9;
    }

    public final int a(int i9) {
        androidx.emoji2.text.flatbuffer.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarC.d;
        int i10 = iA + aVarC.f1381a;
        return byteBuffer.getInt((i9 * 4) + byteBuffer.getInt(i10) + i10 + 4);
    }

    public final int b() {
        androidx.emoji2.text.flatbuffer.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i9 = iA + aVarC.f1381a;
        return ((ByteBuffer) aVarC.d).getInt(((ByteBuffer) aVarC.d).getInt(i9) + i9);
    }

    public final androidx.emoji2.text.flatbuffer.a c() {
        ThreadLocal threadLocal = d;
        androidx.emoji2.text.flatbuffer.a aVar = (androidx.emoji2.text.flatbuffer.a) threadLocal.get();
        if (aVar == null) {
            aVar = new androidx.emoji2.text.flatbuffer.a();
            threadLocal.set(aVar);
        }
        androidx.emoji2.text.flatbuffer.b bVar = (androidx.emoji2.text.flatbuffer.b) this.f1571b.f2886a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i9 = iA + bVar.f1381a;
            int i10 = (this.f1570a * 4) + ((ByteBuffer) bVar.d).getInt(i9) + i9 + 4;
            int i11 = ((ByteBuffer) bVar.d).getInt(i10) + i10;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.d;
            aVar.d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f1381a = i11;
                int i12 = i11 - byteBuffer.getInt(i11);
                aVar.f1382b = i12;
                aVar.c = ((ByteBuffer) aVar.d).getShort(i12);
            } else {
                aVar.f1381a = 0;
                aVar.f1382b = 0;
                aVar.c = 0;
            }
        }
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        androidx.emoji2.text.flatbuffer.a aVarC = c();
        int iA = aVarC.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarC.d).getInt(iA + aVarC.f1381a) : 0));
        sb2.append(", codepoints:");
        int iB = b();
        for (int i9 = 0; i9 < iB; i9++) {
            sb2.append(Integer.toHexString(a(i9)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
