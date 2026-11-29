package androidx.emoji2.text;

import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1573b;
    public int c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1575f;

    public int a(int i9) {
        SparseArray sparseArray = ((s) this.f1574e).f1582a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(i9);
        int i10 = 1;
        int i11 = 2;
        if (this.f1572a == 2) {
            if (sVar != null) {
                this.f1574e = sVar;
                this.c++;
            } else if (i9 == 65038) {
                b();
            } else if (i9 != 65039) {
                s sVar2 = (s) this.f1574e;
                if (sVar2.f1583b != null) {
                    i11 = 3;
                    if (this.c != 1) {
                        this.f1575f = sVar2;
                        b();
                    } else if (c()) {
                        this.f1575f = (s) this.f1574e;
                        b();
                    } else {
                        b();
                    }
                } else {
                    b();
                }
            }
            i10 = i11;
        } else if (sVar == null) {
            b();
        } else {
            this.f1572a = 2;
            this.f1574e = sVar;
            this.c = 1;
            i10 = i11;
        }
        this.f1573b = i9;
        return i10;
    }

    public void b() {
        this.f1572a = 1;
        this.f1574e = (s) this.d;
        this.c = 0;
    }

    public boolean c() {
        androidx.emoji2.text.flatbuffer.a aVarC = ((s) this.f1574e).f1583b.c();
        int iA = aVarC.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarC.d).get(iA + aVarC.f1381a) == 0) || this.f1573b == 65039;
    }
}
