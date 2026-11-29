package b6;

import android.view.View;
import android.widget.AdapterView;
import com.facebook.rebound.ui.SpringConfiguratorView;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpringConfiguratorView f2629a;

    public e(SpringConfiguratorView springConfiguratorView) {
        this.f2629a = springConfiguratorView;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i7, long j) {
        SpringConfiguratorView springConfiguratorView = this.f2629a;
        a6.e eVar = (a6.e) springConfiguratorView.f4190b.get(i7);
        springConfiguratorView.f4199m = eVar;
        double d = eVar.f118b;
        int iRound = Math.round(((((float) (d == 0.0d ? 0.0d : ((d - 194.0d) / 3.62d) + 30.0d)) - 0.0f) * 100000.0f) / 200.0f);
        double d2 = eVar.f117a;
        int iRound2 = Math.round(((((float) (d2 != 0.0d ? 8.0d + ((d2 - 25.0d) / 3.0d) : 0.0d)) - 0.0f) * 100000.0f) / 50.0f);
        springConfiguratorView.f4195h.setProgress(iRound);
        springConfiguratorView.f4196i.setProgress(iRound2);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
