package com.robsuu.chrono;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class LineColorPicker extends View {
    public static final int HORIZONTAL = 0;
    private int cellSize;
    int[] colors;
    private boolean isClick;
    boolean isColorSelected;
    private int mOrientation;
    private OnColorChangedListener onColorChanged;
    private Paint paint;
    private Rect rect;
    private int screenH;
    private int screenW;
    private int selectedColor;

    public LineColorPicker(Context context) {
        super(context);
        if (isInEditMode()) {
            this.colors = Palette.DEFAULT;
        } else {
            this.colors = new int[1];
        }
        this.rect = new Rect();
        this.isColorSelected = false;
        this.selectedColor = this.colors[0];
        this.mOrientation = 0;
        this.isClick = false;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mOrientation == 0) {
            drawHorizontalPicker(canvas);
        } else {
            drawVerticalPicker(canvas);
        }
    }

    private void drawVerticalPicker(Canvas canvas) {
        this.rect.left = 0;
        this.rect.top = 0;
        this.rect.right = canvas.getWidth();
        this.rect.bottom = 0;
        int iRound = Math.round(canvas.getWidth() * 0.08f);
        int i = 0;
        while (true) {
            int[] iArr = this.colors;
            if (i >= iArr.length) {
                return;
            }
            this.paint.setColor(iArr[i]);
            Rect rect = this.rect;
            rect.top = rect.bottom;
            this.rect.bottom += this.cellSize;
            if (this.isColorSelected && this.colors[i] == this.selectedColor) {
                this.rect.left = 0;
                this.rect.right = canvas.getWidth();
            } else {
                this.rect.left = iRound;
                this.rect.right = canvas.getWidth() - iRound;
            }
            canvas.drawRect(this.rect, this.paint);
            i++;
        }
    }

    private void drawHorizontalPicker(Canvas canvas) {
        this.rect.left = 0;
        this.rect.top = 0;
        this.rect.right = 0;
        this.rect.bottom = canvas.getHeight();
        int iRound = Math.round(canvas.getHeight() * 0.08f);
        int i = 0;
        while (true) {
            int[] iArr = this.colors;
            if (i >= iArr.length) {
                return;
            }
            this.paint.setColor(iArr[i]);
            Rect rect = this.rect;
            rect.left = rect.right;
            this.rect.right += this.cellSize;
            if (this.isColorSelected && this.colors[i] == this.selectedColor) {
                this.rect.top = 0;
                this.rect.bottom = canvas.getHeight();
            } else {
                this.rect.top = iRound;
                this.rect.bottom = canvas.getHeight() - iRound;
            }
            canvas.drawRect(this.rect, this.paint);
            i++;
        }
    }

    private void onColorChanged(int i) {
        OnColorChangedListener onColorChangedListener = this.onColorChanged;
        if (onColorChangedListener != null) {
            onColorChangedListener.onColorChanged(i);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.isClick = true;
        } else if (action == 1) {
            setSelectedColor(getColorAtXY(motionEvent.getX(), motionEvent.getY()));
            if (this.isClick) {
                performClick();
            }
        } else if (action == 2) {
            setSelectedColor(getColorAtXY(motionEvent.getX(), motionEvent.getY()));
        } else if (action == 3 || action == 4) {
            this.isClick = false;
        }
        return true;
    }

    private int getColorAtXY(float f, float f2) {
        int i = 0;
        if (this.mOrientation != 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.colors;
                if (i >= iArr.length) {
                    break;
                }
                int i3 = this.cellSize + i2;
                if (f2 >= i2 && f2 <= i3) {
                    return iArr[i];
                }
                i++;
                i2 = i3;
            }
        } else {
            int i4 = 0;
            while (true) {
                int[] iArr2 = this.colors;
                if (i >= iArr2.length) {
                    break;
                }
                int i5 = this.cellSize + i4;
                if (i4 <= f && i5 >= f) {
                    return iArr2[i];
                }
                i++;
                i4 = i5;
            }
        }
        return this.selectedColor;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.selectedColor = this.selectedColor;
        savedState.isColorSelected = this.isColorSelected;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.selectedColor = savedState.selectedColor;
        this.isColorSelected = savedState.isColorSelected;
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.robsuu.chrono.LineColorPicker.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean isColorSelected;
        int selectedColor;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.selectedColor = parcel.readInt();
            this.isColorSelected = parcel.readInt() == 1;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.selectedColor);
            parcel.writeInt(this.isColorSelected ? 1 : 0);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.screenW = i;
        this.screenH = i2;
        recalcCellSize();
        super.onSizeChanged(i, i2, i3, i4);
    }

    public int getColor() {
        return this.selectedColor;
    }

    public void setSelectedColor(int i) {
        if (containsColor(this.colors, i)) {
            if (this.isColorSelected && this.selectedColor == i) {
                return;
            }
            this.selectedColor = i;
            this.isColorSelected = true;
            invalidate();
            onColorChanged(i);
        }
    }

    public void setSelectedColorPosition(int i) {
        setSelectedColor(this.colors[i]);
    }

    public void setColors(int[] iArr) {
        this.colors = iArr;
        if (!containsColor(iArr, this.selectedColor)) {
            this.selectedColor = iArr[0];
        }
        recalcCellSize();
        invalidate();
    }

    private int recalcCellSize() {
        if (this.mOrientation == 0) {
            this.cellSize = Math.round(this.screenW / (this.colors.length * 1.0f));
        } else {
            this.cellSize = Math.round(this.screenH / (this.colors.length * 1.0f));
        }
        return this.cellSize;
    }

    public int[] getColors() {
        return this.colors;
    }

    private boolean containsColor(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public void setOnColorChangedListener(OnColorChangedListener onColorChangedListener) {
        this.onColorChanged = onColorChangedListener;
    }
}
