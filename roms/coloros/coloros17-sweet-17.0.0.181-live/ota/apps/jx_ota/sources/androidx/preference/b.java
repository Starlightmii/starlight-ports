package androidx.preference;

import android.view.View;
import android.widget.AdapterView;
import com.facebook.rebound.ui.SpringConfiguratorView;

/* JADX INFO: loaded from: classes.dex */
public final class b implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1929b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f1928a = i9;
        this.f1929b = obj;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i9, long j2) {
        switch (this.f1928a) {
            case 0:
                if (i9 >= 0) {
                    DropDownPreference dropDownPreference = (DropDownPreference) this.f1929b;
                    String string = dropDownPreference.f1872a0[i9].toString();
                    if (!string.equals(dropDownPreference.f1873b0) && dropDownPreference.f(string)) {
                        dropDownPreference.I(string);
                        break;
                    }
                }
                break;
            default:
                SpringConfiguratorView springConfiguratorView = (SpringConfiguratorView) this.f1929b;
                l3.c cVar = (l3.c) springConfiguratorView.f4916b.get(i9);
                springConfiguratorView.f4925s = cVar;
                double d = cVar.f11341b;
                int iRound = Math.round(((((float) (d == 0.0d ? 0.0d : ((d - 194.0d) / 3.62d) + 30.0d)) - 0.0f) * 100000.0f) / 200.0f);
                double d10 = cVar.f11340a;
                int iRound2 = Math.round(((((float) (d10 != 0.0d ? 8.0d + ((d10 - 25.0d) / 3.0d) : 0.0d)) - 0.0f) * 100000.0f) / 50.0f);
                springConfiguratorView.f4920h.setProgress(iRound);
                springConfiguratorView.f4921i.setProgress(iRound2);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i9 = this.f1928a;
    }
}
