package com.robsuu.chrono.rollingtextview.strategy;

import com.robsuu.chrono.rollingtextview.NextProgress;
import com.robsuu.chrono.rollingtextview.PreviousProgress;
import com.robsuu.chrono.rollingtextview.util.CircularList;
import com.robsuu.chrono.rollingtextview.util.ReplaceList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NonZeroFirstStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\t\u0010\u0007\u001a\u00020\bH\u0096\u0001J0\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010\r\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000ej\u0002`\u0011H\u0016JJ\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0016\u0010\r\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000ej\u0002`\u0011H\u0016J\u0016\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\u0016\u0010\u0019\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J5\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00162\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000e0\u000e2\u0006\u0010 \u001a\u00020\u0016H\u0096\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/strategy/NonZeroFirstStrategy;", "Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;", "strategy", "(Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;)V", "sourceZeroFirst", "", "targetZeroFirst", "afterCompute", "", "beforeCompute", "sourceText", "", "targetText", "charPool", "", "", "", "Lcom/robsuu/chrono/rollingtextview/strategy/CharPool;", "findCharOrder", "Lkotlin/Pair;", "Lcom/robsuu/chrono/rollingtextview/strategy/Direction;", "index", "", "firstZeroAfterEmpty", "list", "lastZeroBeforeEmpty", "nextProgress", "Lcom/robsuu/chrono/rollingtextview/NextProgress;", "previousProgress", "Lcom/robsuu/chrono/rollingtextview/PreviousProgress;", "columnIndex", "columns", "charIndex", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public class NonZeroFirstStrategy implements CharOrderStrategy {
    private boolean sourceZeroFirst;
    private final CharOrderStrategy strategy;
    private boolean targetZeroFirst;

    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public void afterCompute() {
        this.strategy.afterCompute();
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(columns, "columns");
        return this.strategy.nextProgress(previousProgress, columnIndex, columns, charIndex);
    }

    public NonZeroFirstStrategy(CharOrderStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.strategy = strategy;
        this.sourceZeroFirst = true;
        this.targetZeroFirst = true;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        this.strategy.beforeCompute(sourceText, targetText, charPool);
        this.sourceZeroFirst = true;
        this.targetZeroFirst = true;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public Pair<List<Character>, Direction> findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        Pair<List<Character>, Direction> pairFindCharOrder = this.strategy.findCharOrder(sourceText, targetText, index, charPool);
        ReplaceList replaceListComponent1 = pairFindCharOrder.component1();
        Direction directionComponent2 = pairFindCharOrder.component2();
        int iMax = Math.max(sourceText.length(), targetText.length());
        final int iFirstZeroAfterEmpty = firstZeroAfterEmpty(replaceListComponent1);
        final int iLastZeroBeforeEmpty = lastZeroBeforeEmpty(replaceListComponent1);
        if (!this.sourceZeroFirst || iFirstZeroAfterEmpty == -1 || index == iMax - 1) {
            this.sourceZeroFirst = false;
            z = false;
        } else {
            z = true;
        }
        if (!this.targetZeroFirst || iLastZeroBeforeEmpty == -1 || index == iMax - 1) {
            this.targetZeroFirst = false;
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && z2) {
            replaceListComponent1 = new ReplaceList(replaceListComponent1, (char) 0, (char) 0, new Function0<Integer>() { // from class: com.robsuu.chrono.rollingtextview.strategy.NonZeroFirstStrategy$findCharOrder$replaceList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Integer invoke() {
                    return Integer.valueOf(iFirstZeroAfterEmpty);
                }
            }, new Function0<Integer>() { // from class: com.robsuu.chrono.rollingtextview.strategy.NonZeroFirstStrategy$findCharOrder$replaceList$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Integer invoke() {
                    return Integer.valueOf(iLastZeroBeforeEmpty);
                }
            });
        } else if (z) {
            replaceListComponent1 = new ReplaceList(replaceListComponent1, (char) 0, null, new Function0<Integer>() { // from class: com.robsuu.chrono.rollingtextview.strategy.NonZeroFirstStrategy$findCharOrder$replaceList$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Integer invoke() {
                    return Integer.valueOf(iFirstZeroAfterEmpty);
                }
            }, new Function0<Integer>() { // from class: com.robsuu.chrono.rollingtextview.strategy.NonZeroFirstStrategy$findCharOrder$replaceList$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Integer invoke() {
                    return Integer.valueOf(iLastZeroBeforeEmpty);
                }
            }, 4, null);
        } else if (z2) {
            replaceListComponent1 = new ReplaceList(replaceListComponent1, null, (char) 0, new Function0<Integer>() { // from class: com.robsuu.chrono.rollingtextview.strategy.NonZeroFirstStrategy$findCharOrder$replaceList$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Integer invoke() {
                    return Integer.valueOf(iFirstZeroAfterEmpty);
                }
            }, new Function0<Integer>() { // from class: com.robsuu.chrono.rollingtextview.strategy.NonZeroFirstStrategy$findCharOrder$replaceList$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Integer invoke() {
                    return Integer.valueOf(iLastZeroBeforeEmpty);
                }
            }, 2, null);
        }
        CircularList circularList = replaceListComponent1;
        if (z && z2) {
            circularList = new CircularList(circularList, (iLastZeroBeforeEmpty - iFirstZeroAfterEmpty) + 1, iFirstZeroAfterEmpty);
        } else if (z) {
            circularList = new CircularList(circularList, circularList.size() - iFirstZeroAfterEmpty, iFirstZeroAfterEmpty);
        } else if (z2) {
            circularList = new CircularList(circularList, iLastZeroBeforeEmpty + 1, 0, 4, null);
        }
        return TuplesKt.to(circularList, directionComponent2);
    }

    private final int firstZeroAfterEmpty(List<Character> list) {
        Iterator<Character> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            char cCharValue = it.next().charValue();
            if (cCharValue == '0') {
                return i;
            }
            if (cCharValue != 0) {
                return -1;
            }
            i = i2;
        }
        return -1;
    }

    private final int lastZeroBeforeEmpty(List<Character> list) {
        ListIterator<Character> listIterator = list.listIterator(list.size());
        int size = list.size();
        while (listIterator.hasPrevious()) {
            char cCharValue = listIterator.previous().charValue();
            size--;
            if (cCharValue == '0') {
                return size;
            }
            if (cCharValue != 0) {
                break;
            }
        }
        return -1;
    }
}
