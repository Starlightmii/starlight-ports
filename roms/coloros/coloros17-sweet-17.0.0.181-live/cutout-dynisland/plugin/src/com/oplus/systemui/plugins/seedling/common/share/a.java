package com.oplus.systemui.plugins.seedling.common.share;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private final List<Object> callbacks = new ArrayList();

    public void addCallback(Object obj) {
        if (this.callbacks.contains(obj)) {
            return;
        }
        this.callbacks.add(obj);
    }

    public final List<Object> getCallbacks() {
        return this.callbacks;
    }

    public void removeCallback(Object obj) {
        this.callbacks.remove(obj);
    }

    public void addCallback(Object obj, boolean z) {
        if (this.callbacks.contains(obj)) {
            return;
        }
        if (z) {
            this.callbacks.add(0, obj);
        } else {
            this.callbacks.add(obj);
        }
    }
}
