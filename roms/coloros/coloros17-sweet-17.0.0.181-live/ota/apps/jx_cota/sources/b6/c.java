package b6;

import android.widget.SeekBar;
import com.facebook.rebound.ui.SpringConfiguratorView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpringConfiguratorView f2625a;

    public c(SpringConfiguratorView springConfiguratorView) {
        this.f2625a = springConfiguratorView;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i7, boolean z10) {
        SpringConfiguratorView springConfiguratorView = this.f2625a;
        if (seekBar == springConfiguratorView.f4195h) {
            double d = ((i7 * 200.0f) / 100000.0f) + 0.0f;
            springConfiguratorView.f4199m.f118b = d == 0.0d ? 0.0d : ((d - 30.0d) * 3.62d) + 194.0d;
            String str = SpringConfiguratorView.f4188n.format(d);
            springConfiguratorView.f4198l.setText("T:" + str);
        }
        if (seekBar == springConfiguratorView.f4196i) {
            double d2 = ((i7 * 50.0f) / 100000.0f) + 0.0f;
            springConfiguratorView.f4199m.f117a = d2 != 0.0d ? ((d2 - 8.0d) * 3.0d) + 25.0d : 0.0d;
            String str2 = SpringConfiguratorView.f4188n.format(d2);
            springConfiguratorView.f4197k.setText("F:" + str2);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
