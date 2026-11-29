package ah;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f307b = new HashMap();
    public final HashSet c = new HashSet();
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f308e;

    public f(CharSequence[]... charSequenceArr) {
        int i9 = CborTagType.MAX_VALUE;
        int i10 = 0;
        for (CharSequence[] charSequenceArr2 : charSequenceArr) {
            this.f307b.put(charSequenceArr2[0].toString(), charSequenceArr2[1].toString());
            this.c.add(Character.valueOf(charSequenceArr2[0].charAt(0)));
            int length = charSequenceArr2[0].length();
            i9 = length < i9 ? length : i9;
            if (length > i10) {
                i10 = length;
            }
        }
        this.d = i9;
        this.f308e = i10;
    }

    @Override // ah.b
    public final int a(String str, int i9, StringWriter stringWriter) throws IOException {
        if (!this.c.contains(Character.valueOf(str.charAt(i9)))) {
            return 0;
        }
        int length = this.f308e;
        if (i9 + length > str.length()) {
            length = str.length() - i9;
        }
        while (length >= this.d) {
            String str2 = (String) this.f307b.get(str.subSequence(i9, i9 + length).toString());
            if (str2 != null) {
                stringWriter.write(str2);
                return length;
            }
            length--;
        }
        return 0;
    }
}
