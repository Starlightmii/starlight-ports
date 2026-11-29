package md;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.u;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.R;
import hg.k;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class b extends u {
    public Activity Y = null;
    public View Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public View f11622a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public EffectiveAnimationView f11623b0 = null;

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l.c("IdleFragment", "onCreateView");
        View viewInflate = layoutInflater.inflate(R.layout.enterprise_fragment_idle, viewGroup, false);
        this.Z = viewInflate;
        this.f11622a0 = viewInflate.findViewById(R.id.all_info);
        this.f11623b0 = (EffectiveAnimationView) this.Z.findViewById(R.id.animation_view);
        this.Z.findViewById(R.id.static_bg);
        return this.Z;
    }

    @Override // androidx.fragment.app.u
    public final void E() {
        this.J = true;
        l.c("IdleFragment", "onDetach");
        this.Y = null;
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        this.J = true;
        l.c("IdleFragment", "onResume");
        ((TextView) this.Z.findViewById(R.id.noupdate_info)).setTypeface(Typeface.create("sans-serif-medium", 0));
        if ((this.Y.getResources().getConfiguration().uiMode & 48) == 32) {
            this.f11623b0.setAnimation(R.raw.new_version_black);
        } else {
            this.f11623b0.setAnimation(R.raw.new_version);
        }
        this.f11623b0.d();
        k.J(this.f11622a0, this.Y);
    }

    @Override // androidx.fragment.app.u
    public final String toString() {
        return "FragmentIdle{}";
    }

    @Override // androidx.fragment.app.u
    public final void w(Activity activity) {
        this.J = true;
        this.Y = activity;
    }
}
