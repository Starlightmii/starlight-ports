package kd;

import android.os.Bundle;
import android.os.UserHandle;
import android.os.UserManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.u;
import com.android.internal.widget.LockPatternUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.ota.R;

/* JADX INFO: loaded from: classes2.dex */
public class a extends u {
    public int Y;
    public LockPatternUtils Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public FragmentActivity f10810a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public TextView f10811b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public TextView f10812c0;
    public CheckBox d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f10813e0;

    public final void a0(View view) {
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(R.id.app_bar);
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = n8.g.C0(k());
        boolean z10 = true;
        boolean z11 = i() != null && i().isInMultiWindowMode();
        boolean z12 = n().getConfiguration().orientation == 2;
        boolean zL = n8.h.L(i());
        boolean zO = n8.h.O();
        boolean zJ = n8.h.J();
        if (zO || (!zJ && zL)) {
            z10 = false;
        }
        if (z11 && z12 && z10) {
            int iE = n8.g.E(k(), 20);
            ViewGroup.LayoutParams layoutParams = imageViewC0.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height += iE;
                imageViewC0.setLayoutParams(layoutParams);
            }
        }
        appBarLayout.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
    }

    public final void b0() {
        FragmentActivity fragmentActivity = this.f10810a0;
        if (fragmentActivity != null) {
            ed.a.I(fragmentActivity, "45", "password_verify");
        }
    }

    public final void c0() {
        FragmentActivity fragmentActivity = this.f10810a0;
        if (fragmentActivity != null) {
            ed.a.I(fragmentActivity, "44", "password_verify");
        }
    }

    @Override // androidx.fragment.app.u
    public void z(Bundle bundle) {
        super.z(bundle);
        this.f10810a0 = i();
        this.Z = new LockPatternUtils(this.f10810a0);
        this.f10813e0 = this.f10810a0.getIntent().getStringExtra("install_from_type");
        this.Y = UserHandle.myUserId();
        UserManager.get(this.f10810a0);
    }
}
