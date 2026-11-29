package md;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.u;
import com.oplus.ota.R;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class c extends u {
    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.enterprise_fragment_loading, viewGroup, false);
    }

    @Override // androidx.fragment.app.u
    public final void E() {
        this.J = true;
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        this.J = true;
        l.c("LoadingFragment", "onResume");
    }

    @Override // androidx.fragment.app.u
    public final String toString() {
        return "LoadingFragment{}";
    }

    @Override // androidx.fragment.app.u
    public final void w(Activity activity) {
        this.J = true;
    }
}
