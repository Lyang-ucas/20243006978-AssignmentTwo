package com.example.assignmenttwo;

import android.widget.ImageView;

public class Mole {
    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        isVisible = visible;

        // Keep the hole on screen when the mole goes down.
        if (visible) {
            imageView.setImageResource(R.drawable.img_with_mole);
            imageView.setContentDescription(imageView.getContext().getString(R.string.mole));
        } else {
            imageView.setImageResource(R.drawable.img_without_mole);
            imageView.setContentDescription(imageView.getContext().getString(R.string.empty_hole));
        }
    }
}
