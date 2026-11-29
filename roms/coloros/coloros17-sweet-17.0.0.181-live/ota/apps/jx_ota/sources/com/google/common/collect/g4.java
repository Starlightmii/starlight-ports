package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g4 extends f {
    public final /* synthetic */ int c;
    public final Iterator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6363e;

    public /* synthetic */ g4(g0 g0Var, Iterator it, int i9) {
        this.c = i9;
        this.d = it;
        this.f6363e = g0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.common.collect.f
    public final Object a() {
        Object next;
        Map.Entry entry;
        switch (this.c) {
            case 0:
                do {
                    Iterator it = this.d;
                    if (!it.hasNext()) {
                        this.f6332a = AbstractIterator$State.DONE;
                        return null;
                    }
                    next = it.next();
                } while (!((com.google.common.base.w) this.f6363e).apply(next));
                return next;
            case 1:
                do {
                    Iterator it2 = this.d;
                    if (!it2.hasNext()) {
                        this.f6332a = AbstractIterator$State.DONE;
                        return null;
                    }
                    entry = (Map.Entry) it2.next();
                } while (!((Map) entry.getValue()).containsKey(((c8) this.f6363e).d));
                return new i6(this, entry);
            case 2:
                Iterator it3 = this.d;
                if (!it3.hasNext()) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range = (Range) it3.next();
                if (!((f9) this.f6363e).f6356b.upperBound.isLessThan(range.upperBound)) {
                    return new AbstractMap.SimpleImmutableEntry(range.upperBound, range);
                }
                this.f6332a = AbstractIterator$State.DONE;
                return null;
            case 3:
                l4 l4Var = (l4) this.d;
                if (!l4Var.hasNext()) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range2 = (Range) l4Var.next();
                if (((f9) this.f6363e).f6356b.lowerBound.isLessThan(range2.upperBound)) {
                    return new AbstractMap.SimpleImmutableEntry(range2.upperBound, range2);
                }
                this.f6332a = AbstractIterator$State.DONE;
                return null;
            default:
                Iterator it4 = this.d;
                if (!it4.hasNext()) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range3 = (Range) it4.next();
                g9 g9Var = (g9) this.f6363e;
                if (g9Var.f6369b.lowerBound.compareTo((Cut) range3.upperBound) >= 0) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                Range rangeIntersection = range3.intersection(g9Var.f6369b);
                if (g9Var.f6368a.contains(rangeIntersection.lowerBound)) {
                    return new AbstractMap.SimpleImmutableEntry(rangeIntersection.lowerBound, rangeIntersection);
                }
                this.f6332a = AbstractIterator$State.DONE;
                return null;
        }
    }

    public g4(c8 c8Var) {
        this.c = 1;
        this.f6363e = c8Var;
        this.d = c8Var.f6297e.backingMap.entrySet().iterator();
    }

    public g4(Iterator it, com.google.common.base.w wVar) {
        this.c = 0;
        this.d = it;
        this.f6363e = wVar;
    }
}
