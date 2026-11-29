package v1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import j0.r;
import org.apache.commons.compress.archivers.zip.UnixStat;

/* JADX INFO: loaded from: classes.dex */
public final class m implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9792b;

    public m(int i7) {
        switch (i7) {
            case 3:
                this.f9792b = new byte[64];
                break;
            default:
                this.f9791a = UnixStat.PERM_MASK;
                this.f9792b = new String[4096];
                a(0, 4, 1185263, "$ref");
                String str = s1.a.f8770c;
                a(0, str.length(), str.hashCode(), str);
                break;
        }
    }

    public String a(int i7, int i10, int i11, String str) {
        int i12 = this.f9791a & i11;
        String[] strArr = (String[]) this.f9792b;
        String str2 = strArr[i12];
        if (str2 != null) {
            if (i11 == str2.hashCode() && i10 == str2.length() && str.startsWith(str2, i7)) {
                return str2;
            }
            char[] cArr = new char[i10];
            str.getChars(i7, i10 + i7, cArr, 0);
            return new String(cArr);
        }
        if (i10 != str.length()) {
            char[] cArr2 = new char[i10];
            str.getChars(i7, i10 + i7, cArr2, 0);
            str = new String(cArr2);
        }
        String strIntern = str.intern();
        strArr[i12] = strIntern;
        return strIntern;
    }

    public void b(int i7) {
        byte[] bArr = (byte[]) this.f9792b;
        int length = bArr.length * 2;
        int i10 = this.f9791a;
        int i11 = i7 + i10;
        if (length <= i11) {
            length = i11;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        this.f9792b = bArr2;
    }

    public void c(int i7, int i10) {
        int i11 = this.f9791a;
        int i12 = i11 + 2;
        if (i12 > ((byte[]) this.f9792b).length) {
            b(2);
        }
        byte[] bArr = (byte[]) this.f9792b;
        bArr[i11] = (byte) i7;
        bArr[i11 + 1] = (byte) i10;
        this.f9791a = i12;
    }

    public void d(int i7, int i10) {
        int i11 = this.f9791a;
        int i12 = i11 + 3;
        if (i12 > ((byte[]) this.f9792b).length) {
            b(3);
        }
        byte[] bArr = (byte[]) this.f9792b;
        bArr[i11] = (byte) i7;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) i10;
        this.f9791a = i12;
    }

    public void e(int i7) {
        int i10 = this.f9791a;
        int i11 = i10 + 1;
        if (i11 > ((byte[]) this.f9792b).length) {
            b(1);
        }
        ((byte[]) this.f9792b)[i10] = (byte) i7;
        this.f9791a = i11;
    }

    public void f(byte[] bArr, int i7) {
        if (this.f9791a + i7 > ((byte[]) this.f9792b).length) {
            b(i7);
        }
        if (bArr != null) {
            System.arraycopy(bArr, 0, (byte[]) this.f9792b, this.f9791a, i7);
        }
        this.f9791a += i7;
    }

    public void g(int i7) {
        int i10 = this.f9791a;
        int i11 = i10 + 4;
        if (i11 > ((byte[]) this.f9792b).length) {
            b(4);
        }
        byte[] bArr = (byte[]) this.f9792b;
        bArr[i10] = (byte) (i7 >>> 24);
        bArr[i10 + 1] = (byte) (i7 >>> 16);
        bArr[i10 + 2] = (byte) (i7 >>> 8);
        bArr[i10 + 3] = (byte) i7;
        this.f9791a = i11;
    }

    public void h(int i7) {
        int i10 = this.f9791a;
        int i11 = i10 + 2;
        if (i11 > ((byte[]) this.f9792b).length) {
            b(2);
        }
        byte[] bArr = (byte[]) this.f9792b;
        bArr[i10] = (byte) (i7 >>> 8);
        bArr[i10 + 1] = (byte) i7;
        this.f9791a = i11;
    }

    @Override // j0.r
    public boolean perform(View view, j0.j jVar) {
        ((BottomSheetBehavior) this.f9792b).setState(this.f9791a);
        return true;
    }

    public m(String str, int i7) {
        if (!str.isEmpty()) {
            this.f9792b = str;
            this.f9791a = i7;
            return;
        }
        throw new IllegalArgumentException("keystoreAlias must not be empty");
    }

    public m(BottomSheetBehavior bottomSheetBehavior, int i7) {
        this.f9792b = bottomSheetBehavior;
        this.f9791a = i7;
    }
}
