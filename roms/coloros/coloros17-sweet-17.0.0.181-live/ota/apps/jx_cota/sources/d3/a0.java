package d3;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5355b;

    public /* synthetic */ a0(s sVar, int i7) {
        this.f5354a = i7;
        this.f5355b = sVar;
    }

    @Override // d3.s
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        switch (this.f5354a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        Uri uriFromFile;
        switch (this.f5354a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile == null) {
                    return null;
                }
                s sVar = this.f5355b;
                if (sVar.a(uriFromFile)) {
                    return sVar.b(uriFromFile, i7, i10, iVar);
                }
                return null;
            default:
                return this.f5355b.b(new i((URL) obj), i7, i10, iVar);
        }
    }
}
