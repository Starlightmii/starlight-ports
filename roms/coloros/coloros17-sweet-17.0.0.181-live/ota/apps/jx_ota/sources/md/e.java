package md;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.u;
import com.coui.appcompat.button.COUIButton;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.R;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class e extends u {
    public TextView Y = null;
    public COUIButton Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Activity f11626a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public EnterpriseDownloadActivity f11627b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public View f11628c0 = null;
    public int d0 = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f11629e0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public EffectiveAnimationView f11630f0;

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_nowifi, viewGroup, false);
        this.f11628c0 = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.u
    public final void C() {
        this.J = true;
    }

    @Override // androidx.fragment.app.u
    public final void E() {
        this.J = true;
        this.f11626a0 = null;
        this.f11627b0 = null;
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        this.J = true;
        l.c("NoWifiFragment", "onResume");
        this.f11627b0.getClass();
    }

    @Override // androidx.fragment.app.u
    public final void M(View view, Bundle bundle) {
        this.f11630f0 = (EffectiveAnimationView) view.findViewById(R.id.img);
        view.findViewById(R.id.ll_show).setOnClickListener(new d(this, 0));
        this.Y = (TextView) view.findViewById(R.id.info_nowifi);
        Bundle bundle2 = this.f1758f;
        if (bundle2 != null) {
            this.d0 = bundle2.getInt("showStringId", 0);
            this.f11629e0 = bundle2.getBoolean("need_login", false);
        }
        int i9 = this.d0;
        if (i9 != 0) {
            this.Y.setText(i9);
        }
        COUIButton cOUIButton = (COUIButton) this.f11628c0.findViewById(R.id.register);
        this.Z = cOUIButton;
        cOUIButton.setOnClickListener(new d(this, 1));
        if (this.f11629e0) {
            this.Z.setVisibility(0);
        } else {
            this.Z.setVisibility(8);
        }
        if (this.f11630f0 != null) {
            if (g.W0(this.f11626a0)) {
                l.c("NoWifiFragment", " isDarkMode : " + g.W0(this.f11626a0) + " , set imageView alpha");
                this.f11630f0.setAnimation(R.raw.no_connection_dark);
            } else {
                this.f11630f0.setAnimation(R.raw.no_connection);
            }
            this.f11630f0.d();
        }
    }

    @Override // androidx.fragment.app.u
    public final String toString() {
        return "FragmentNoWifi{}";
    }

    @Override // androidx.fragment.app.u
    public final void w(Activity activity) {
        this.J = true;
        this.f11626a0 = activity;
        this.f11627b0 = (EnterpriseDownloadActivity) activity;
    }
}
