package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedListMultimap.Node f6509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedListMultimap.Node f6510b;
    public int c;

    public v4(LinkedListMultimap.Node node) {
        this.f6509a = node;
        this.f6510b = node;
        node.previousSibling = null;
        node.nextSibling = null;
        this.c = 1;
    }
}
