package com.coui.appcompat.poplist;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3967b;
    public final Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3968e;

    public d(Context context, View view) {
        this.f3966a = 0;
        this.f3967b = true;
        m mVar = new m(context);
        this.c = mVar;
        if (view != null) {
            mVar.f4050k = view;
        }
        this.f3968e = (InputMethodManager) context.getSystemService("input_method");
    }

    public void a(int i9, String str) {
        f(str, String.valueOf(i9));
    }

    public void b(Object obj, String str) {
        com.google.common.reflect.w wVar = new com.google.common.reflect.w(3);
        ((com.google.common.reflect.w) this.f3968e).d = wVar;
        this.f3968e = wVar;
        wVar.f6708b = obj;
        wVar.c = str;
    }

    public void c(String str, double d) {
        f(str, String.valueOf(d));
    }

    public void d(String str, long j2) {
        f(str, String.valueOf(j2));
    }

    public void e(String str, boolean z10) {
        f(str, String.valueOf(z10));
    }

    public void f(String str, String str2) {
        com.google.common.base.t tVar = new com.google.common.base.t(3);
        ((com.google.common.reflect.w) this.f3968e).d = tVar;
        this.f3968e = tVar;
        tVar.f6708b = str2;
        tVar.c = str;
    }

    public String toString() {
        switch (this.f3966a) {
            case 1:
                boolean z10 = this.f3967b;
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.c);
                sb2.append('{');
                String str = "";
                for (com.google.common.reflect.w wVar = (com.google.common.reflect.w) ((com.google.common.reflect.w) this.d).d; wVar != null; wVar = (com.google.common.reflect.w) wVar.d) {
                    Object obj = wVar.f6708b;
                    if ((wVar instanceof com.google.common.base.t) || obj != null || !z10) {
                        sb2.append(str);
                        String str2 = (String) wVar.c;
                        if (str2 != null) {
                            sb2.append(str2);
                            sb2.append('=');
                        }
                        if (obj == null || !obj.getClass().isArray()) {
                            sb2.append(obj);
                        } else {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        }
                        str = ", ";
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public d(String str) {
        this.f3966a = 1;
        com.google.common.reflect.w wVar = new com.google.common.reflect.w(3);
        this.d = wVar;
        this.f3968e = wVar;
        this.f3967b = false;
        this.c = str;
    }
}
