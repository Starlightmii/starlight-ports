package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static n identity() {
        return Equivalence$Identity.INSTANCE;
    }

    public abstract boolean doEquivalent(Object obj, Object obj2);

    public abstract int doHash(Object obj);

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final boolean equivalent(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return doEquivalent(obj, obj2);
    }

    public final w equivalentTo(Object obj) {
        return new Equivalence$EquivalentToPredicate(this, obj);
    }

    public final int hash(Object obj) {
        if (obj == null) {
            return 0;
        }
        return doHash(obj);
    }

    public final <F> n onResultOf(o oVar) {
        return new FunctionalEquivalence(oVar, this);
    }

    public final <S> n pairwise() {
        return new PairwiseEquivalence(this);
    }

    public final <S> Equivalence$Wrapper<S> wrap(final S s3) {
        final m mVar = null;
        return (Equivalence$Wrapper<S>) new Serializable(this, s3, mVar) { // from class: com.google.common.base.Equivalence$Wrapper
            private static final long serialVersionUID = 0;
            private final n equivalence;
            private final T reference;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.getClass();
                this.equivalence = this;
                this.reference = s3;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Equivalence$Wrapper)) {
                    return false;
                }
                Equivalence$Wrapper equivalence$Wrapper = (Equivalence$Wrapper) obj;
                if (this.equivalence.equals(equivalence$Wrapper.equivalence)) {
                    return this.equivalence.equivalent(this.reference, equivalence$Wrapper.reference);
                }
                return false;
            }

            public T get() {
                return this.reference;
            }

            public int hashCode() {
                return this.equivalence.hash(this.reference);
            }

            public String toString() {
                return this.equivalence + ".wrap(" + this.reference + ")";
            }
        };
    }

    public static n equals() {
        return Equivalence$Equals.INSTANCE;
    }
}
