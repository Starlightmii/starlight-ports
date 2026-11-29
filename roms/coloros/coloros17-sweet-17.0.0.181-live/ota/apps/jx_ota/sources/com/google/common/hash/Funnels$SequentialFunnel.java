package com.google.common.hash;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class Funnels$SequentialFunnel<E> implements Funnel<Iterable<? extends E>> {
    private final Funnel<E> elementFunnel;

    public Funnels$SequentialFunnel(Funnel<E> funnel) {
        funnel.getClass();
        this.elementFunnel = funnel;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Funnels$SequentialFunnel) {
            return this.elementFunnel.equals(((Funnels$SequentialFunnel) obj).elementFunnel);
        }
        return false;
    }

    public int hashCode() {
        return this.elementFunnel.hashCode() ^ Funnels$SequentialFunnel.class.hashCode();
    }

    public String toString() {
        return "Funnels.sequentialFunnel(" + this.elementFunnel + ")";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(Iterable<? extends E> iterable, a0 a0Var) {
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            this.elementFunnel.funnel(it.next(), a0Var);
        }
    }
}
