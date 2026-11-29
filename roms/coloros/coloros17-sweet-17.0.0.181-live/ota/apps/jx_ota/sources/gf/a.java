package gf;

import androidx.view.e;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9232b;

    public a(String iv, String encryptContent) {
        j.g(iv, "iv");
        j.g(encryptContent, "encryptContent");
        this.f9231a = iv;
        this.f9232b = encryptContent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.b(this.f9231a, aVar.f9231a) && j.b(this.f9232b, aVar.f9232b);
    }

    public final int hashCode() {
        return this.f9232b.hashCode() + (this.f9231a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EncryptDataModel(iv=");
        sb2.append(this.f9231a);
        sb2.append(", encryptContent=");
        return e.o(sb2, this.f9232b, ')');
    }
}
