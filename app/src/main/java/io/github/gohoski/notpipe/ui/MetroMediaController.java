package io.github.gohoski.notpipe.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.SeekBar;

import io.github.gohoski.notpipe.R;

/**
 * System player controls restyled like Windows Phone: round buttons and a flat seek bar.
 */
public class MetroMediaController extends MediaController {
    public MetroMediaController(Context context) {
        super(context);
    }

    @Override
    public void setAnchorView(View view) {
        super.setAnchorView(view);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setBackgroundColor(0xE6000000);
            style(getChildAt(i));
        }
    }

    private void style(View view) {
        if (view instanceof ImageButton) {
            view.setBackgroundResource(R.drawable.metro_round);
            int size = (int) (48 * getResources().getDisplayMetrics().density);
            ViewGroup.LayoutParams params = view.getLayoutParams();
            params.width = size;
            params.height = size;
            view.setLayoutParams(params);
        } else if (view instanceof SeekBar) {
            SeekBar bar = (SeekBar) view;
            android.graphics.Rect bounds = bar.getProgressDrawable().getBounds();
            bar.setProgressDrawable(getResources().getDrawable(R.drawable.metro_seek));
            bar.getProgressDrawable().setBounds(bounds);
            bar.setThumb(getResources().getDrawable(R.drawable.metro_thumb));
        } else if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                style(group.getChildAt(i));
            }
        }
    }
}
