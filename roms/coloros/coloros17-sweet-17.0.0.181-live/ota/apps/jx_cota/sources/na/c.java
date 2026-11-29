package na;

import java.util.Random;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7364c = new b(0);

    @Override // na.a
    public final Random a() {
        Object obj = this.f7364c.get();
        i.d(obj, "get(...)");
        return (Random) obj;
    }
}
