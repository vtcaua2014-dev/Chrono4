package com.robsuu.chrono.rollingtextview.strategy;

import com.robsuu.chrono.rollingtextview.NextProgress;
import com.robsuu.chrono.rollingtextview.PreviousProgress;
import com.robsuu.chrono.rollingtextview.util.CircularList;
import com.robsuu.chrono.rollingtextview.util.ExtraList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarryBitStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010$\u001a\u00020%H\u0016J0\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0016\u0010*\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006j\u0002`+H\u0016JE\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u00010\b2\b\u00102\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u00103J0\u00104\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020/052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\u0006\u00107\u001a\u00020/H\u0016J\b\u00108\u001a\u00020\u0003H\u0016JJ\u00109\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\u0003052\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u00107\u001a\u00020/2\u0016\u0010*\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006j\u0002`+H\u0016J4\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020/2\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00060\u00062\u0006\u0010@\u001a\u00020/H\u0016R(\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R\u001a\u0010\u001e\u001a\u00020\u001fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006A"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/strategy/CarryBitStrategy;", "Lcom/robsuu/chrono/rollingtextview/strategy/SimpleCharOrderStrategy;", "direction", "Lcom/robsuu/chrono/rollingtextview/strategy/Direction;", "(Lcom/robsuu/chrono/rollingtextview/strategy/Direction;)V", "charOrderList", "", "", "", "getCharOrderList", "()Ljava/util/List;", "setCharOrderList", "(Ljava/util/List;)V", "getDirection", "()Lcom/robsuu/chrono/rollingtextview/strategy/Direction;", "sourceCumulative", "", "getSourceCumulative", "()[I", "setSourceCumulative", "([I)V", "sourceIndex", "getSourceIndex", "setSourceIndex", "targetCumulative", "getTargetCumulative", "setTargetCumulative", "targetIndex", "getTargetIndex", "setTargetIndex", "toBigger", "", "getToBigger", "()Z", "setToBigger", "(Z)V", "afterCompute", "", "beforeCompute", "sourceText", "", "targetText", "charPool", "Lcom/robsuu/chrono/rollingtextview/strategy/CharPool;", "circularList", "rawList", "size", "", "firstIndex", "first", "last", "(Ljava/util/List;IILjava/lang/Character;Ljava/lang/Character;)Ljava/util/List;", "determineCharOrder", "Lkotlin/Pair;", "orderList", "index", "determineDirection", "findCharOrder", "nextProgress", "Lcom/robsuu/chrono/rollingtextview/NextProgress;", "previousProgress", "Lcom/robsuu/chrono/rollingtextview/PreviousProgress;", "columnIndex", "columns", "charIndex", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public class CarryBitStrategy extends SimpleCharOrderStrategy {
    private List<? extends Collection<Character>> charOrderList;
    private final Direction direction;
    private int[] sourceCumulative;
    private int[] sourceIndex;
    private int[] targetCumulative;
    private int[] targetIndex;
    private boolean toBigger;

    public CarryBitStrategy(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.direction = direction;
        this.toBigger = true;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    protected final int[] getSourceIndex() {
        return this.sourceIndex;
    }

    protected final void setSourceIndex(int[] iArr) {
        this.sourceIndex = iArr;
    }

    protected final int[] getTargetIndex() {
        return this.targetIndex;
    }

    protected final void setTargetIndex(int[] iArr) {
        this.targetIndex = iArr;
    }

    protected final int[] getSourceCumulative() {
        return this.sourceCumulative;
    }

    protected final void setSourceCumulative(int[] iArr) {
        this.sourceCumulative = iArr;
    }

    protected final int[] getTargetCumulative() {
        return this.targetCumulative;
    }

    protected final void setTargetCumulative(int[] iArr) {
        this.targetCumulative = iArr;
    }

    protected final List<Collection<Character>> getCharOrderList() {
        return this.charOrderList;
    }

    protected final void setCharOrderList(List<? extends Collection<Character>> list) {
        this.charOrderList = list;
    }

    protected final boolean getToBigger() {
        return this.toBigger;
    }

    protected final void setToBigger(boolean z) {
        this.toBigger = z;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.SimpleCharOrderStrategy, com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
        Object next;
        Collection collection;
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        if (sourceText.length() >= 10 || targetText.length() >= 10) {
            throw new IllegalStateException("your text is too long, it may overflow the integer calculation. please use other animation strategy.");
        }
        int iMax = Math.max(sourceText.length(), targetText.length());
        int[] iArr = new int[iMax];
        int[] iArr2 = new int[iMax];
        int[] iArr3 = new int[iMax];
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = RangesKt.until(0, iMax).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            int i = iNextInt - iMax;
            int length = sourceText.length() + i;
            int length2 = i + targetText.length();
            char cCharAt = length >= 0 ? sourceText.charAt(length) : (char) 0;
            char cCharAt2 = length2 >= 0 ? targetText.charAt(length2) : (char) 0;
            Iterator<T> it2 = charPool.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    collection = (Collection) next;
                }
            } while (!(collection.contains(Character.valueOf(cCharAt)) && collection.contains(Character.valueOf(cCharAt2))));
            Collection collection2 = (Collection) next;
            if (collection2 == null) {
                throw new IllegalStateException("the char " + cCharAt + " or " + cCharAt2 + " cannot be found in the charPool,please addCharOrder() before use");
            }
            arrayList.add(collection2);
            Collection collection3 = collection2;
            iArr[iNextInt] = Math.max(CollectionsKt.indexOf(collection3, Character.valueOf(cCharAt)) - 1, -1);
            iArr2[iNextInt] = Math.max(CollectionsKt.indexOf(collection3, Character.valueOf(cCharAt2)) - 1, -1);
            iArr3[iNextInt] = collection2.size() - 1;
        }
        int[] iArr4 = new int[iMax];
        int[] iArr5 = new int[iMax];
        Iterator<Integer> it3 = RangesKt.until(0, iMax).iterator();
        int iMax2 = 0;
        int iMax3 = 0;
        int i2 = 0;
        while (it3.hasNext()) {
            int iNextInt2 = ((IntIterator) it3).nextInt();
            iMax2 = (iMax2 * i2) + Math.max(iArr[iNextInt2], 0);
            iMax3 = Math.max(iArr2[iNextInt2], 0) + (i2 * iMax3);
            i2 = iArr3[iNextInt2];
            iArr4[iNextInt2] = iMax2;
            iArr5[iNextInt2] = iMax3;
        }
        this.sourceIndex = iArr;
        this.targetIndex = iArr2;
        this.sourceCumulative = iArr4;
        this.targetCumulative = iArr5;
        this.charOrderList = arrayList;
        this.toBigger = iMax2 < iMax3;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.SimpleCharOrderStrategy, com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public void afterCompute() {
        this.sourceCumulative = null;
        this.targetCumulative = null;
        this.charOrderList = null;
        this.sourceIndex = null;
        this.targetIndex = null;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.SimpleCharOrderStrategy, com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex) {
        int i;
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(columns, "columns");
        boolean z = true;
        if (columnIndex == columns.size() - 1) {
            return super.nextProgress(previousProgress, columnIndex, columns, charIndex);
        }
        int[] iArr = this.sourceIndex;
        List<? extends Collection<Character>> list = this.charOrderList;
        if (iArr != null && list != null) {
            int i2 = columnIndex + 1;
            int iMax = Math.max(iArr[i2], 0);
            int size = list.get(i2).size() - 1;
            int currentIndex = previousProgress.getCurrentIndex();
            boolean z2 = this.toBigger;
            if (z2) {
                i = (currentIndex + iMax) / size;
            } else {
                i = (((currentIndex - iMax) - 1) + size) / size;
            }
            int i3 = i;
            if (!z2 ? (currentIndex - iMax) % size != 0 : ((currentIndex + iMax) + 1) % size != 0) {
                z = false;
            }
            if (z) {
                return new NextProgress(i3, previousProgress.getOffsetPercentage(), previousProgress.getProgress());
            }
            return new NextProgress(i3, 0.0d, previousProgress.getProgress());
        }
        return super.nextProgress(previousProgress, columnIndex, columns, charIndex);
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.SimpleCharOrderStrategy, com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public Pair<List<Character>, Direction> findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        int[] iArr = this.sourceIndex;
        int[] iArr2 = this.targetIndex;
        int[] iArr3 = this.sourceCumulative;
        int[] iArr4 = this.targetCumulative;
        List<? extends Collection<Character>> list = this.charOrderList;
        if (iArr3 != null && iArr4 != null && list != null && iArr != null && iArr2 != null) {
            Collection<Character> collection = list.get(index);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collection.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((Character) next).charValue();
                if (i > 0) {
                    arrayList.add(next);
                }
                i = i2;
            }
            ArrayList arrayList2 = arrayList;
            int iAbs = Math.abs(iArr3[index] - iArr4[index]) + 1;
            Character ch = iArr[index] == -1 ? (char) 0 : null;
            Character ch2 = iArr2[index] == -1 ? (char) 0 : null;
            Pair<List<Character>, Integer> pairDetermineCharOrder = determineCharOrder(arrayList2, RangesKt.coerceAtLeast(iArr[index], 0));
            return TuplesKt.to(circularList(pairDetermineCharOrder.component1(), iAbs, pairDetermineCharOrder.component2().intValue(), ch, ch2), getDirection());
        }
        throw new IllegalStateException("CarryBitStrategy is in a illegal state, check it's lifecycle");
    }

    public List<Character> circularList(List<Character> rawList, int size, int firstIndex, Character first, Character last) {
        Intrinsics.checkNotNullParameter(rawList, "rawList");
        return new ExtraList(new CircularList(rawList, size, firstIndex), first, last);
    }

    public Pair<List<Character>, Integer> determineCharOrder(List<Character> orderList, int index) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        if (this.toBigger) {
            return TuplesKt.to(orderList, Integer.valueOf(index));
        }
        return TuplesKt.to(CollectionsKt.asReversed(orderList), Integer.valueOf((orderList.size() - 1) - index));
    }

    /* JADX INFO: renamed from: determineDirection, reason: from getter */
    public Direction getDirection() {
        return this.direction;
    }
}
