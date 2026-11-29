package jc;

import android.R;
import android.content.Context;
import androidx.core.view.t0;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.DownloadResult;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements n3.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ExecutorService f10447e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10449b;
    public Object c;
    public Object d;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f10448a = obj;
        this.f10449b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0044: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:13:0x0044 */
    public static ArrayList c() throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        File file = new File(d());
        BufferedReader bufferedReader3 = null;
        if (!file.exists()) {
            l.d("StreamingMetadata", "MetadataFile filePath not exists " + d());
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            arrayList.add(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e3) {
                                l.d("StreamingMetadata", "BufferedReader close IOException: " + e3.getMessage());
                            }
                        }
                    } catch (IOException e10) {
                        e = e10;
                        l.d("StreamingMetadata", "getMetadataContent IOException: " + e.getMessage());
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e11) {
                                l.d("StreamingMetadata", "BufferedReader close IOException: " + e11.getMessage());
                            }
                        }
                        return null;
                    }
                }
                bufferedReader.close();
                l.c("StreamingMetadata", "metadata content: " + arrayList);
                return arrayList;
            } catch (Throwable th) {
                th = th;
                bufferedReader3 = bufferedReader2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e12) {
                        l.d("StreamingMetadata", "BufferedReader close IOException: " + e12.getMessage());
                    }
                }
                throw th;
            }
        } catch (IOException e13) {
            e = e13;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader3 != null) {
                bufferedReader3.close();
            }
            throw th;
        }
    }

    public static String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(hd.e.g());
        return androidx.view.e.p(sb2, File.separator, "streamingMetadata");
    }

    public synchronized void a(DownloadResult downloadResult) {
        if (((DownloadResult) this.f10449b) != DownloadResult.NONE) {
            return;
        }
        this.f10449b = downloadResult;
        h hVar = (h) this.f10448a;
        if (hVar != null) {
            synchronized (h.class) {
                try {
                    if (hVar.f10445a.get()) {
                        l.c("MetadataDownloadTask", "receive cancel but already cancel or metadataDownloadTask end");
                    } else {
                        hVar.f10445a.set(true);
                        h.d = downloadResult;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public DownloadResult b(boolean z10) {
        dc.a.q("downloadMetadata sync: ", "StreamingMetadata", z10);
        try {
            synchronized (i.class) {
                try {
                    ExecutorService executorService = f10447e;
                    if (executorService == null || executorService.isShutdown()) {
                        f10447e = Executors.newSingleThreadExecutor();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z10) {
                f10447e.execute(new h((Context) this.d, (PackageListInfo) this.c));
                return DownloadResult.NONE;
            }
            synchronized (this) {
                try {
                    DownloadResult downloadResult = (DownloadResult) this.f10449b;
                    if (downloadResult != DownloadResult.NONE) {
                        return downloadResult;
                    }
                    h hVar = new h((Context) this.d, (PackageListInfo) this.c);
                    this.f10448a = hVar;
                    return (DownloadResult) f10447e.submit((Callable) hVar).get();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e3) {
            l.i("StreamingMetadata", "downloadMetadata Exception: " + e3.getMessage());
            return DownloadResult.FAILED;
        }
    }

    public void e() {
        int itemCount;
        ViewPager2 viewPager2 = (ViewPager2) this.d;
        int i9 = R.id.accessibilityActionPageLeft;
        t0.g(viewPager2, R.id.accessibilityActionPageLeft);
        t0.h(viewPager2, R.id.accessibilityActionPageRight);
        t0.e(viewPager2, 0);
        t0.h(viewPager2, R.id.accessibilityActionPageUp);
        t0.e(viewPager2, 0);
        t0.h(viewPager2, R.id.accessibilityActionPageDown);
        t0.e(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.x) {
            return;
        }
        int orientation = viewPager2.getOrientation();
        j8.c cVar = (j8.c) this.f10449b;
        j8.b bVar = (j8.b) this.f10448a;
        if (orientation != 0) {
            if (viewPager2.d < itemCount - 1) {
                t0.i(viewPager2, new a0.c(R.id.accessibilityActionPageDown), bVar);
            }
            if (viewPager2.d > 0) {
                t0.i(viewPager2, new a0.c(R.id.accessibilityActionPageUp), cVar);
                return;
            }
            return;
        }
        boolean z10 = viewPager2.f2375g.E() == 1;
        int i10 = z10 ? 16908360 : 16908361;
        if (z10) {
            i9 = 16908361;
        }
        if (viewPager2.d < itemCount - 1) {
            t0.i(viewPager2, new a0.c(i10), bVar);
        }
        if (viewPager2.d > 0) {
            t0.i(viewPager2, new a0.c(i9), cVar);
        }
    }

    public i(Context context, PackageListInfo packageListInfo) {
        this.f10449b = DownloadResult.NONE;
        this.c = packageListInfo;
        this.d = context;
    }
}
