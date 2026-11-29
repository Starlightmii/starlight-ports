package androidx.view;

import androidx.core.util.a;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import n8.l;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f340b;

    public /* synthetic */ j(Object obj, int i9) {
        this.f339a = i9;
        this.f340b = obj;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        switch (this.f339a) {
            case 0:
                ((n) this.f340b).c();
                return;
            default:
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream) obj));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                return;
                            }
                            StringBuilder sb2 = (StringBuilder) this.f340b;
                            if (sb2 != null) {
                                sb2.append(line);
                                sb2.append(System.lineSeparator());
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        l.d("CommonUtil", e.getMessage());
                        return;
                    }
                } catch (Exception e3) {
                    l.d("CommonUtil", e3.getMessage());
                    return;
                }
        }
    }
}
