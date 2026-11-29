package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$style;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a4;
import androidx.appcompat.widget.k2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.runtime.R$id;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements m {
    public f0 C;

    public AppCompatActivity() {
        ((androidx.appcompat.widget.b0) this.f313e.d).e("androidx:appcompat", new k(this));
        f0(new l(this));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        f0 f0Var = (f0) j0();
        f0Var.t();
        ((ViewGroup) f0Var.E.findViewById(R.id.content)).addView(view, layoutParams);
        f0Var.f441p.a(f0Var.f438j.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x0138  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:84:0x0156  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:90:0x0169  */
    /* JADX WARN: Code duplicated, block: B:93:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x0179  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        g.d dVar;
        float f3;
        float f10;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        f0 f0Var = (f0) j0();
        f0Var.S = true;
        int i49 = f0Var.W;
        if (i49 == -100) {
            i49 = q.f494b;
        }
        int iZ = f0Var.z(i49, context);
        if (q.c(context) && q.c(context) && !q.d) {
            q.f493a.execute(new n(context, 0));
        }
        Configuration configuration3 = null;
        if (f0.f427o0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(f0.q(context, iZ, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof g.d) {
                    ((g.d) context).a(f0.q(context, iZ, null, false));
                } else if (f0.f426n0) {
                    Configuration configuration4 = new Configuration();
                    configuration4.uiMode = -1;
                    configuration4.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f3 = configuration.fontScale;
                            f10 = configuration2.fontScale;
                            if (f3 != f10) {
                                configuration3.fontScale = f10;
                            }
                            i9 = configuration.mcc;
                            i10 = configuration2.mcc;
                            if (i9 != i10) {
                                configuration3.mcc = i10;
                            }
                            i11 = configuration.mnc;
                            i12 = configuration2.mnc;
                            if (i11 != i12) {
                                configuration3.mnc = i12;
                            }
                            u.a(configuration, configuration2, configuration3);
                            i13 = configuration.touchscreen;
                            i14 = configuration2.touchscreen;
                            if (i13 != i14) {
                                configuration3.touchscreen = i14;
                            }
                            i15 = configuration.keyboard;
                            i16 = configuration2.keyboard;
                            if (i15 != i16) {
                                configuration3.keyboard = i16;
                            }
                            i17 = configuration.keyboardHidden;
                            i18 = configuration2.keyboardHidden;
                            if (i17 != i18) {
                                configuration3.keyboardHidden = i18;
                            }
                            i19 = configuration.navigation;
                            i20 = configuration2.navigation;
                            if (i19 != i20) {
                                configuration3.navigation = i20;
                            }
                            i21 = configuration.navigationHidden;
                            i22 = configuration2.navigationHidden;
                            if (i21 != i22) {
                                configuration3.navigationHidden = i22;
                            }
                            i23 = configuration.orientation;
                            i24 = configuration2.orientation;
                            if (i23 != i24) {
                                configuration3.orientation = i24;
                            }
                            i25 = configuration.screenLayout & 15;
                            i26 = configuration2.screenLayout & 15;
                            if (i25 != i26) {
                                configuration3.screenLayout |= i26;
                            }
                            i27 = configuration.screenLayout & 192;
                            i28 = configuration2.screenLayout & 192;
                            if (i27 != i28) {
                                configuration3.screenLayout |= i28;
                            }
                            i29 = configuration.screenLayout & 48;
                            i30 = configuration2.screenLayout & 48;
                            if (i29 != i30) {
                                configuration3.screenLayout |= i30;
                            }
                            i31 = configuration.screenLayout & 768;
                            i32 = configuration2.screenLayout & 768;
                            if (i31 != i32) {
                                configuration3.screenLayout |= i32;
                            }
                            i33 = configuration.colorMode & 3;
                            i34 = configuration2.colorMode & 3;
                            if (i33 != i34) {
                                configuration3.colorMode |= i34;
                            }
                            i35 = configuration.colorMode & 12;
                            i36 = configuration2.colorMode & 12;
                            if (i35 != i36) {
                                configuration3.colorMode |= i36;
                            }
                            i37 = configuration.uiMode & 15;
                            i38 = configuration2.uiMode & 15;
                            if (i37 != i38) {
                                configuration3.uiMode |= i38;
                            }
                            i39 = configuration.uiMode & 48;
                            i40 = configuration2.uiMode & 48;
                            if (i39 != i40) {
                                configuration3.uiMode |= i40;
                            }
                            i41 = configuration.screenWidthDp;
                            i42 = configuration2.screenWidthDp;
                            if (i41 != i42) {
                                configuration3.screenWidthDp = i42;
                            }
                            i43 = configuration.screenHeightDp;
                            i44 = configuration2.screenHeightDp;
                            if (i43 != i44) {
                                configuration3.screenHeightDp = i44;
                            }
                            i45 = configuration.smallestScreenWidthDp;
                            i46 = configuration2.smallestScreenWidthDp;
                            if (i45 != i46) {
                                configuration3.smallestScreenWidthDp = i46;
                            }
                            i47 = configuration.densityDpi;
                            i48 = configuration2.densityDpi;
                            if (i47 != i48) {
                                configuration3.densityDpi = i48;
                            }
                        }
                    }
                    Configuration configurationQ = f0.q(context, iZ, configuration3, true);
                    dVar = new g.d(context, R$style.Theme_AppCompat_Empty);
                    dVar.a(configurationQ);
                    if (context.getTheme() != null) {
                        t.l.a(dVar.getTheme());
                    }
                    context = dVar;
                }
            }
        } else if (context instanceof g.d) {
            try {
                ((g.d) context).a(f0.q(context, iZ, null, false));
            } catch (IllegalStateException unused2) {
                if (f0.f426n0) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f3 = configuration.fontScale;
                            f10 = configuration2.fontScale;
                            if (f3 != f10) {
                                configuration3.fontScale = f10;
                            }
                            i9 = configuration.mcc;
                            i10 = configuration2.mcc;
                            if (i9 != i10) {
                                configuration3.mcc = i10;
                            }
                            i11 = configuration.mnc;
                            i12 = configuration2.mnc;
                            if (i11 != i12) {
                                configuration3.mnc = i12;
                            }
                            u.a(configuration, configuration2, configuration3);
                            i13 = configuration.touchscreen;
                            i14 = configuration2.touchscreen;
                            if (i13 != i14) {
                                configuration3.touchscreen = i14;
                            }
                            i15 = configuration.keyboard;
                            i16 = configuration2.keyboard;
                            if (i15 != i16) {
                                configuration3.keyboard = i16;
                            }
                            i17 = configuration.keyboardHidden;
                            i18 = configuration2.keyboardHidden;
                            if (i17 != i18) {
                                configuration3.keyboardHidden = i18;
                            }
                            i19 = configuration.navigation;
                            i20 = configuration2.navigation;
                            if (i19 != i20) {
                                configuration3.navigation = i20;
                            }
                            i21 = configuration.navigationHidden;
                            i22 = configuration2.navigationHidden;
                            if (i21 != i22) {
                                configuration3.navigationHidden = i22;
                            }
                            i23 = configuration.orientation;
                            i24 = configuration2.orientation;
                            if (i23 != i24) {
                                configuration3.orientation = i24;
                            }
                            i25 = configuration.screenLayout & 15;
                            i26 = configuration2.screenLayout & 15;
                            if (i25 != i26) {
                                configuration3.screenLayout |= i26;
                            }
                            i27 = configuration.screenLayout & 192;
                            i28 = configuration2.screenLayout & 192;
                            if (i27 != i28) {
                                configuration3.screenLayout |= i28;
                            }
                            i29 = configuration.screenLayout & 48;
                            i30 = configuration2.screenLayout & 48;
                            if (i29 != i30) {
                                configuration3.screenLayout |= i30;
                            }
                            i31 = configuration.screenLayout & 768;
                            i32 = configuration2.screenLayout & 768;
                            if (i31 != i32) {
                                configuration3.screenLayout |= i32;
                            }
                            i33 = configuration.colorMode & 3;
                            i34 = configuration2.colorMode & 3;
                            if (i33 != i34) {
                                configuration3.colorMode |= i34;
                            }
                            i35 = configuration.colorMode & 12;
                            i36 = configuration2.colorMode & 12;
                            if (i35 != i36) {
                                configuration3.colorMode |= i36;
                            }
                            i37 = configuration.uiMode & 15;
                            i38 = configuration2.uiMode & 15;
                            if (i37 != i38) {
                                configuration3.uiMode |= i38;
                            }
                            i39 = configuration.uiMode & 48;
                            i40 = configuration2.uiMode & 48;
                            if (i39 != i40) {
                                configuration3.uiMode |= i40;
                            }
                            i41 = configuration.screenWidthDp;
                            i42 = configuration2.screenWidthDp;
                            if (i41 != i42) {
                                configuration3.screenWidthDp = i42;
                            }
                            i43 = configuration.screenHeightDp;
                            i44 = configuration2.screenHeightDp;
                            if (i43 != i44) {
                                configuration3.screenHeightDp = i44;
                            }
                            i45 = configuration.smallestScreenWidthDp;
                            i46 = configuration2.smallestScreenWidthDp;
                            if (i45 != i46) {
                                configuration3.smallestScreenWidthDp = i46;
                            }
                            i47 = configuration.densityDpi;
                            i48 = configuration2.densityDpi;
                            if (i47 != i48) {
                                configuration3.densityDpi = i48;
                            }
                        }
                    }
                    Configuration configurationQ2 = f0.q(context, iZ, configuration3, true);
                    dVar = new g.d(context, R$style.Theme_AppCompat_Empty);
                    dVar.a(configurationQ2);
                    try {
                        if (context.getTheme() != null) {
                            t.l.a(dVar.getTheme());
                        }
                    } catch (NullPointerException unused3) {
                    }
                    context = dVar;
                }
            }
        } else if (f0.f426n0) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (!configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f3 = configuration.fontScale;
                    f10 = configuration2.fontScale;
                    if (f3 != f10) {
                        configuration3.fontScale = f10;
                    }
                    i9 = configuration.mcc;
                    i10 = configuration2.mcc;
                    if (i9 != i10) {
                        configuration3.mcc = i10;
                    }
                    i11 = configuration.mnc;
                    i12 = configuration2.mnc;
                    if (i11 != i12) {
                        configuration3.mnc = i12;
                    }
                    u.a(configuration, configuration2, configuration3);
                    i13 = configuration.touchscreen;
                    i14 = configuration2.touchscreen;
                    if (i13 != i14) {
                        configuration3.touchscreen = i14;
                    }
                    i15 = configuration.keyboard;
                    i16 = configuration2.keyboard;
                    if (i15 != i16) {
                        configuration3.keyboard = i16;
                    }
                    i17 = configuration.keyboardHidden;
                    i18 = configuration2.keyboardHidden;
                    if (i17 != i18) {
                        configuration3.keyboardHidden = i18;
                    }
                    i19 = configuration.navigation;
                    i20 = configuration2.navigation;
                    if (i19 != i20) {
                        configuration3.navigation = i20;
                    }
                    i21 = configuration.navigationHidden;
                    i22 = configuration2.navigationHidden;
                    if (i21 != i22) {
                        configuration3.navigationHidden = i22;
                    }
                    i23 = configuration.orientation;
                    i24 = configuration2.orientation;
                    if (i23 != i24) {
                        configuration3.orientation = i24;
                    }
                    i25 = configuration.screenLayout & 15;
                    i26 = configuration2.screenLayout & 15;
                    if (i25 != i26) {
                        configuration3.screenLayout |= i26;
                    }
                    i27 = configuration.screenLayout & 192;
                    i28 = configuration2.screenLayout & 192;
                    if (i27 != i28) {
                        configuration3.screenLayout |= i28;
                    }
                    i29 = configuration.screenLayout & 48;
                    i30 = configuration2.screenLayout & 48;
                    if (i29 != i30) {
                        configuration3.screenLayout |= i30;
                    }
                    i31 = configuration.screenLayout & 768;
                    i32 = configuration2.screenLayout & 768;
                    if (i31 != i32) {
                        configuration3.screenLayout |= i32;
                    }
                    i33 = configuration.colorMode & 3;
                    i34 = configuration2.colorMode & 3;
                    if (i33 != i34) {
                        configuration3.colorMode |= i34;
                    }
                    i35 = configuration.colorMode & 12;
                    i36 = configuration2.colorMode & 12;
                    if (i35 != i36) {
                        configuration3.colorMode |= i36;
                    }
                    i37 = configuration.uiMode & 15;
                    i38 = configuration2.uiMode & 15;
                    if (i37 != i38) {
                        configuration3.uiMode |= i38;
                    }
                    i39 = configuration.uiMode & 48;
                    i40 = configuration2.uiMode & 48;
                    if (i39 != i40) {
                        configuration3.uiMode |= i40;
                    }
                    i41 = configuration.screenWidthDp;
                    i42 = configuration2.screenWidthDp;
                    if (i41 != i42) {
                        configuration3.screenWidthDp = i42;
                    }
                    i43 = configuration.screenHeightDp;
                    i44 = configuration2.screenHeightDp;
                    if (i43 != i44) {
                        configuration3.screenHeightDp = i44;
                    }
                    i45 = configuration.smallestScreenWidthDp;
                    i46 = configuration2.smallestScreenWidthDp;
                    if (i45 != i46) {
                        configuration3.smallestScreenWidthDp = i46;
                    }
                    i47 = configuration.densityDpi;
                    i48 = configuration2.densityDpi;
                    if (i47 != i48) {
                        configuration3.densityDpi = i48;
                    }
                }
            }
            Configuration configurationQ3 = f0.q(context, iZ, configuration3, true);
            dVar = new g.d(context, R$style.Theme_AppCompat_Empty);
            dVar.a(configurationQ3);
            if (context.getTheme() != null) {
                t.l.a(dVar.getTheme());
            }
            context = dVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        o9.e eVarK0 = k0();
        if (getWindow().hasFeature(0)) {
            if (eVarK0 == null || !eVarK0.j()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        o9.e eVarK0 = k0();
        if (keyCode == 82 && eVarK0 != null && eVarK0.J(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i9) {
        f0 f0Var = (f0) j0();
        f0Var.t();
        return f0Var.f438j.findViewById(i9);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        f0 f0Var = (f0) j0();
        if (f0Var.f444t == null) {
            f0Var.x();
            o9.e eVar = f0Var.f443s;
            f0Var.f444t = new g.i(eVar != null ? eVar.v() : f0Var.f436i);
        }
        return f0Var.f444t;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i9 = a4.f695a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        j0().b();
    }

    public final q j0() {
        if (this.C == null) {
            m0 m0Var = q.f493a;
            this.C = new f0(this, null, this, this);
        }
        return this.C;
    }

    public final o9.e k0() {
        f0 f0Var = (f0) j0();
        f0Var.x();
        return f0Var.f443s;
    }

    public final void l0() {
        getWindow().getDecorView().setTag(R$id.view_tree_lifecycle_owner, this);
        getWindow().getDecorView().setTag(androidx.lifecycle.viewmodel.R$id.view_tree_view_model_store_owner, this);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.j.g(decorView, "<this>");
        decorView.setTag(androidx.p001savedstate.R$id.view_tree_saved_state_registry_owner, this);
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.j.g(decorView2, "<this>");
        decorView2.setTag(androidx.view.R$id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    public final void m0(Toolbar toolbar) {
        f0 f0Var = (f0) j0();
        if (f0Var.f434h instanceof Activity) {
            f0Var.x();
            o9.e eVar = f0Var.f443s;
            if (eVar instanceof v0) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            f0Var.f444t = null;
            if (eVar != null) {
                eVar.H();
            }
            f0Var.f443s = null;
            if (toolbar != null) {
                Object obj = f0Var.f434h;
                q0 q0Var = new q0(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : f0Var.f445u, f0Var.f441p);
                f0Var.f443s = q0Var;
                f0Var.f441p.f535b = q0Var.f500p;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                f0Var.f441p.f535b = null;
            }
            f0Var.b();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f0 f0Var = (f0) j0();
        if (f0Var.J && f0Var.D) {
            f0Var.x();
            o9.e eVar = f0Var.f443s;
            if (eVar != null) {
                eVar.G();
            }
        }
        androidx.appcompat.widget.d0 d0VarA = androidx.appcompat.widget.d0.a();
        Context context = f0Var.f436i;
        synchronized (d0VarA) {
            k2 k2Var = d0VarA.f726a;
            synchronized (k2Var) {
                k.e eVar2 = (k.e) k2Var.f802b.get(context);
                if (eVar2 != null) {
                    eVar2.b();
                }
            }
        }
        f0Var.V = new Configuration(f0Var.f436i.getResources().getConfiguration());
        f0Var.l(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j0().e();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        Intent intentD;
        if (super.onMenuItemSelected(i9, menuItem)) {
            return true;
        }
        o9.e eVarK0 = k0();
        if (menuItem.getItemId() == 16908332 && eVarK0 != null && (eVarK0.r() & 4) != 0 && (intentD = u4.d.D(this)) != null) {
            if (!q.g.c(this, intentD)) {
                q.g.b(this, intentD);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentD2 = u4.d.D(this);
            if (intentD2 == null) {
                intentD2 = u4.d.D(this);
            }
            if (intentD2 != null) {
                ComponentName component = intentD2.getComponent();
                if (component == null) {
                    component = intentD2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent intentE = u4.d.E(this, component);
                    while (intentE != null) {
                        arrayList.add(size, intentE);
                        intentE = u4.d.E(this, intentE.getComponent());
                    }
                    arrayList.add(intentD2);
                } catch (PackageManager.NameNotFoundException e3) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e3);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            r.a.a(this, intentArr, null);
            try {
                q.a.a(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((f0) j0()).t();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        f0 f0Var = (f0) j0();
        f0Var.x();
        o9.e eVar = f0Var.f443s;
        if (eVar != null) {
            eVar.f0(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ((f0) j0()).l(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        f0 f0Var = (f0) j0();
        f0Var.x();
        o9.e eVar = f0Var.f443s;
        if (eVar != null) {
            eVar.f0(false);
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i9) {
        super.onTitleChanged(charSequence, i9);
        j0().k(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        o9.e eVarK0 = k0();
        if (getWindow().hasFeature(0)) {
            if (eVarK0 == null || !eVarK0.K()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void setContentView(int i9) {
        l0();
        j0().h(i9);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i9) {
        super.setTheme(i9);
        ((f0) j0()).X = i9;
    }

    @Override // androidx.core.app.ComponentActivity
    public final void y() {
        j0().b();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        l0();
        j0().i(view);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        j0().j(view, layoutParams);
    }
}
