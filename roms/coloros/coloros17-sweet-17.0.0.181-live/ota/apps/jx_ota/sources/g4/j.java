package g4;

import android.view.View;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.google.android.gms.common.Feature;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9106b;
    public int c;
    public Object d;

    public j(j jVar, Feature[] featureArr, boolean z10, int i9) {
        this.d = jVar;
        this.f9105a = featureArr;
        boolean z11 = false;
        if (featureArr != null && z10) {
            z11 = true;
        }
        this.f9106b = z11;
        this.c = i9;
    }

    public void a(int i9) {
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f9105a;
        WeakReference weakReference = bottomSheetBehavior.R;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.c = i9;
        if (this.f9106b) {
            return;
        }
        View view = (View) bottomSheetBehavior.R.get();
        db.d dVar = (db.d) this.d;
        WeakHashMap weakHashMap = t0.f1408a;
        e0.m(view, dVar);
        this.f9106b = true;
    }

    public j(BottomSheetBehavior bottomSheetBehavior) {
        this.f9105a = bottomSheetBehavior;
        this.d = new db.d(this, 24);
    }
}
