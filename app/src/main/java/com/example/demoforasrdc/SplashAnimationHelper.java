package com.example.demoforasrdc;

import android.app.Activity;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

public final class SplashAnimationHelper {

    private SplashAnimationHelper() {
        // Prevent object creation
    }

    public static void start(Activity activity) {

        // Get views from activity_splash.xml
        View vehicle = activity.findViewById(R.id.recoveryVehicle);
        View roadDashes = activity.findViewById(R.id.roadDashes);
        View progressSweep = activity.findViewById(R.id.progressSweep);

        if (vehicle == null || roadDashes == null || progressSweep == null) {
            return;
        }

        // Start wheel rotation if AnimatedVectorDrawable is used
        if (vehicle instanceof ImageView) {
            Drawable drawable = ((ImageView) vehicle).getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            }
        }

        // Load animation XML files
        Animation truck = AnimationUtils.loadAnimation(
                activity, R.anim.splash_truck_cruise
        );

        Animation bounce = AnimationUtils.loadAnimation(
                activity, R.anim.splash_cab_bounce
        );

        Animation road = AnimationUtils.loadAnimation(
                activity, R.anim.splash_road_scroll
        );

        Animation progress = AnimationUtils.loadAnimation(
                activity, R.anim.splash_progress_sweep
        );

        // Combine vehicle movement and bouncing
        AnimationSet vehicleAnimation = new AnimationSet(false);

        vehicleAnimation.addAnimation(truck);
        vehicleAnimation.addAnimation(bounce);

        vehicle.startAnimation(vehicleAnimation);

        // Start road movement
        roadDashes.startAnimation(road);

        // Set progress highlight width to 40% of the track
        progressSweep.post(() -> {

            View parent = (View) progressSweep.getParent();
            if (parent != null) {
                ViewGroup.LayoutParams params =
                        progressSweep.getLayoutParams();

                params.width = (int) (parent.getWidth() * 0.40f);

                progressSweep.setLayoutParams(params);

                // Start loading animation
                progressSweep.startAnimation(progress);
            }
        });
    }
}
