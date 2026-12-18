package xyz.draumaz.hingepos;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;

import java.util.Locale;

public class MainActivity extends Activity implements SensorEventListener {
    private HingeView view;
    private SensorManager sensorManager;
    private Sensor hingeSensor;
    private boolean hasSensor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        window.setDecorFitsSystemWindows(false);
        WindowInsetsController controller = window.getInsetsController();
        if (controller != null) {
            controller.setSystemBarsBehavior(
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            controller.hide(WindowInsets.Type.systemBars());
        }

        view = new HingeView(this);
        setContentView(view);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        hingeSensor = sensorManager == null
                ? null : sensorManager.getDefaultSensor(Sensor.TYPE_HINGE_ANGLE);
        hasSensor = hingeSensor != null;
        view.setLabel(hasSensor ? "--" : "no hinge sensor");
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (hasSensor) {
            sensorManager.registerListener(this, hingeSensor, SensorManager.SENSOR_DELAY_FASTEST);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (hasSensor) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        view.setLabel(String.format(Locale.US, "%.4f", event.values[0]));
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    private static final class HingeView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private String text = "--";

        HingeView(Context context) {
            super(context);
            paint.setColor(Color.WHITE);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.MONOSPACE, Typeface.NORMAL));
            setBackgroundColor(Color.BLACK);
        }

        void setLabel(String value) {
            if (value.equals(text)) return;
            text = value;
            setContentDescription(value);
            invalidate();
        }

        @Override
        protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            if (w <= 0 || h <= 0) return;
            paint.setTextSize(100f);
            float sampleWidth = paint.measureText("360.0000");
            float sizeForWidth = 100f * (w * 0.86f) / sampleWidth;
            paint.setTextSize(Math.min(sizeForWidth, h * 0.5f));
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            Paint.FontMetrics fm = paint.getFontMetrics();
            float baseline = getHeight() / 2f - (fm.ascent + fm.descent) / 2f;
            canvas.drawText(text, getWidth() / 2f, baseline, paint);
        }
    }
}
