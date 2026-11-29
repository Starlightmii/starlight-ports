package z0;

import android.os.Bundle;
import androidx.appcompat.app.n;
import androidx.lifecycle.j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f10884c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f10885e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.f f10882a = new i.f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10886f = true;

    public final Bundle a(String str) {
        if (!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f10884c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f10884c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f10884c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f10884c = null;
        return bundle2;
    }

    public final c b() {
        String str;
        c cVar;
        Iterator it = this.f10882a.iterator();
        do {
            i.b bVar = (i.b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            i.d(entry, "components");
            str = (String) entry.getKey();
            cVar = (c) entry.getValue();
        } while (!i.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return cVar;
    }

    public final void c(String str, c cVar) {
        Object obj;
        i.e(cVar, "provider");
        i.f fVar = this.f10882a;
        i.c cVarA = fVar.a(str);
        if (cVarA != null) {
            obj = cVarA.f6288b;
        } else {
            i.c cVar2 = new i.c(str, cVar);
            fVar.d++;
            i.c cVar3 = fVar.f6294b;
            if (cVar3 == null) {
                fVar.f6293a = cVar2;
                fVar.f6294b = cVar2;
            } else {
                cVar3.f6289c = cVar2;
                cVar2.d = cVar3;
                fVar.f6294b = cVar2;
            }
            obj = null;
        }
        if (((c) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        if (!this.f10886f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        n nVar = this.f10885e;
        if (nVar == null) {
            nVar = new n(this);
        }
        this.f10885e = nVar;
        try {
            j.class.getDeclaredConstructor(null);
            n nVar2 = this.f10885e;
            if (nVar2 != null) {
                ((LinkedHashSet) nVar2.f403b).add(j.class.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + j.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
