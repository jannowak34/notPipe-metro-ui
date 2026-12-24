package io.github.gohoski.notpipe.ui;

import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TabWidget;
import android.widget.TextView;

import io.github.gohoski.notpipe.R;

/**
 * Turns a platform TabWidget into Metro style pivot headers. Safe on API 1.
 */
public final class MetroPivot {
    private MetroPivot() {
    }

    /**
     * Makes tabs left aligned, lowercase, light and without backgrounds.
     *
     * @param widget tab widget, may be null
     * @param textSp header text size
     */
    public static void apply(TabWidget widget, float textSp) {
        if (widget == null) return;
        float density = widget.getResources().getDisplayMetrics().density;
        widget.setGravity(Gravity.LEFT);
        for (int i = 0; i < widget.getChildCount(); i++) {
            View tab = widget.getChildAt(i);
            tab.setBackgroundResource(R.drawable.tab_selector);
            tab.setPadding((int) (12 * density), 0, (int) (8 * density), 0);
            ViewGroup.LayoutParams params = tab.getLayoutParams();
            if (params instanceof LinearLayout.LayoutParams) {
                params.width = ViewGroup.LayoutParams.WRAP_CONTENT;
                params.height = (int) ((textSp * 2) * density);
                ((LinearLayout.LayoutParams) params).weight = 0;
                tab.setLayoutParams(params);
            }
            TextView title = (TextView) tab.findViewById(R.id.tab_title);
            if (title == null) title = (TextView) tab.findViewById(android.R.id.title);
            if (title != null) {
                title.setTransformationMethod(null);
                title.setText(title.getText().toString().toLowerCase());
                title.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSp);
                title.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
                title.setTextColor(widget.getResources().getColorStateList(R.color.metro_pivot));
            }
        }
    }
}
