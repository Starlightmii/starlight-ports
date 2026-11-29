package p000if;

import androidx.view.e;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f9956a;

    static {
        StringBuilder sb2 = new StringBuilder("persist.sys.");
        byte[] bArr = e9.a.f8715j;
        byte[] bArr2 = {bArr[0], bArr[1], bArr[2], bArr[3]};
        Charset charset = StandardCharsets.UTF_8;
        f9956a = e.p(sb2, new String(bArr2, charset), ".region");
        byte[] bArr3 = e9.a.f8717l;
        new String(new byte[]{bArr3[0], bArr3[1], bArr3[2], bArr3[3], bArr3[4], bArr3[5], bArr3[6]}, charset);
    }
}
