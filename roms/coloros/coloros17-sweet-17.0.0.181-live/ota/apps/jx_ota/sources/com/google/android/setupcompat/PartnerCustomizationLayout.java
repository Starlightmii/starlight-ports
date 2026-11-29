package com.google.android.setupcompat;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.emoji2.text.k;
import com.google.android.setupcompat.internal.LifecycleFragment;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.internal.c;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import f8.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import okio.Segment;
import s6.b;
import s6.d;
import s6.e;

/* JADX INFO: loaded from: classes.dex */
public class PartnerCustomizationLayout extends TemplateLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Activity f5926f;

    public PartnerCustomizationLayout(Context context) {
        this(context, 0);
    }

    public static Activity k(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return k(((ContextWrapper) context).getBaseContext());
        }
        throw new IllegalArgumentException("Cannot find instance of Activity in parent tree");
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = R$id.suc_layout_content;
        }
        return super.a(i9);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public final void f(AttributeSet attributeSet, int i9) {
        boolean z10 = true;
        this.f5925e = true;
        Activity activityK = k(getContext());
        this.f5926f = activityK;
        Intent intent = activityK.getIntent();
        boolean booleanExtra = intent == null ? false : intent.getBooleanExtra("isSetupFlow", false);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucPartnerCustomizationLayout, i9, 0);
        int i10 = R$styleable.SucPartnerCustomizationLayout_sucUsePartnerResource;
        if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
            Log.e("PartnerCustomizedLayout", "Attribute sucUsePartnerResource not found in " + this.f5926f.getComponentName());
        }
        if (!booleanExtra && !typedArrayObtainStyledAttributes.getBoolean(i10, true)) {
            z10 = false;
        }
        this.f5925e = z10;
        typedArrayObtainStyledAttributes.recycle();
        if (Log.isLoggable("PartnerCustomizedLayout", 3)) {
            Log.d("PartnerCustomizedLayout", "activity=" + this.f5926f.getClass().getSimpleName() + " isSetupFlow=" + booleanExtra + " enablePartnerResourceLoading=true usePartnerResourceAttr=" + this.f5925e);
        }
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public View g(LayoutInflater layoutInflater, int i9) {
        if (i9 == 0) {
            i9 = R$layout.partner_customization_layout;
        }
        return d(layoutInflater, 0, i9);
    }

    public final void j(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucPartnerCustomizationLayout, i9, 0);
        boolean z10 = true;
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SucPartnerCustomizationLayout_sucLayoutFullscreen, true);
        typedArrayObtainStyledAttributes.recycle();
        if (z11) {
            setSystemUiVisibility(Segment.SHARE_MINIMUM);
        }
        i(d.class, new d(this, this.f5926f.getWindow(), attributeSet, i9));
        i(e.class, new e(this, this.f5926f.getWindow()));
        i(s6.a.class, new s6.a(this, attributeSet, i9));
        e eVar = (e) c(e.class);
        TemplateLayout templateLayout = eVar.f13009a;
        TypedArray typedArrayObtainStyledAttributes2 = templateLayout.getContext().obtainStyledAttributes(attributeSet, R$styleable.SucSystemNavBarMixin, i9, 0);
        int color = typedArrayObtainStyledAttributes2.getColor(R$styleable.SucSystemNavBarMixin_sucSystemNavBarBackgroundColor, 0);
        boolean z12 = eVar.c;
        Window window = eVar.f13010b;
        if (window != null) {
            if (z12) {
                Context context = templateLayout.getContext();
                color = com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_NAVIGATION_BAR_BG_COLOR);
            }
            window.setNavigationBarColor(color);
        }
        int i10 = R$styleable.SucSystemNavBarMixin_sucLightSystemNavBar;
        if (window != null) {
            z10 = (window.getDecorView().getSystemUiVisibility() & 16) == 16;
        }
        boolean zB = typedArrayObtainStyledAttributes2.getBoolean(i10, z10);
        if (window != null) {
            if (z12) {
                Context context2 = templateLayout.getContext();
                zB = com.google.android.setupcompat.partnerconfig.a.a(context2).b(context2, PartnerConfig.CONFIG_LIGHT_NAVIGATION_BAR);
            }
            if (zB) {
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 16);
            } else {
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-17));
            }
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.f5926f.getWindow().addFlags(Integer.MIN_VALUE);
        this.f5926f.getWindow().clearFlags(67108864);
        this.f5926f.getWindow().clearFlags(134217728);
        if (l()) {
            getRootView().setBackgroundColor(com.google.android.setupcompat.partnerconfig.a.a(getContext()).c(getContext(), PartnerConfig.CONFIG_LAYOUT_BACKGROUND_COLOR));
        }
    }

    public final boolean l() {
        Bundle bundle;
        return (!this.f5925e || (bundle = com.google.android.setupcompat.partnerconfig.a.a(getContext()).f5954a) == null || bundle.isEmpty()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String str;
        super.onAttachedToWindow();
        Activity activity = this.f5926f;
        int i9 = LifecycleFragment.d;
        Intent intent = activity.getIntent();
        boolean z10 = false;
        if (intent == null ? false : intent.getBooleanExtra("isSetupFlow", false)) {
            c cVarA = c.a(activity.getApplicationContext());
            String string = activity.getComponentName().toString();
            Bundle bundle = new Bundle();
            bundle.putString("screenName", activity.getComponentName().toString());
            bundle.putString("intentAction", activity.getIntent().getAction());
            cVarA.getClass();
            try {
                cVarA.c.execute(new k(cVarA, 3, string, bundle));
            } catch (RejectedExecutionException e3) {
                Log.e("SucServiceInvoker", "Screen " + string + " bind back fail.", e3);
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager != null && !fragmentManager.isDestroyed()) {
                Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("lifecycle_monitor");
                if (fragmentFindFragmentByTag == null) {
                    LifecycleFragment lifecycleFragment = new LifecycleFragment();
                    try {
                        fragmentManager.beginTransaction().add(lifecycleFragment, "lifecycle_monitor").commitNow();
                        fragmentFindFragmentByTag = lifecycleFragment;
                    } catch (IllegalStateException e10) {
                        Log.e("LifecycleFragment", "Error occurred when attach to Activity:" + activity.getComponentName(), e10);
                    }
                } else if (!(fragmentFindFragmentByTag instanceof LifecycleFragment)) {
                    Log.wtf("LifecycleFragment", activity.getClass().getSimpleName().concat(" Incorrect instance on lifecycle fragment."));
                }
            }
        }
        s6.a aVar = (s6.a) c(s6.a.class);
        boolean z11 = aVar.b() != null && aVar.b().getVisibility() == 0;
        i iVar = aVar.f13004m;
        String str2 = "Invisible";
        if (iVar.f8887b.equals("Unknown")) {
            str = z11 ? "Visible" : "Invisible";
        } else {
            str = iVar.f8887b;
        }
        iVar.f8887b = str;
        if (aVar.c() != null && aVar.c().getVisibility() == 0) {
            z10 = true;
        }
        if (!iVar.c.equals("Unknown")) {
            str2 = iVar.c;
        } else if (z10) {
            str2 = "Visible";
        }
        iVar.c = str2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Intent intent = this.f5926f.getIntent();
        boolean z10 = false;
        if (intent == null ? false : intent.getBooleanExtra("isSetupFlow", false)) {
            s6.a aVar = (s6.a) c(s6.a.class);
            boolean z11 = aVar.b() != null && aVar.b().getVisibility() == 0;
            if (aVar.c() != null && aVar.c().getVisibility() == 0) {
                z10 = true;
            }
            i iVar = aVar.f13004m;
            iVar.f8887b = i.a(iVar.f8887b, z11);
            iVar.c = i.a(iVar.c, z10);
            b bVar = aVar.f12996e;
            b bVar2 = aVar.f12997f;
            PersistableBundle persistableBundleA = bVar != null ? bVar.a("PrimaryFooterButton") : PersistableBundle.EMPTY;
            PersistableBundle persistableBundleA2 = bVar2 != null ? bVar2.a("SecondaryFooterButton") : PersistableBundle.EMPTY;
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("PrimaryButtonVisibility", iVar.f8887b);
            persistableBundle.putString("SecondaryButtonVisibility", iVar.c);
            ArrayList<PersistableBundle> arrayList = new ArrayList();
            arrayList.addAll(Arrays.asList(persistableBundle, persistableBundleA));
            Collections.addAll(arrayList, persistableBundleA2);
            PersistableBundle persistableBundle2 = new PersistableBundle();
            for (PersistableBundle persistableBundle3 : arrayList) {
                for (String str : persistableBundle3.keySet()) {
                    re.c.g("Found duplicate key [" + str + "] while attempting to merge bundles.", !persistableBundle2.containsKey(str));
                }
                persistableBundle2.putAll(persistableBundle3);
            }
            Context context = getContext();
            CustomEvent customEvent = new CustomEvent(TimeUnit.NANOSECONDS.toMillis(System.nanoTime()), MetricKey.a("SetupCompatMetrics", this.f5926f.getClass().getSimpleName()), persistableBundle2, PersistableBundle.EMPTY);
            re.c.h(context, "Context cannot be null.");
            Bundle bundle = new Bundle();
            bundle.putParcelable("CustomEvent", customEvent);
            c.a(context).b(1, bundle);
        }
    }

    public PartnerCustomizationLayout(Context context, int i9) {
        super(context);
        j(null, R$attr.sucLayoutTheme);
    }

    public PartnerCustomizationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j(attributeSet, R$attr.sucLayoutTheme);
    }

    @TargetApi(11)
    public PartnerCustomizationLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        j(attributeSet, i9);
    }
}
