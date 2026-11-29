package kotlinx.coroutines.channels;

import com.google.common.util.concurrent.d0;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements sf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11055b;

    public /* synthetic */ q(Object obj, int i9) {
        this.f11054a = i9;
        this.f11055b = obj;
    }

    @Override // sf.b
    public final Object invoke(Object obj) throws IllegalAccessException, InvocationTargetException {
        switch (this.f11054a) {
            case 0:
                kotlin.n nVar = kotlin.n.f10928a;
                ((kotlinx.coroutines.i) this.f11055b).resumeWith(Result.m48constructorimpl(nVar));
                return nVar;
            case 1:
                x0 x0Var = (x0) this.f11055b;
                if (x0Var.a()) {
                    x0Var.B(new AbortFlowException(x0Var));
                }
                return kotlin.n.f10928a;
            default:
                ((d0) this.f11055b).cancel(false);
                return kotlin.n.f10928a;
        }
    }
}
