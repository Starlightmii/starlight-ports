package androidx.appcompat.app;

import android.R;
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
import androidx.appcompat.R$bool;
import androidx.appcompat.R$style;
import androidx.appcompat.widget.j2;
import androidx.appcompat.widget.w3;
import androidx.appcompat.widget.y3;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.R$id;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements p {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public l0 f279y;

    public AppCompatActivity() {
        this.f206e.f10888b.c("androidx:appcompat", new n(this));
        p(new o(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        u();
        l0 l0Var = (l0) s();
        l0Var.s();
        ((ViewGroup) l0Var.f398y.findViewById(R.id.content)).addView(view, layoutParams);
        l0Var.f384k.a(l0Var.j.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:73:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x0134  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x015d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x018b  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        g.d dVar;
        float f2;
        float f10;
        int i7;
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
        l0 l0Var = (l0) s();
        l0Var.M = true;
        int i49 = l0Var.Q;
        if (i49 == -100) {
            i49 = w.f428b;
        }
        int iY = l0Var.y(context, i49);
        if (w.b(context) && w.b(context) && !w.d) {
            w.f427a.execute(new q(context, 0));
        }
        Configuration configuration3 = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(l0.p(context, iY, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof g.d) {
                    try {
                        ((g.d) context).a(l0.p(context, iY, null, false));
                    } catch (IllegalStateException unused2) {
                        if (l0.f377h0) {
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
                                    f2 = configuration.fontScale;
                                    f10 = configuration2.fontScale;
                                    if (f2 != f10) {
                                        configuration3.fontScale = f10;
                                    }
                                    i7 = configuration.mcc;
                                    i10 = configuration2.mcc;
                                    if (i7 != i10) {
                                        configuration3.mcc = i10;
                                    }
                                    i11 = configuration.mnc;
                                    i12 = configuration2.mnc;
                                    if (i11 != i12) {
                                        configuration3.mnc = i12;
                                    }
                                    b0.a(configuration, configuration2, configuration3);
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
                            Configuration configurationP = l0.p(context, iY, configuration3, true);
                            dVar = new g.d(context, R$style.Theme_AppCompat_Empty);
                            dVar.a(configurationP);
                            try {
                                if (context.getTheme() != null) {
                                    z.m.a(dVar.getTheme());
                                }
                            } catch (NullPointerException unused3) {
                            }
                            context = dVar;
                        }
                    }
                } else if (l0.f377h0) {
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
                            f2 = configuration.fontScale;
                            f10 = configuration2.fontScale;
                            if (f2 != f10) {
                                configuration3.fontScale = f10;
                            }
                            i7 = configuration.mcc;
                            i10 = configuration2.mcc;
                            if (i7 != i10) {
                                configuration3.mcc = i10;
                            }
                            i11 = configuration.mnc;
                            i12 = configuration2.mnc;
                            if (i11 != i12) {
                                configuration3.mnc = i12;
                            }
                            b0.a(configuration, configuration2, configuration3);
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
                    Configuration configurationP2 = l0.p(context, iY, configuration3, true);
                    dVar = new g.d(context, R$style.Theme_AppCompat_Empty);
                    dVar.a(configurationP2);
                    if (context.getTheme() != null) {
                        z.m.a(dVar.getTheme());
                    }
                    context = dVar;
                }
            }
        } else if (context instanceof g.d) {
            ((g.d) context).a(l0.p(context, iY, null, false));
        } else if (l0.f377h0) {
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
                    f2 = configuration.fontScale;
                    f10 = configuration2.fontScale;
                    if (f2 != f10) {
                        configuration3.fontScale = f10;
                    }
                    i7 = configuration.mcc;
                    i10 = configuration2.mcc;
                    if (i7 != i10) {
                        configuration3.mcc = i10;
                    }
                    i11 = configuration.mnc;
                    i12 = configuration2.mnc;
                    if (i11 != i12) {
                        configuration3.mnc = i12;
                    }
                    b0.a(configuration, configuration2, configuration3);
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
            Configuration configurationP3 = l0.p(context, iY, configuration3, true);
            dVar = new g.d(context, R$style.Theme_AppCompat_Empty);
            dVar.a(configurationP3);
            if (context.getTheme() != null) {
                z.m.a(dVar.getTheme());
            }
            context = dVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        t();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        t();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i7) {
        l0 l0Var = (l0) s();
        l0Var.s();
        return l0Var.j.findViewById(i7);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        l0 l0Var = (l0) s();
        if (l0Var.f387n == null) {
            l0Var.w();
            w0 w0Var = l0Var.f386m;
            l0Var.f387n = new g.i(w0Var != null ? w0Var.b() : l0Var.f383i);
        }
        return l0Var.f387n;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i7 = y3.f899a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        l0 l0Var = (l0) s();
        if (l0Var.f386m != null) {
            l0Var.w();
            l0Var.f386m.getClass();
            l0Var.x(0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l0 l0Var = (l0) s();
        if (l0Var.D && l0Var.f397x) {
            l0Var.w();
            w0 w0Var = l0Var.f386m;
            if (w0Var != null) {
                w0Var.d(androidx.emoji2.text.l.b(w0Var.f434a).f1397a.getResources().getBoolean(R$bool.abc_action_bar_embed_tabs));
            }
        }
        androidx.appcompat.widget.f0 f0VarA = androidx.appcompat.widget.f0.a();
        Context context = l0Var.f383i;
        synchronized (f0VarA) {
            j2 j2Var = f0VarA.f737a;
            synchronized (j2Var) {
                l.e eVar = (l.e) j2Var.f768b.get(context);
                if (eVar != null) {
                    eVar.a();
                }
            }
        }
        l0Var.P = new Configuration(l0Var.f383i.getResources().getConfiguration());
        l0Var.k(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        s().d();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        Intent intentA;
        if (!super.onMenuItemSelected(i7, menuItem)) {
            c cVarT = t();
            if (menuItem.getItemId() != 16908332 || cVarT == null || (((w3) ((w0) cVarT).f437e).f883b & 4) == 0 || (intentA = w.d.a(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(intentA)) {
                navigateUpTo(intentA);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentA2 = w.d.a(this);
            if (intentA2 == null) {
                intentA2 = w.d.a(this);
            }
            if (intentA2 != null) {
                ComponentName component = intentA2.getComponent();
                if (component == null) {
                    component = intentA2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent intentB = w.d.b(this, component);
                    while (intentB != null) {
                        arrayList.add(size, intentB);
                        intentB = w.d.b(this, intentB.getComponent());
                    }
                    arrayList.add(intentA2);
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e10);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((l0) s()).s();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        l0 l0Var = (l0) s();
        l0Var.w();
        w0 w0Var = l0Var.f386m;
        if (w0Var != null) {
            w0Var.f452u = true;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ((l0) s()).k(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        l0 l0Var = (l0) s();
        l0Var.w();
        w0 w0Var = l0Var.f386m;
        if (w0Var != null) {
            w0Var.f452u = false;
            g.j jVar = w0Var.f451t;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    @Override // androidx.appcompat.app.p
    public final void onSupportActionModeFinished(g.b bVar) {
    }

    @Override // androidx.appcompat.app.p
    public final void onSupportActionModeStarted(g.b bVar) {
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i7) {
        super.onTitleChanged(charSequence, i7);
        s().j(charSequence);
    }

    @Override // androidx.appcompat.app.p
    public final g.b onWindowStartingSupportActionMode(g.a aVar) {
        return null;
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        t();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final w s() {
        if (this.f279y == null) {
            u uVar = w.f427a;
            this.f279y = new l0(this, null, this, this);
        }
        return this.f279y;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i7) {
        u();
        s().g(i7);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i7) {
        super.setTheme(i7);
        ((l0) s()).R = i7;
    }

    public final c t() {
        l0 l0Var = (l0) s();
        l0Var.w();
        return l0Var.f386m;
    }

    public final void u() {
        androidx.lifecycle.p0.f(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        ka.i.e(decorView, "<this>");
        decorView.setTag(R$id.view_tree_view_model_store_owner, this);
        com.bumptech.glide.d.u(getWindow().getDecorView(), this);
        x1.j.m(getWindow().getDecorView(), this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        u();
        s().h(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        u();
        s().i(view, layoutParams);
    }
}
