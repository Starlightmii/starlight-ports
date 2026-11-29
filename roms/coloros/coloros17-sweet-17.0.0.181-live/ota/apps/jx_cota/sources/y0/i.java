package y0;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m.h f10735a = new m.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f10736b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static x6.a f10737c = null;

    public static x6.a a() {
        x6.a aVar = new x6.a();
        f10737c = aVar;
        m.h hVar = f10735a;
        hVar.getClass();
        if (m.g.f7089f.l(hVar, null, aVar)) {
            m.g.b(hVar);
        }
        return f10737c;
    }

    public static void b(Context context) {
        h hVarA;
        int i7;
        if (f10737c != null) {
            return;
        }
        synchronized (f10736b) {
            try {
                if (f10737c != null) {
                    return;
                }
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                int i10 = 0;
                boolean z10 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z11 = file2.exists() && length2 > 0;
                try {
                    long j = g.a(context.getApplicationContext().getPackageManager(), context).lastUpdateTime;
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            hVarA = h.a(file3);
                        } catch (IOException unused) {
                            a();
                            return;
                        }
                    } else {
                        hVarA = null;
                    }
                    if (hVarA != null && hVarA.f10734c == j && (i7 = hVarA.f10733b) != 2) {
                        i10 = i7;
                    } else if (z10) {
                        i10 = 1;
                    } else if (z11) {
                        i10 = 2;
                    }
                    if (hVarA != null && hVarA.f10733b == 2 && i10 == 1 && length < hVarA.d) {
                        i10 = 3;
                    }
                    h hVar = new h(1, i10, j, length2);
                    if (hVarA == null || !hVarA.equals(hVar)) {
                        try {
                            hVar.b(file3);
                        } catch (IOException unused2) {
                        }
                    }
                    a();
                } catch (PackageManager.NameNotFoundException unused3) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
