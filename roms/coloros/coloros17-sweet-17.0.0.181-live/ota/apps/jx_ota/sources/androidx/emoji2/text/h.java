package androidx.emoji2.text;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.navigation.NavigationBarItemView;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.OpexUpdateActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.otaui.activity.fragment.FragmentLocalUpdate;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jd.g0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1556b;
    public final Object c;

    public /* synthetic */ h(RecyclerView recyclerView, int i9, int i10) {
        this.f1555a = i10;
        this.f1556b = i9;
        this.c = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = 0;
        switch (this.f1555a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                if (this.f1556b == 1) {
                    while (i9 < size) {
                        ((g) arrayList.get(i9)).b();
                        i9++;
                    }
                } else {
                    while (i9 < size) {
                        ((g) arrayList.get(i9)).a();
                        i9++;
                    }
                }
                break;
            case 1:
                ((androidx.viewpager2.widget.n) this.c).smoothScrollToPosition(this.f1556b);
                break;
            case 2:
                ((RecyclerView) this.c).smoothScrollToPosition(this.f1556b);
                break;
            case 3:
                ((MaterialCalendar) this.c).f5482g0.smoothScrollToPosition(this.f1556b);
                break;
            case 4:
                int[] iArr = NavigationBarItemView.I;
                ((NavigationBarItemView) this.c).f(this.f1556b);
                break;
            case 5:
                ((com.google.android.material.slider.b) this.c).f5699g.sendEventForVirtualView(this.f1556b, 4);
                break;
            case 6:
                ((g4.n) this.c).i(this.f1556b);
                break;
            case 7:
                boolean zC = ic.f.f9938f.c("is_local_update", false);
                dc.a.q("isLocalUpdate:", "EntryActivity", zC);
                if (!zC) {
                    FragmentBusy fragmentBusy = ((EntryActivity) this.c).J;
                    if (fragmentBusy != null) {
                        fragmentBusy.y(this.f1556b);
                    }
                } else {
                    FragmentLocalUpdate fragmentLocalUpdate = ((EntryActivity) this.c).M;
                    if (fragmentLocalUpdate != null) {
                        fragmentLocalUpdate.y(this.f1556b);
                        EntryActivity entryActivity = (EntryActivity) this.c;
                        entryActivity.getClass();
                        if (ic.f.f9938f.c("is_local_update", false)) {
                            entryActivity.invalidateOptionsMenu();
                        }
                    }
                }
                break;
            case 8:
                int i10 = OpexUpdateActivity.V;
                OpexUpdateActivity opexUpdateActivity = (OpexUpdateActivity) this.c;
                opexUpdateActivity.getClass();
                opexUpdateActivity.N.setText(n8.h.w(this.f1556b));
                opexUpdateActivity.L.setVisibility(8);
                opexUpdateActivity.O.setVisibility(8);
                opexUpdateActivity.M.setVisibility(8);
                opexUpdateActivity.P.setVisibility(8);
                opexUpdateActivity.K.setVisibility(0);
                opexUpdateActivity.h(false);
                View viewFindViewById = opexUpdateActivity.findViewById(R.id.scroll_view_error);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                View viewFindViewById2 = opexUpdateActivity.findViewById(R.id.scroll_content_container);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
                View viewFindViewById3 = opexUpdateActivity.findViewById(R.id.fragment_place);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(8);
                }
                break;
            case 9:
                Iterator it = ((EnterpriseDownloadActivity) this.c).S.iterator();
                while (it.hasNext()) {
                    ((g0) it.next()).y(this.f1556b);
                }
                break;
            default:
                t.a aVar = (t.a) ((sc.c) this.c).f13066a;
                if (aVar != null) {
                    aVar.e(this.f1556b);
                }
                break;
        }
    }

    public /* synthetic */ h(Object obj, int i9, int i10) {
        this.f1555a = i10;
        this.c = obj;
        this.f1556b = i9;
    }

    public h(List list, int i9, Throwable th) {
        this.f1555a = 0;
        v6.a.h(list, "initCallbacks cannot be null");
        this.c = new ArrayList(list);
        this.f1556b = i9;
    }

    public h(com.google.android.material.slider.b bVar) {
        this.f1555a = 5;
        this.c = bVar;
        this.f1556b = -1;
    }
}
