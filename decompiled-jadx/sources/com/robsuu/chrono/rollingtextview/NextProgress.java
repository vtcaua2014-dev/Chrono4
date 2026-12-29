package com.robsuu.chrono.rollingtextview;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/NextProgress;", "", "currentIndex", "", "offsetPercentage", "", "progress", "(IDD)V", "getCurrentIndex", "()I", "getOffsetPercentage", "()D", "getProgress", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public final /* data */ class NextProgress {
    private final int currentIndex;
    private final double offsetPercentage;
    private final double progress;

    public static /* synthetic */ NextProgress copy$default(NextProgress nextProgress, int i, double d, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nextProgress.currentIndex;
        }
        if ((i2 & 2) != 0) {
            d = nextProgress.offsetPercentage;
        }
        double d3 = d;
        if ((i2 & 4) != 0) {
            d2 = nextProgress.progress;
        }
        return nextProgress.copy(i, d3, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getOffsetPercentage() {
        return this.offsetPercentage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getProgress() {
        return this.progress;
    }

    public final NextProgress copy(int currentIndex, double offsetPercentage, double progress) {
        return new NextProgress(currentIndex, offsetPercentage, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextProgress)) {
            return false;
        }
        NextProgress nextProgress = (NextProgress) other;
        return this.currentIndex == nextProgress.currentIndex && Intrinsics.areEqual((Object) Double.valueOf(this.offsetPercentage), (Object) Double.valueOf(nextProgress.offsetPercentage)) && Intrinsics.areEqual((Object) Double.valueOf(this.progress), (Object) Double.valueOf(nextProgress.progress));
    }

    public int hashCode() {
        return (((this.currentIndex * 31) + NextProgress$$ExternalSyntheticBackport0.m(this.offsetPercentage)) * 31) + NextProgress$$ExternalSyntheticBackport0.m(this.progress);
    }

    public String toString() {
        return "NextProgress(currentIndex=" + this.currentIndex + ", offsetPercentage=" + this.offsetPercentage + ", progress=" + this.progress + ')';
    }

    public NextProgress(int i, double d, double d2) {
        this.currentIndex = i;
        this.offsetPercentage = d;
        this.progress = d2;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final double getOffsetPercentage() {
        return this.offsetPercentage;
    }

    public final double getProgress() {
        return this.progress;
    }
}
