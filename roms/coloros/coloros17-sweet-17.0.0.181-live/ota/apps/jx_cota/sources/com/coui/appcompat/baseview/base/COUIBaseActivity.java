package com.coui.appcompat.baseview.base;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.c;
import androidx.appcompat.app.w0;
import androidx.appcompat.widget.w3;
import com.coui.appcompat.baseview.base.COUIBaseActivity;
import java.util.ArrayList;
import ka.i;
import r8.y;
import s5.b;
import t8.a;
import x1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class COUIBaseActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public a f2995z;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a aVar = new a(this);
        this.f2995z = aVar;
        Window window = getWindow();
        window.setDecorFitsSystemWindows(false);
        window.setNavigationBarContrastEnforced(false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 3;
        window.setAttributes(attributes);
        window.getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: f4.c
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                COUIBaseActivity cOUIBaseActivity = this.f5671a;
                i.e(view, "<anonymous parameter 0>");
                i.e(windowInsets, "insets");
                int i7 = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
                int i10 = Settings.Secure.getInt(cOUIBaseActivity.getContentResolver(), "hide_navigationbar_enable", 0);
                if (i10 == 2 || i10 == 3) {
                    i7 = 0;
                }
                cOUIBaseActivity.findViewById(R.id.content).setPadding(0, 0, 0, i7);
                return windowInsets;
            }
        });
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        Window window2 = getWindow();
        window.getDecorView();
        y yVar = new y(window2);
        boolean zV = d.v(this);
        Window window3 = (Window) yVar.f8692c;
        WindowInsetsController windowInsetsController = (WindowInsetsController) yVar.f8691b;
        if (zV) {
            if (window3 != null) {
                View decorView = window3.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        } else {
            if (window3 != null) {
                View decorView2 = window3.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        }
        c cVarT = t();
        if (cVarT != null) {
            w0 w0Var = (w0) cVarT;
            w3 w3Var = (w3) w0Var.f437e;
            int i7 = w3Var.f883b;
            w0Var.f440h = true;
            w3Var.a((i7 & (-5)) | 4);
        }
        String str = b.f8968b;
        s5.a.f8967a.a(this);
        int i10 = f4.b.f5668a;
        Context applicationContext = getApplicationContext();
        i.d(applicationContext, "getApplicationContext(...)");
        f4.b.d = applicationContext;
        int i11 = Settings.Global.getInt(applicationContext.getContentResolver(), "oplus_system_folding_mode", -1);
        f4.b.f5668a = i11;
        if (i11 != -1) {
            setRequestedOrientation(v());
            e4.a aVar2 = new e4.a(this);
            aVar.d = aVar2;
            if (f4.b.f5669b == null) {
                f4.a aVar3 = new f4.a(new Handler(Looper.getMainLooper()), 0);
                Context context = f4.b.d;
                if (context == null) {
                    i.h("appContext");
                    throw null;
                }
                context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, aVar3);
                f4.b.f5669b = aVar3;
            }
            f4.b.f5670c.add(aVar2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.f2995z;
        if (aVar == null) {
            i.h("activityDelegate");
            throw null;
        }
        if (f4.b.f5668a != -1) {
            e4.a aVar2 = (e4.a) aVar.d;
            if (aVar2 == null) {
                i.h("observer");
                throw null;
            }
            ArrayList arrayList = f4.b.f5670c;
            arrayList.remove(aVar2);
            if (arrayList.isEmpty()) {
                f4.a aVar3 = f4.b.f5669b;
                if (aVar3 != null) {
                    Context context = f4.b.d;
                    if (context == null) {
                        i.h("appContext");
                        throw null;
                    }
                    context.getContentResolver().unregisterContentObserver(aVar3);
                }
                f4.b.f5669b = null;
            }
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        i.e(menuItem, "item");
        a aVar = this.f2995z;
        if (aVar == null) {
            i.h("activityDelegate");
            throw null;
        }
        if (menuItem.getItemId() == 16908332) {
            ((COUIBaseActivity) aVar.f9424b).finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        i.e(strArr, "permissions");
        i.e(iArr, "grantResults");
        super.onRequestPermissionsResult(i7, strArr, iArr);
        a aVar = this.f2995z;
        if (aVar == null) {
            i.h("activityDelegate");
            throw null;
        }
        COUIBaseActivity cOUIBaseActivity = (COUIBaseActivity) aVar.f9424b;
        if (i7 == 1000 && iArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (iArr[i10] == 0) {
                    arrayList.add(strArr[i10]);
                } else {
                    arrayList2.add(strArr[i10]);
                }
            }
            cOUIBaseActivity.getClass();
        }
        ArrayList arrayList3 = (ArrayList) aVar.f9425c;
        cOUIBaseActivity.getClass();
        i.e(arrayList3, "permissionRationaleList");
    }

    public abstract int v();
}
