package org.apache.commons.compress.harmony.archive.internal.nls;

import java.io.Serializable;
import java.security.PrivilegedAction;
import java.util.Locale;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f7645c;

    public /* synthetic */ a(String str, Serializable serializable, int i7) {
        this.f7643a = i7;
        this.f7644b = str;
        this.f7645c = serializable;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f7643a) {
            case 0:
                return Messages.lambda$setLocale$1(this.f7644b, (Locale) this.f7645c, null);
            default:
                return Pack200.lambda$newInstance$0(this.f7644b, (String) this.f7645c);
        }
    }
}
