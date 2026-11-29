package v2;

import com.bumptech.glide.manager.n;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f9794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File[] f9795c;
    public final File[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f9797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f9798g;

    public b(c cVar, String str) {
        this.f9798g = cVar;
        this.f9793a = str;
        int i7 = cVar.f9804g;
        this.f9794b = new long[i7];
        this.f9795c = new File[i7];
        this.d = new File[i7];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i10 = 0; i10 < cVar.f9804g; i10++) {
            sb.append(i10);
            File[] fileArr = this.f9795c;
            String string = sb.toString();
            File file = cVar.f9799a;
            fileArr[i10] = new File(file, string);
            sb.append(".tmp");
            this.d[i10] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.f9794b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }
}
