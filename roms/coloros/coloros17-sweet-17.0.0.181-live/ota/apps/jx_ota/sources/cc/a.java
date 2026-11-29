package cc;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.customer.feedback.sdk.model.RequestData;
import com.google.gson.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f2893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f2894l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f2895m;

    @Override // a8.e
    public final void R(h hVar) {
        h hVar2 = new h();
        hVar2.k("buildID", this.f2890h);
        hVar2.k("model", this.f2891i);
        hVar2.k("product", this.f2892j);
        hVar2.k(RequestData.TYPE_BRAND, this.f2893k);
        hVar2.k("hwName", this.f2894l);
        hVar2.k("platform", this.f2895m);
        hVar.h("DevInfo", hVar2);
    }

    @Override // a8.e
    public final void r(Context context) {
        this.f2890h = Build.getRadioVersion();
        this.f2891i = Build.MODEL;
        this.f2892j = Build.PRODUCT;
        this.f2893k = Build.BRAND;
        this.f2894l = Build.HARDWARE;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        double dSqrt = Math.sqrt(Math.pow(displayMetrics.heightPixels, 2.0d) + Math.pow(displayMetrics.widthPixels, 2.0d)) / ((double) displayMetrics.densityDpi);
        int i9 = context.getResources().getConfiguration().screenLayout & 192;
        boolean z10 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1) == 1;
        if (dSqrt >= 10.0d && i9 > 3 && z10) {
            this.f2895m = "TV";
        } else if (dSqrt <= 2.5d) {
            this.f2895m = "watch";
        } else {
            this.f2895m = "phone";
        }
    }
}
