package androidx.activity.result;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.a f264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f265c;

    public d(g gVar, String str, b.a aVar) {
        this.f265c = gVar;
        this.f263a = str;
        this.f264b = aVar;
    }

    public final void a(Object obj) {
        g gVar = this.f265c;
        HashMap map = gVar.f272c;
        String str = this.f263a;
        Integer num = (Integer) map.get(str);
        b.a aVar = this.f264b;
        if (num != null) {
            gVar.f273e.add(str);
            try {
                gVar.b(num.intValue(), aVar, obj);
                return;
            } catch (Exception e10) {
                gVar.f273e.remove(str);
                throw e10;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }

    public final void b() {
        this.f265c.f(this.f263a);
    }
}
