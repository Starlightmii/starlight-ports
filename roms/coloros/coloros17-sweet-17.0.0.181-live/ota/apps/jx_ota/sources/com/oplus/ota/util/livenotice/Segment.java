package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
class Segment extends Component {

    @o7.b("color")
    private final ColorRes mColor;

    @o7.b("label")
    private final LabelText mLabel;

    @o7.b("length")
    private final long mLength;

    public Segment(long j2, ColorRes colorRes, LabelText labelText) {
        this.mLength = j2;
        this.mColor = colorRes;
        this.mLabel = labelText;
    }

    public ColorRes getColor() {
        return this.mColor;
    }

    public LabelText getLabel() {
        return this.mLabel;
    }

    public long getLength() {
        return this.mLength;
    }
}
