package sc;

import android.content.Context;
import androidx.view.e;
import ec.g;
import java.io.File;
import java.util.Arrays;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f13059a = File.separator;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13060b = "/data/ota_package/otaenterprise";

    public static void a(File file) {
        if (!file.exists()) {
            l.d("FileManager", file.getName() + " not exist");
            return;
        }
        if (file.isFile()) {
            if (file.delete()) {
                return;
            }
            l.d("FileManager", file.getName() + " delete failed");
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (file.delete()) {
                    return;
                }
                l.d("FileManager", file.getName() + " delete failed");
                return;
            }
            for (File file2 : fileArrListFiles) {
                a(file2);
            }
            if (file.delete()) {
                return;
            }
            l.d("FileManager", file.getName() + " delete failed");
        }
    }

    public static void b(Context context) {
        l.c("FileManager", "delete old OTA File!");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f13060b);
        a(new File(e.p(sb2, f13059a, ".otapackage")));
        g.g(context, Arrays.asList(100));
    }

    public static String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f13060b);
        File file = new File(e.p(sb2, f13059a, ".otapackage"));
        if (!file.exists() && !file.mkdirs()) {
            l.d("FileManager", "download dir mkdirs failed ,file = " + file.getAbsolutePath());
        }
        return file.getAbsolutePath();
    }
}
