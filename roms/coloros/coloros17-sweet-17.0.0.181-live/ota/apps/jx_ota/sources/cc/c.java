package cc;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.gson.h;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f2910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f2911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f2912m;

    public static String X() {
        Object objInvoke;
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            Field declaredField = defaultAdapter.getClass().getDeclaredField("mService");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(defaultAdapter);
            return (obj == null || (objInvoke = obj.getClass().getMethod("getAddress", null).invoke(obj, null)) == null || !(objInvoke instanceof String)) ? "02:00:00:00:00:00" : (String) objInvoke;
        } catch (Exception e3) {
            a.a.q(e3.toString());
            return "ERR";
        }
    }

    @Override // a8.e
    public final void R(h hVar) {
        h hVar2 = new h();
        hVar2.k("screenSize", this.f2907h);
        hVar2.j("screenDpi", Integer.valueOf(this.f2908i));
        hVar2.k("cpuID", this.f2909j);
        hVar2.k("cpuType", this.f2910k);
        hVar2.k("btName", this.f2911l);
        hVar2.k("btMac", this.f2912m);
        hVar.h("HardInfo", hVar2);
    }

    @Override // a8.e
    public final void r(Context context) throws Throwable {
        HashMap mapW;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f2907h = displayMetrics.widthPixels + "," + displayMetrics.heightPixels;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        this.f2908i = displayMetrics2 != null ? displayMetrics2.densityDpi : 0;
        try {
            mapW = v6.a.W(new FileInputStream(UCDeviceInfoUtil.PROC_CPU_INFO));
        } catch (IOException e3) {
            a.a.q(e3.toString());
            mapW = null;
        }
        this.f2909j = mapW != null ? ((String) mapW.get("Features")) + "," + ((String) mapW.get("Processor")) + "," + ((String) mapW.get("CPU architecture")) + "," + ((String) mapW.get("Hardware")) + "," + ((String) mapW.get("Serial")) : "";
        String[] strArr = Build.SUPPORTED_ABIS;
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            sb2.append(str);
            sb2.append(",");
        }
        sb2.delete(sb2.length() - 1, sb2.length());
        this.f2910k = sb2.toString();
        if (context.getPackageManager().checkPermission("android.permission.BLUETOOTH", context.getPackageName()) != 0) {
            this.f2911l = "NOP";
            return;
        }
        try {
            this.f2911l = BluetoothAdapter.getDefaultAdapter().getName();
            this.f2912m = X();
        } catch (Exception e10) {
            a.a.q(e10.toString());
            this.f2911l = "ERR";
        }
    }
}
