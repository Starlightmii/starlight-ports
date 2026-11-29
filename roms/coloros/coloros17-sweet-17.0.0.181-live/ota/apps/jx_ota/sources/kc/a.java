package kc;

import android.content.Context;
import android.database.Cursor;
import androidx.appcompat.app.i;
import com.google.common.reflect.w;
import com.oplus.ota.downloader.DownloadBusyException;
import com.oplus.ota.downloader.DownloadException;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mc.e;
import ta.d;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f10792g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile a f10793h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f10794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10795b;
    public i c;
    public ExecutorService d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f10797f;

    public a(Context context, i iVar) {
        this.c = iVar;
        if (context != null) {
            this.f10797f = context.getApplicationContext();
        }
        w wVar = new w(context, this.c);
        this.f10794a = wVar;
        this.d = Executors.newFixedThreadPool(this.c.f476a);
        this.f10795b = new d(wVar);
    }

    public static mc.d a(b bVar) {
        return new mc.d(bVar.f10799b, bVar.f10801f, bVar.c, bVar.d, bVar.f10800e, bVar.f10802g, 0, System.currentTimeMillis(), bVar.f10803h, 0L, 0, bVar.f10808m, 0, 0, 0L, bVar.f10809n);
    }

    public final boolean b() {
        boolean z10 = false;
        if (Math.abs(System.currentTimeMillis() - this.f10796e) <= 100) {
            s4.a.h("DownloadManager", "pause less than 500ms, return");
            return false;
        }
        this.f10796e = System.currentTimeMillis();
        for (mc.d dVar : f10792g) {
            if (dVar != null && 20 != dVar.f11588a && 25 != dVar.f11588a) {
                dVar.f11588a = 15;
                z10 = true;
            }
        }
        return z10;
    }

    public final void c(b bVar) {
        mc.d dVarA;
        boolean zMkdirs;
        File parentFile;
        String str = bVar.f10799b;
        nc.a aVar = (nc.a) this.f10794a.d;
        aVar.getClass();
        try {
            Cursor cursorQuery = aVar.getReadableDatabase().query("download_info", nc.a.f11907a, "_id=?", new String[]{str}, null, null, "createTime desc");
            try {
                if (cursorQuery.moveToNext()) {
                    dVarA = nc.a.b(cursorQuery);
                    dVarA.f11605t = aVar.a(dVarA.f11592g);
                    cursorQuery.close();
                } else {
                    cursorQuery.close();
                    dVarA = null;
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            s4.a.k("DatabaseHelper", "find downloadInfo failed: " + e3.toString());
        }
        if (dVarA == null) {
            dVarA = a(bVar);
        } else if (dVarA.f11598m == 0) {
            dVarA = a(bVar);
            s4.a.h("DownloadManager", "download progress is 0, use new download.");
        }
        dVarA.f11604s = bVar.f10807l;
        dVarA.f11599n = bVar.f10804i;
        dVarA.f11600o = bVar.f10805j;
        dVarA.f11601p = bVar.f10806k;
        synchronized (this) {
            ArrayList arrayList = f10792g;
            if (arrayList.size() >= 1) {
                throw new DownloadBusyException("now has a task in downloading, too busy");
            }
            arrayList.add(dVarA);
        }
        e eVar = new e(this.f10797f, dVarA, this.d, this.f10795b, this.c, this);
        this.f10796e = 0L;
        dVarA.f11588a = 5;
        this.f10795b.n(dVarA);
        File file = new File(eVar.f11611a.f11589b);
        if (file.exists() || ((parentFile = file.getParentFile()) != null && parentFile.exists())) {
            zMkdirs = true;
        } else if (parentFile == null) {
            s4.a.k("DownloadTask", "parentFile is null");
            zMkdirs = false;
        } else {
            zMkdirs = parentFile.mkdirs();
            s4.a.h("DownloadTask", "create file: " + zMkdirs);
        }
        if (!zMkdirs) {
            eVar.f11611a.f11588a = 20;
            eVar.f11611a.f11602q = new DownloadException(1, "file cannot create.");
            eVar.c(eVar.f11611a);
            return;
        }
        mc.d dVar = eVar.f11611a;
        if (dVar.f11598m <= 0) {
            eVar.f11612b.submit(new aa.b(dVar, eVar, eVar.f11615g, eVar.f11613e, 6));
            return;
        }
        if (new File(eVar.f11611a.f11593h).exists()) {
            s4.a.h("DownloadTask", "hasDownloadPiecesRight  ");
            mc.d dVar2 = eVar.f11611a;
            int i9 = dVar2.f11595j;
            int size = dVar2.f11605t.size();
            if (i9 == size) {
                eVar.h();
                return;
            }
            eVar.f11611a.f11588a = 20;
            eVar.f11611a.f11602q = new DownloadException(10, androidx.view.e.g(size, "downloadPiece size error. size:", i9, " downloadPieces:"));
            eVar.c(eVar.f11611a);
            return;
        }
        boolean zExists = new File(eVar.f11611a.f11589b).exists();
        mc.d dVar3 = eVar.f11611a;
        boolean z10 = dVar3.f11598m == dVar3.f11597l;
        if (zExists && z10) {
            s4.a.h("DownloadTask", "downloadSuccess, not need to download again, check md5 and callback");
            eVar.a();
        } else {
            dVar3.f11588a = 20;
            eVar.f11611a.f11602q = new DownloadException(1, "file has been deleted.");
            eVar.c(eVar.f11611a);
        }
    }
}
