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
    public static Configuration f8973f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f8975b;
    public LayoutInflater c;
    public Configuration d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f8976e;

    public d(Context context, int i9) {
        super(context);
        this.f8974a = i9;
    }

    public final void a(Configuration configuration) {
        if (this.f8976e != null) {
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
        if (this.f8975b == null) {
            this.f8975b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f8975b.setTo(theme);
            }
        }
        this.f8975b.applyStyle(this.f8974a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f8976e == null) {
            Configuration configuration = this.d;
            if (configuration == null) {
                this.f8976e = super.getResources();
            } else {
                if (f8973f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f8973f = configuration2;
                }
                if (configuration.equals(f8973f)) {
                    this.f8976e = super.getResources();
                } else {
                    this.f8976e = c.a(this, this.d).getResources();
                }
            }
        }
        return this.f8976e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.c == null) {
            this.c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f8975b;
        if (theme != null) {
            return theme;
        }
        if (this.f8974a == 0) {
            this.f8974a = R$style.Theme_AppCompat_Light;
        }
        b();
        return this.f8975b;
    }

    public final int getThemeResId() {
        return this.f8974a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i9) {
        if (this.f8974a != i9) {
            this.f8974a = i9;
            b();
        }
    }
}
