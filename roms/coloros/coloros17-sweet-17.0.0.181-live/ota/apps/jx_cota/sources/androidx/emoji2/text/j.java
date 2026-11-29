package androidx.emoji2.text;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.e0;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.anim.EffectiveAnimationView;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import r8.m0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1394c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i7) {
        this.f1392a = i7;
        this.f1393b = obj;
        this.f1394c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zHasMessages;
        Object objA;
        switch (this.f1392a) {
            case 0:
                l lVar = (l) this.f1393b;
                com.bumptech.glide.c cVar = (com.bumptech.glide.c) this.f1394c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                lVar.getClass();
                try {
                    r rVarA = androidx.appcompat.app.b.a(lVar.f1397a);
                    if (rVarA == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    q qVar = (q) ((h) rVarA.f1381b);
                    synchronized (qVar.d) {
                        qVar.f1407f = threadPoolExecutor;
                        break;
                    }
                    ((h) rVarA.f1381b).a(new k(cVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    cVar.n(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                ((COUIToolbar) this.f1393b).lambda$scheduleEditModeButtonGroupSequence$4((Runnable) this.f1394c, (Runnable) this.d);
                return;
            case 2:
                t8.a aVar = (t8.a) this.f1394c;
                String str = (String) this.d;
                e2.b bVar = (e2.b) this.f1393b;
                bVar.getClass();
                try {
                    m2.b bVar2 = new m2.b();
                    int iJ = aVar.J(bVar2);
                    if (Thread.currentThread().isInterrupted()) {
                        t2.b.a("CryptoCore", "checkBizCert current thread is interrupted while upgrading " + str + " certificate.");
                    } else if (iJ == 200) {
                        bVar.f5556i.c(str).a(bVar2);
                    }
                    return;
                } catch (k2.a | k2.c | JSONException e10) {
                    t2.b.b("CryptoCore", "checkBizCert download " + str + " certificate error. " + e10);
                    return;
                }
            case 3:
                q8.b bVar3 = (q8.b) this.f1393b;
                String str2 = (String) this.f1394c;
                j2.g gVar = (j2.g) this.d;
                r8.y yVar = (r8.y) bVar3.f8473b;
                synchronized (yVar.f8691b) {
                    try {
                        if (((ConcurrentHashMap) yVar.f8692c).containsKey(str2 + gVar.f6453a)) {
                            if (((ConcurrentHashMap) yVar.f8692c).get(str2 + gVar.f6453a) == gVar) {
                                ((ConcurrentHashMap) yVar.f8692c).remove(str2 + gVar.f6453a);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 4:
                COUIButton.a((COUIButton) this.f1393b, (CharSequence) this.f1394c, (TextView.BufferType) this.d);
                return;
            case 5:
                m0 m0Var = (m0) this.f1393b;
                Context context = (Context) this.f1394c;
                e0 e0Var = (e0) this.d;
                m0Var.getClass();
                String str3 = (String) e0Var.d;
                String str4 = (String) e0Var.f717f;
                String str5 = (String) e0Var.f718g;
                String str6 = str3 + str4 + str5;
                n9.a aVar2 = (n9.a) ((ArrayMap) m0Var.f8581b).get(str6);
                if (aVar2 == null) {
                    n9.a aVar3 = new n9.a(str3, str4, str5);
                    aVar3.d++;
                    ((ArrayMap) m0Var.f8581b).put(str6, aVar3);
                } else {
                    aVar2.d++;
                }
                int i7 = m0Var.f8580a + 1;
                m0Var.f8580a = i7;
                if (i7 >= 100) {
                    m0Var.b(context);
                    return;
                }
                if (i7 == 1) {
                    int i10 = n9.g.d;
                    n9.g gVar2 = n9.f.f7359a;
                    synchronized (gVar2) {
                        Handler handler = gVar2.f7362c;
                        zHasMessages = handler != null ? handler.hasMessages(1) : gVar2.f7361b.get(1) != null;
                    }
                    if (zHasMessages) {
                        return;
                    }
                    androidx.appcompat.app.t tVar = new androidx.appcompat.app.t(13, m0Var, context);
                    synchronized (gVar2) {
                        Handler handler2 = gVar2.f7362c;
                        if (handler2 != null) {
                            handler2.postDelayed(tVar, 300000L);
                        } else {
                            gVar2.f7361b.put(1, new n9.e(tVar));
                        }
                    }
                    return;
                }
                return;
            case 6:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f1394c;
                w7.o oVar = (w7.o) this.d;
                ka.i.e(oVar, "this$0");
                ((EffectiveAnimationView) this.f1393b).setBackground(bitmapDrawable);
                pa.d.b(oVar.f10188o, "setIconBackground success");
                return;
            default:
                Integer num = (Integer) this.f1394c;
                View view = (View) this.d;
                w7.o oVar2 = (w7.o) this.f1393b;
                ka.i.e(oVar2, "this$0");
                try {
                    float fIntValue = oVar2.f10196w / num.intValue();
                    oVar2.f10195v = fIntValue;
                    pa.d.b(oVar2.f10188o, "initProgress, total: " + num + ", screenWidth: " + oVar2.f10196w + ", progressWidth: " + fIntValue);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.width = (int) oVar2.f10195v;
                    view.setLayoutParams(layoutParams);
                    objA = Boolean.valueOf(view.post(new androidx.appcompat.app.t(17, oVar2, view)));
                    break;
                } catch (Throwable th3) {
                    objA = ra.i.a(th3);
                }
                Throwable thA = w9.h.a(objA);
                if (thA != null) {
                    okio.a.p("initProgress, translation progress got an exception: ", thA.getMessage(), oVar2.f10188o);
                    return;
                }
                return;
        }
    }
}
