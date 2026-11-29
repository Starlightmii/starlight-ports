package com.coui.appcompat.panel;

/* JADX INFO: loaded from: classes.dex */
public interface COUIPanelPullUpListener {
    void onCancel();

    int onDragging(int i7, int i10);

    void onDraggingPanel();

    void onOffsetChanged(float f2);

    void onReleased(int i7);

    void onReleasedDrag();
}
