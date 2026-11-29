package d3;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i implements x2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f5379c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f5381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f5382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5383h;

    public i(URL url) {
        m mVar = j.f5384a;
        s3.g.c(url, "Argument must not be null");
        this.f5379c = url;
        this.d = null;
        s3.g.c(mVar, "Argument must not be null");
        this.f5378b = mVar;
    }

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        if (this.f5382g == null) {
            this.f5382g = c().getBytes(x2.f.f10408a);
        }
        messageDigest.update(this.f5382g);
    }

    public final String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.f5379c;
        s3.g.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f5381f == null) {
            if (TextUtils.isEmpty(this.f5380e)) {
                String string = this.d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f5379c;
                    s3.g.c(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f5380e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f5381f = new URL(this.f5380e);
        }
        return this.f5381f;
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return c().equals(iVar.c()) && this.f5378b.equals(iVar.f5378b);
    }

    @Override // x2.f
    public final int hashCode() {
        if (this.f5383h == 0) {
            int iHashCode = c().hashCode();
            this.f5383h = iHashCode;
            this.f5383h = this.f5378b.f5387b.hashCode() + (iHashCode * 31);
        }
        return this.f5383h;
    }

    public final String toString() {
        return c();
    }

    public i(String str) {
        m mVar = j.f5384a;
        this.f5379c = null;
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
            s3.g.c(mVar, "Argument must not be null");
            this.f5378b = mVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
