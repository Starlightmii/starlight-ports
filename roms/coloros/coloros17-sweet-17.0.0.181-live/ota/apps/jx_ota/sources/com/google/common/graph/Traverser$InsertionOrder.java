package com.google.common.graph;

import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
enum Traverser$InsertionOrder {
    FRONT { // from class: com.google.common.graph.Traverser$InsertionOrder.1
        @Override // com.google.common.graph.Traverser$InsertionOrder
        public <T> void insertInto(Deque<T> deque, T t4) {
            deque.addFirst(t4);
        }
    },
    BACK { // from class: com.google.common.graph.Traverser$InsertionOrder.2
        @Override // com.google.common.graph.Traverser$InsertionOrder
        public <T> void insertInto(Deque<T> deque, T t4) {
            deque.addLast(t4);
        }
    };

    Traverser$InsertionOrder(a aVar) {
    }

    public abstract <T> void insertInto(Deque<T> deque, T t4);
}
