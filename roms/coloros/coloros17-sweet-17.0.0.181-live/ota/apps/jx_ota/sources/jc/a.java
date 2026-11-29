package jc;

import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.DownloadResult;
import com.oplus.ota.downloader.DownloadException;
import com.oplus.ota.downloader.DownloadPauseException;
import java.nio.file.Path;
import java.util.function.Predicate;
import org.apache.commons.io.IOCase;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10414b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f10413a = i9;
        this.f10414b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Object obj2 = this.f10414b;
        switch (this.f10413a) {
            case 0:
                return ((DownloadResult) obj).mCode == ((PackageListInfo) obj2).K;
            case 1:
                return ((DownloadResult) obj).mCode == ((DownloadPauseException) obj2).getCode();
            case 2:
                return ((DownloadResult) obj).mCode == ((DownloadException) obj2).getCode();
            default:
                String strA = qg.f.a((Path) obj2);
                String[] strArr = og.d.f12058a;
                return og.d.b(strA, (String) obj, IOCase.SENSITIVE);
        }
    }
}
