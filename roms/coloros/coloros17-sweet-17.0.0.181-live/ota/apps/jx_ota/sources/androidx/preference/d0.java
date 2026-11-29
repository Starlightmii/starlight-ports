package androidx.preference;

import android.widget.SeekBar;
import android.widget.TextView;
import com.facebook.rebound.ui.SpringConfiguratorView;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1936b;

    public /* synthetic */ d0(Object obj, int i9) {
        this.f1935a = i9;
        this.f1936b = obj;
    }

    private final void a(SeekBar seekBar) {
    }

    private final void b(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i9, boolean z10) {
        switch (this.f1935a) {
            case 0:
                SeekBarPreference seekBarPreference = (SeekBarPreference) this.f1936b;
                if (z10 && (seekBarPreference.f1919c0 || !seekBarPreference.X)) {
                    seekBarPreference.H(seekBar);
                } else {
                    int i10 = i9 + seekBarPreference.U;
                    TextView textView = seekBarPreference.Z;
                    if (textView != null) {
                        textView.setText(String.valueOf(i10));
                    }
                }
                break;
            default:
                SpringConfiguratorView springConfiguratorView = (SpringConfiguratorView) this.f1936b;
                if (seekBar == springConfiguratorView.f4920h) {
                    double d = ((i9 * 200.0f) / 100000.0f) + 0.0f;
                    springConfiguratorView.f4925s.f11341b = d == 0.0d ? 0.0d : ((d - 30.0d) * 3.62d) + 194.0d;
                    String str = SpringConfiguratorView.f4914t.format(d);
                    springConfiguratorView.f4924r.setText("T:" + str);
                }
                if (seekBar == springConfiguratorView.f4921i) {
                    double d10 = ((i9 * 50.0f) / 100000.0f) + 0.0f;
                    springConfiguratorView.f4925s.f11340a = d10 != 0.0d ? ((d10 - 8.0d) * 3.0d) + 25.0d : 0.0d;
                    String str2 = SpringConfiguratorView.f4914t.format(d10);
                    springConfiguratorView.f4923p.setText("F:" + str2);
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.f1935a) {
            case 0:
                ((SeekBarPreference) this.f1936b).X = true;
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.f1935a) {
            case 0:
                SeekBarPreference seekBarPreference = (SeekBarPreference) this.f1936b;
                seekBarPreference.X = false;
                if (seekBar.getProgress() + seekBarPreference.U != seekBarPreference.T) {
                    seekBarPreference.H(seekBar);
                }
                break;
        }
    }
}
