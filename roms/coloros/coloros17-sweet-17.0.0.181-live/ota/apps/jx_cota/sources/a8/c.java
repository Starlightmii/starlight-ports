package a8;

import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import com.oplus.cota.main.activity.DownloadActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f136c;

    public /* synthetic */ c(int i7, int i10, Object obj) {
        this.f134a = i10;
        this.f136c = obj;
        this.f135b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f136c;
        switch (this.f134a) {
            case 0:
                ((CompanyDownloadActivity) ((d) obj).f141b).B.setProgress(this.f135b);
                break;
            case 1:
                ((DownloadActivity) ((d) obj).f141b).B.setProgress(this.f135b);
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i7 = 0;
                if (this.f135b == 1) {
                    while (i7 < size) {
                        ((androidx.emoji2.text.g) arrayList.get(i7)).b();
                        i7++;
                    }
                } else {
                    while (i7 < size) {
                        ((androidx.emoji2.text.g) arrayList.get(i7)).a();
                        i7++;
                    }
                }
                break;
            case 3:
                ((androidx.viewpager2.widget.o) obj).smoothScrollToPosition(this.f135b);
                break;
            case 4:
                ((RecyclerView) obj).smoothScrollToPosition(this.f135b);
                break;
            case 5:
                int[] iArr = NavigationBarItemView.C;
                ((NavigationBarItemView) obj).f(this.f135b);
                break;
            case 6:
                ((com.google.android.material.slider.d) obj).f4682g.p(this.f135b, 4);
                break;
            case 7:
                z.a aVar = (z.a) ((com.coui.appcompat.progressbar.q) obj).f3684b;
                if (aVar != null) {
                    aVar.e(this.f135b);
                }
                break;
            default:
                ((Window) obj).getDecorView().setSystemUiVisibility(this.f135b);
                break;
        }
    }

    public /* synthetic */ c(RecyclerView recyclerView, int i7, int i10) {
        this.f134a = i10;
        this.f135b = i7;
        this.f136c = recyclerView;
    }

    public c(List list, int i7, Throwable th) {
        this.f134a = 2;
        x1.d.f(list, "initCallbacks cannot be null");
        this.f136c = new ArrayList(list);
        this.f135b = i7;
    }

    public c(com.google.android.material.slider.d dVar) {
        this.f134a = 6;
        this.f136c = dVar;
        this.f135b = -1;
    }
}
