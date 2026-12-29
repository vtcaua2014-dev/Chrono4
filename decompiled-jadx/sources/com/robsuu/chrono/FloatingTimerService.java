package com.robsuu.chrono;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.robsuu.chrono.rollingtextview.RollingTextView;
import kotlin.KotlinVersion;

/* JADX INFO: loaded from: classes.dex */
public class FloatingTimerService extends Service {
    private static final int MIN_TEXT_SIZE = 14;
    private View floatingView;
    private GestureDetector gestureDetector;
    private RollingTextView hoursText;
    private float initialTouchX;
    private float initialTouchY;
    private int initialX;
    private int initialY;
    private LinearLayout menuLayout;
    private RollingTextView millisecondsText;
    private RollingTextView minutesText;
    private Runnable opacityRunnable;
    private WindowManager.LayoutParams params;
    private SharedPreferences preferences;
    private RollingTextView secondsText;
    private WindowManager windowManager;
    private long startTime = 0;
    private long pausedTime = 0;
    private int opacity = KotlinVersion.MAX_COMPONENT_VALUE;
    private Handler handler = new Handler();
    private boolean isRunning = false;
    private boolean isDimmed = false;
    private boolean showMilliseconds = false;
    private boolean rollingAnimation = true;
    private boolean isAutoOpacityEnabled = true;
    private Handler opacityHandler = new Handler();
    private int BackgroundColorIndex = 0;
    private Runnable timerRunnable = new Runnable() { // from class: com.robsuu.chrono.FloatingTimerService.5
        private int lastUpdateTime = 0;

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis() - FloatingTimerService.this.startTime;
            int i = (int) (jCurrentTimeMillis / 1000);
            int i2 = i / 3600;
            int i3 = (i % 3600) / 60;
            int i4 = i % 60;
            int i5 = (int) (jCurrentTimeMillis % 1000);
            if (i != this.lastUpdateTime) {
                FloatingTimerService.this.hoursText.setText(String.format("%02d", Integer.valueOf(i2)), FloatingTimerService.this.rollingAnimation);
                FloatingTimerService.this.minutesText.setText(String.format("%02d", Integer.valueOf(i3)), FloatingTimerService.this.rollingAnimation);
                FloatingTimerService.this.secondsText.setText(String.format("%02d", Integer.valueOf(i4)), FloatingTimerService.this.rollingAnimation);
                this.lastUpdateTime = i;
            }
            FloatingTimerService.this.millisecondsText.setText(FloatingTimerService.this.showMilliseconds ? String.format("%03d", Integer.valueOf(i5)) : "000", false);
            FloatingTimerService.this.handler.postDelayed(this, 20L);
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.windowManager = (WindowManager) getSystemService("window");
        SharedPreferences sharedPreferences = getSharedPreferences("TimerPrefs", 0);
        this.preferences = sharedPreferences;
        int i = sharedPreferences.getInt("textSize", MIN_TEXT_SIZE);
        this.isAutoOpacityEnabled = this.preferences.getBoolean("autoOpacityEnabled", false);
        this.BackgroundColorIndex = this.preferences.getInt("backgroundColorIndex", -16777216);
        this.showMilliseconds = this.preferences.getBoolean("showMilliseconds", false);
        this.rollingAnimation = this.preferences.getBoolean("rollingAnimation", true);
        this.opacity = this.preferences.getInt("opacity", KotlinVersion.MAX_COMPONENT_VALUE);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        this.hoursText = createTimer();
        this.minutesText = createTimer();
        this.secondsText = createTimer();
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(48);
        linearLayout2.addView(this.hoursText);
        linearLayout2.addView(this.minutesText);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.addView(this.secondsText);
        RollingTextView rollingTextView = new RollingTextView(this);
        this.millisecondsText = rollingTextView;
        rollingTextView.setText("000");
        this.millisecondsText.setGravity(5);
        this.millisecondsText.setTextColor(-2894893);
        this.millisecondsText.setVisibility(this.showMilliseconds ? 0 : 8);
        linearLayout3.addView(this.millisecondsText);
        linearLayout2.addView(linearLayout3);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout4 = new LinearLayout(this);
        this.menuLayout = linearLayout4;
        linearLayout4.setOrientation(1);
        this.menuLayout.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(getResources().getDisplayMetrics().density * 10.0f);
        this.menuLayout.setBackground(gradientDrawable);
        this.menuLayout.setVisibility(8);
        TextView textView = new TextView(this);
        textView.setText(getString(R.string.counter_size));
        textView.setTextColor(-1);
        this.menuLayout.addView(textView);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setMax(36);
        seekBar.setProgress(i - MIN_TEXT_SIZE);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.robsuu.chrono.FloatingTimerService.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i2, boolean z) {
                int i3 = i2 + FloatingTimerService.MIN_TEXT_SIZE;
                float f = i3;
                FloatingTimerService.this.secondsText.setTextSize(f);
                FloatingTimerService.this.minutesText.setTextSize(f);
                FloatingTimerService.this.hoursText.setTextSize(f);
                FloatingTimerService.this.preferences.edit().putInt("textSize", i3).apply();
            }
        });
        this.menuLayout.addView(seekBar);
        TextView textView2 = new TextView(this);
        textView2.setText(getString(R.string.color_opacity));
        textView2.setTextColor(-1);
        this.menuLayout.addView(textView2);
        SeekBar seekBar2 = new SeekBar(this);
        seekBar2.setMax(204);
        seekBar2.setProgress(this.opacity - 51);
        seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.robsuu.chrono.FloatingTimerService.2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar3) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar3) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar3, int i2, boolean z) {
                FloatingTimerService.this.opacity = i2 + 51;
                FloatingTimerService.this.preferences.edit().putInt("opacity", FloatingTimerService.this.opacity).apply();
                FloatingTimerService floatingTimerService = FloatingTimerService.this;
                floatingTimerService.TimerBackgroundColor(floatingTimerService.getColorWithOpacity(floatingTimerService.BackgroundColorIndex));
            }
        });
        this.menuLayout.addView(seekBar2);
        TextView textView3 = new TextView(this);
        textView3.setText(getString(R.string.background_color));
        textView3.setTextColor(-1);
        this.menuLayout.addView(textView3);
        LineColorPicker lineColorPicker = new LineColorPicker(this);
        lineColorPicker.setColors(new int[]{-945535, -1591695, -3223894, -5131360, -9541016, -4468027, -12690617, -14792395, -1005739, -5161918, -3619180, -4354506, -11635905, -15391456, -886201, -12838886, -1338006, -2840698, -12632267, -4081500, -13932174, -9596767, -5123102, -1579299, -4355286, -1845325, -8427689, -922666, -7164994, -9663335, -1664680, -2726873, -13555428, -2831708, -6716572, -2836579, -6470099, -2586065, -1130129, -1718657, -4669014, -876990, -5935059, -10989249, -4210744, -1321411, -5983320, -3093570, -2865845, -9669766, -10196083, -6176842, -11440760, -12953238, -2116780, -724528, -7965337, -13813953, -11904945, -3955356, -7234469, -3155289, -4948644, -3510693, -4609633, -11454333, -16777216, -11751600, -16537100, -16121, -43230, -6543440, -16711936, -14575885, -16728876, -8825528, -769226, -5161918, -1499549, -5317, -10011977, -476208, -4464901, -2300043, -13184, -3808859, -2838729, -4144960, -3309774});
        lineColorPicker.setSelectedColor(getOriginalColor(this.BackgroundColorIndex));
        lineColorPicker.setOnColorChangedListener(new OnColorChangedListener() { // from class: com.robsuu.chrono.FloatingTimerService.3
            @Override // com.robsuu.chrono.OnColorChangedListener
            public void onColorChanged(int i2) {
                FloatingTimerService floatingTimerService = FloatingTimerService.this;
                floatingTimerService.BackgroundColorIndex = floatingTimerService.getColorWithOpacity(i2);
                FloatingTimerService floatingTimerService2 = FloatingTimerService.this;
                floatingTimerService2.TimerBackgroundColor(floatingTimerService2.getColorWithOpacity(i2));
                FloatingTimerService.this.preferences.edit().putInt("backgroundColorIndex", FloatingTimerService.this.getColorWithOpacity(i2)).apply();
            }
        });
        lineColorPicker.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) ((30 * getResources().getDisplayMetrics().density) + 0.5f)));
        this.menuLayout.addView(lineColorPicker);
        Switch r0 = new Switch(this);
        r0.setText(getString(R.string.auto_dim_opacity));
        r0.setTextSize(20.0f);
        r0.setTextColor(-1);
        r0.setChecked(this.isAutoOpacityEnabled);
        r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.robsuu.chrono.FloatingTimerService$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m0lambda$onCreate$0$comrobsuuchronoFloatingTimerService(compoundButton, z);
            }
        });
        this.menuLayout.addView(r0);
        Switch r1 = new Switch(this);
        r1.setText(getString(R.string.rolling_animation));
        r1.setTextSize(20.0f);
        r1.setTextColor(-1);
        r1.setChecked(this.rollingAnimation);
        r1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.robsuu.chrono.FloatingTimerService$$ExternalSyntheticLambda4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m1lambda$onCreate$1$comrobsuuchronoFloatingTimerService(compoundButton, z);
            }
        });
        this.menuLayout.addView(r1);
        Switch r2 = new Switch(this);
        r2.setText(getString(R.string.show_milliseconds));
        r2.setTextSize(20.0f);
        r2.setTextColor(-1);
        r2.setChecked(this.showMilliseconds);
        r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.robsuu.chrono.FloatingTimerService$$ExternalSyntheticLambda5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m2lambda$onCreate$2$comrobsuuchronoFloatingTimerService(compoundButton, z);
            }
        });
        this.menuLayout.addView(r2);
        TextView textView4 = new TextView(this);
        textView4.setText(getString(R.string.close_menu));
        textView4.setTextSize(20.0f);
        textView4.setTextColor(-1);
        textView4.setGravity(17);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.robsuu.chrono.FloatingTimerService$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m3lambda$onCreate$3$comrobsuuchronoFloatingTimerService(view);
            }
        });
        this.menuLayout.addView(textView4);
        TextView textView5 = new TextView(this);
        textView5.setText(getString(R.string.close_timer));
        textView5.setTextSize(20.0f);
        textView5.setTextColor(-1);
        textView5.setGravity(17);
        textView5.setOnClickListener(new View.OnClickListener() { // from class: com.robsuu.chrono.FloatingTimerService$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m4lambda$onCreate$4$comrobsuuchronoFloatingTimerService(view);
            }
        });
        this.menuLayout.addView(textView5);
        linearLayout.addView(this.menuLayout);
        this.floatingView = linearLayout;
        final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        layoutParams.gravity = 51;
        layoutParams.x = 0;
        layoutParams.y = 100;
        this.windowManager.addView(this.floatingView, layoutParams);
        this.gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() { // from class: com.robsuu.chrono.FloatingTimerService.4
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (FloatingTimerService.this.isRunning) {
                    FloatingTimerService.this.pauseTimer();
                    return true;
                }
                FloatingTimerService.this.startTimer();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                FloatingTimerService.this.resetTimer();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                FloatingTimerService.this.showMenu();
            }
        });
        this.floatingView.setOnTouchListener(new View.OnTouchListener() { // from class: com.robsuu.chrono.FloatingTimerService$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m5lambda$onCreate$5$comrobsuuchronoFloatingTimerService(layoutParams, view, motionEvent);
            }
        });
        startOpacityTimer();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-robsuu-chrono-FloatingTimerService, reason: not valid java name */
    public /* synthetic */ void m0lambda$onCreate$0$comrobsuuchronoFloatingTimerService(CompoundButton compoundButton, boolean z) {
        this.isAutoOpacityEnabled = z;
        this.preferences.edit().putBoolean("autoOpacityEnabled", this.isAutoOpacityEnabled).apply();
        if (!z) {
            resetOpacity();
        } else {
            startOpacityTimer();
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-robsuu-chrono-FloatingTimerService, reason: not valid java name */
    public /* synthetic */ void m1lambda$onCreate$1$comrobsuuchronoFloatingTimerService(CompoundButton compoundButton, boolean z) {
        this.rollingAnimation = z;
        this.preferences.edit().putBoolean("rollingAnimation", this.rollingAnimation).apply();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-robsuu-chrono-FloatingTimerService, reason: not valid java name */
    public /* synthetic */ void m2lambda$onCreate$2$comrobsuuchronoFloatingTimerService(CompoundButton compoundButton, boolean z) {
        this.showMilliseconds = z;
        this.millisecondsText.setVisibility(z ? 0 : 8);
        this.preferences.edit().putBoolean("showMilliseconds", this.showMilliseconds).apply();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-robsuu-chrono-FloatingTimerService, reason: not valid java name */
    public /* synthetic */ void m3lambda$onCreate$3$comrobsuuchronoFloatingTimerService(View view) {
        this.menuLayout.setVisibility(8);
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-robsuu-chrono-FloatingTimerService, reason: not valid java name */
    public /* synthetic */ void m4lambda$onCreate$4$comrobsuuchronoFloatingTimerService(View view) {
        stopSelf();
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-robsuu-chrono-FloatingTimerService, reason: not valid java name */
    public /* synthetic */ boolean m5lambda$onCreate$5$comrobsuuchronoFloatingTimerService(WindowManager.LayoutParams layoutParams, View view, MotionEvent motionEvent) {
        if (this.gestureDetector.onTouchEvent(motionEvent)) {
            resetOpacity();
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 2) {
                return false;
            }
            layoutParams.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
            layoutParams.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
            this.windowManager.updateViewLayout(this.floatingView, layoutParams);
            return true;
        }
        resetOpacity();
        this.initialX = layoutParams.x;
        this.initialY = layoutParams.y;
        this.initialTouchX = motionEvent.getRawX();
        this.initialTouchY = motionEvent.getRawY();
        return true;
    }

    private void startOpacityTimer() {
        if (this.isAutoOpacityEnabled) {
            this.opacityHandler.removeCallbacks(this.opacityRunnable);
            Runnable runnable = new Runnable() { // from class: com.robsuu.chrono.FloatingTimerService$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m6x81298020();
                }
            };
            this.opacityRunnable = runnable;
            this.opacityHandler.postDelayed(runnable, 3000L);
        }
    }

    /* JADX INFO: renamed from: lambda$startOpacityTimer$6$com-robsuu-chrono-FloatingTimerService, reason: not valid java name */
    public /* synthetic */ void m6x81298020() {
        if (this.isDimmed) {
            return;
        }
        animateOpacityChange(0.2f);
        this.isDimmed = true;
    }

    private void resetOpacity() {
        this.opacityHandler.removeCallbacks(this.opacityRunnable);
        if (this.isDimmed) {
            animateOpacityChange(1.0f);
            this.isDimmed = false;
        }
        if (this.isAutoOpacityEnabled) {
            startOpacityTimer();
        }
    }

    private void animateOpacityChange(float f) {
        this.floatingView.animate().alpha(f).setDuration(500L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMenu() {
        this.menuLayout.setVisibility(0);
    }

    private RollingTextView createTimer() {
        RollingTextView rollingTextView = new RollingTextView(this);
        rollingTextView.setTextSize(22.0f);
        rollingTextView.setTextColor(-1);
        rollingTextView.setText("00");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(getColorWithOpacity(this.BackgroundColorIndex));
        gradientDrawable.setCornerRadius(getResources().getDisplayMetrics().density * 8.0f);
        rollingTextView.setBackground(gradientDrawable);
        int i = (int) (8 * getResources().getDisplayMetrics().density);
        int i2 = (int) (4 * getResources().getDisplayMetrics().density);
        rollingTextView.setPadding(i, i2, i, i2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i3 = (int) (1 * getResources().getDisplayMetrics().density);
        layoutParams.setMargins(i3, i3, i3, i3);
        rollingTextView.setLayoutParams(layoutParams);
        return rollingTextView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer() {
        this.isRunning = true;
        this.startTime = System.currentTimeMillis() - this.pausedTime;
        this.handler.post(this.timerRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseTimer() {
        this.isRunning = false;
        this.pausedTime = System.currentTimeMillis() - this.startTime;
        this.handler.removeCallbacks(this.timerRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTimer() {
        this.isRunning = false;
        this.pausedTime = 0L;
        this.hoursText.setText("00");
        this.minutesText.setText("00");
        this.secondsText.setText("00");
        this.millisecondsText.setText("000");
        this.handler.removeCallbacks(this.timerRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void TimerBackgroundColor(int i) {
        RollingTextView rollingTextView = this.hoursText;
        if (rollingTextView != null) {
            ((GradientDrawable) rollingTextView.getBackground()).setColor(i);
        }
        RollingTextView rollingTextView2 = this.minutesText;
        if (rollingTextView2 != null) {
            ((GradientDrawable) rollingTextView2.getBackground()).setColor(i);
        }
        RollingTextView rollingTextView3 = this.secondsText;
        if (rollingTextView3 != null) {
            ((GradientDrawable) rollingTextView3.getBackground()).setColor(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getColorWithOpacity(int i) {
        return Color.argb(this.opacity, Color.red(i), Color.green(i), Color.blue(i));
    }

    private int getOriginalColor(int i) {
        return Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, Color.red(i), Color.green(i), Color.blue(i));
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacks(this.timerRunnable);
        this.windowManager.removeView(this.floatingView);
    }
}
