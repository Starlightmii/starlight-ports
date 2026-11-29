package com.oplus.ota.util.livenotice;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ProgressBar extends Component {

    @o7.b("color")
    private final ColorRes mColor;

    @o7.b("label")
    private final LabelText mLabel;

    @o7.b("pointList")
    private final List<Point> mPointList;

    @o7.b("progress")
    private final Long mProgress;

    @o7.b("segList")
    private final List<Segment> mSegList;

    @o7.b("size")
    private final Integer mSize;

    @o7.b("styledByProgress")
    private final Boolean mStyledByProgress;

    @o7.b("trackIcon")
    private final Icon mTrackIcon;

    @o7.b("trackPosition")
    private final PositionEnum mTrackPosition;

    private ProgressBar(e eVar) {
        throw null;
    }

    public ColorRes getColor() {
        return this.mColor;
    }

    public Long getProgress() {
        return this.mProgress;
    }

    public List<Segment> getSegList() {
        return this.mSegList;
    }

    public Boolean getStyledByProgress() {
        return this.mStyledByProgress;
    }
}
