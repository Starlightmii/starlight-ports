package kotlin.coroutines;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u00012\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$¨\u0006&"}, d2 = {"Lkotlin/coroutines/CombinedContext;", "Lkotlin/coroutines/i;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "left", "Lkotlin/coroutines/g;", "element", "<init>", "(Lkotlin/coroutines/i;Lkotlin/coroutines/g;)V", "", "writeReplace", "()Ljava/lang/Object;", "E", "Lkotlin/coroutines/h;", "key", "get", "(Lkotlin/coroutines/h;)Lkotlin/coroutines/g;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lsf/c;)Ljava/lang/Object;", "minusKey", "(Lkotlin/coroutines/h;)Lkotlin/coroutines/i;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/coroutines/i;", "Lkotlin/coroutines/g;", "Serialized", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CombinedContext implements i, Serializable {
    private final g element;
    private final i left;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0002\u0018\u0000 \u000e2\u00060\u0001j\u0002`\u0002:\u0001\u000fB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/CombinedContext$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "Lkotlin/coroutines/i;", "elements", "<init>", "([Lkotlin/coroutines/i;)V", "", "readResolve", "()Ljava/lang/Object;", "[Lkotlin/coroutines/i;", "getElements", "()[Lkotlin/coroutines/i;", "Companion", "kotlin/coroutines/b", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Serialized implements Serializable {
        public static final b Companion = new b();
        private static final long serialVersionUID = 0;
        private final i[] elements;

        public Serialized(i[] elements) {
            j.g(elements, "elements");
            this.elements = elements;
        }

        private final Object readResolve() {
            i[] iVarArr = this.elements;
            i iVarPlus = EmptyCoroutineContext.INSTANCE;
            for (i iVar : iVarArr) {
                iVarPlus = iVarPlus.plus(iVar);
            }
            return iVarPlus;
        }

        public final i[] getElements() {
            return this.elements;
        }
    }

    public CombinedContext(i left, g element) {
        j.g(left, "left");
        j.g(element, "element");
        this.left = left;
        this.element = element;
    }

    private final Object writeReplace() {
        int iD = d();
        final i[] iVarArr = new i[iD];
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        fold(n.f10928a, new sf.c() { // from class: kotlin.coroutines.CombinedContext.writeReplace.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // sf.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((n) obj, (g) obj2);
                return n.f10928a;
            }

            public final void invoke(n nVar, g element) {
                j.g(nVar, "<anonymous parameter 0>");
                j.g(element, "element");
                i[] iVarArr2 = iVarArr;
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                int i9 = ref$IntRef2.element;
                ref$IntRef2.element = i9 + 1;
                iVarArr2[i9] = element;
            }
        });
        if (ref$IntRef.element == iD) {
            return new Serialized(iVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int d() {
        int i9 = 2;
        while (true) {
            i iVar = this.left;
            this = iVar instanceof CombinedContext ? (CombinedContext) iVar : null;
            if (this == null) {
                return i9;
            }
            i9++;
        }
    }

    public boolean equals(Object other) {
        boolean zB;
        if (this != other) {
            if (!(other instanceof CombinedContext)) {
                return false;
            }
            CombinedContext combinedContext = (CombinedContext) other;
            if (combinedContext.d() != d()) {
                return false;
            }
            while (true) {
                g gVar = this.element;
                if (!j.b(combinedContext.get(gVar.getKey()), gVar)) {
                    zB = false;
                    break;
                }
                i iVar = this.left;
                if (!(iVar instanceof CombinedContext)) {
                    j.e(iVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    g gVar2 = (g) iVar;
                    zB = j.b(combinedContext.get(gVar2.getKey()), gVar2);
                    break;
                }
                this = (CombinedContext) iVar;
            }
            if (!zB) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.coroutines.i
    public <R> R fold(R initial, sf.c operation) {
        j.g(operation, "operation");
        return (R) operation.invoke(this.left.fold(initial, operation), this.element);
    }

    @Override // kotlin.coroutines.i
    public <E extends g> E get(h key) {
        j.g(key, "key");
        while (true) {
            E e3 = (E) this.element.get(key);
            if (e3 != null) {
                return e3;
            }
            i iVar = this.left;
            if (!(iVar instanceof CombinedContext)) {
                return (E) iVar.get(key);
            }
            this = (CombinedContext) iVar;
        }
    }

    public int hashCode() {
        return this.element.hashCode() + this.left.hashCode();
    }

    @Override // kotlin.coroutines.i
    public i minusKey(h key) {
        j.g(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        i iVarMinusKey = this.left.minusKey(key);
        if (iVarMinusKey == this.left) {
            return this;
        }
        return iVarMinusKey == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(iVarMinusKey, this.element);
    }

    @Override // kotlin.coroutines.i
    public i plus(i context) {
        j.g(context, "context");
        return context == EmptyCoroutineContext.INSTANCE ? this : (i) context.fold(this, CoroutineContext$plus$1.INSTANCE);
    }

    public String toString() {
        return androidx.view.e.o(new StringBuilder("["), (String) fold("", new sf.c() { // from class: kotlin.coroutines.CombinedContext.toString.1
            @Override // sf.c
            public final String invoke(String acc, g element) {
                j.g(acc, "acc");
                j.g(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            }
        }), ']');
    }
}
