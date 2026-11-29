package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
class Point extends Component {

    @o7.b("color")
    private final ColorRes mColor;

    @o7.b("icon")
    private final Icon mIcon;

    @o7.b("label")
    private final LabelText mLabel;

    @o7.b("position")
    private final long mPosition;

    public Point(long j2, Icon icon, ColorRes colorRes, LabelText labelText) {
        this.mPosition = j2;
        this.mIcon = icon;
        this.mColor = colorRes;
        this.mLabel = labelText;
    }

    public ColorRes getColor() {
        return this.mColor;
    }

    public Icon getIcon() {
        return this.mIcon;
    }

    public LabelText getLabel() {
        return this.mLabel;
    }

    public long getPosition() {
        return this.mPosition;
    }
}
