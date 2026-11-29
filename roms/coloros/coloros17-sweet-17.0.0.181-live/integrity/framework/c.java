package k;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /home/starlight/rom-work/v176/native/framework/dex/classes.dex */
public final class c {
    public final HashMap a = new HashMap();
    public final b b;

    public c(ArrayList arrayList) {
        int size = arrayList.size();
        b bVar = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b bVar2 = (b) obj;
            if (bVar == null) {
                bVar = bVar2;
            }
            this.a.put(bVar2.a, bVar2);
        }
        this.b = bVar;
    }
}
