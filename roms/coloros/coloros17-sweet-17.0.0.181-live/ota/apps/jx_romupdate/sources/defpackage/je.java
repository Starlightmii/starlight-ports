package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class je {
    public ActionMode.Callback a;
    public Context b;
    public ArrayList c;
    public yd d;

    public final ke a(b1 b1Var) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ke keVar = (ke) arrayList.get(i);
            if (keVar != null && keVar.b == b1Var) {
                return keVar;
            }
        }
        Context context = this.b;
        ke keVar2 = new ke();
        keVar2.a = context;
        keVar2.b = b1Var;
        VarHandle.storeStoreFence();
        arrayList.add(keVar2);
        return keVar2;
    }

    public final boolean b(b1 b1Var, MenuItem menuItem) {
        return this.a.onActionItemClicked(a(b1Var), new ha(this.b, (pe) menuItem));
    }

    public final boolean c(b1 b1Var, ba baVar) {
        ActionMode.Callback callback = this.a;
        ke keVarA = a(b1Var);
        yd ydVar = this.d;
        Menu raVar = (Menu) ydVar.getOrDefault(baVar, null);
        if (raVar == null) {
            raVar = new ra(this.b, baVar);
            ydVar.put(baVar, raVar);
        }
        return callback.onCreateActionMode(keVarA, raVar);
    }
}
