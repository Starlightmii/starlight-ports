package g;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import androidx.appcompat.R$style;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f5790f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f5792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f5793c;
    public Configuration d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f5794e;

    public d(Context context, int i7) {
        super(context);
        this.f5791a = i7;
    }

    public final void a(Configuration configuration) {
        if (this.f5794e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f5792b == null) {
            this.f5792b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f5792b.setTo(theme);
            }
        }
        this.f5792b.applyStyle(this.f5791a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f5794e == null) {
            Configuration configuration = this.d;
            if (configuration == null) {
                this.f5794e = super.getResources();
            } else {
                if (f5790f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f5790f = configuration2;
                }
                if (configuration.equals(f5790f)) {
                    this.f5794e = super.getResources();
                } else {
                    this.f5794e = createConfigurationContext(this.d).getResources();
                }
            }
        }
        return this.f5794e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f5793c == null) {
            this.f5793c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f5793c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f5792b;
        if (theme != null) {
            return theme;
        }
        if (this.f5791a == 0) {
            this.f5791a = R$style.Theme_AppCompat_Light;
        }
        b();
        return this.f5792b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i7) {
        if (this.f5791a != i7) {
            this.f5791a = i7;
            b();
        }
    }
}
