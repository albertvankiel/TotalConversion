package com.example.totalconversion.utils;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.content.Context;

public class ShareUtil {

    /**
     * Triggers the sharing activity.
     *
     * @param context          The application context.
     * @param leftMeasurement  Measurement type from left spinner.
     * @param rightMeasurement Measurement type from right spinner.
     * @param leftValue        Value from left text edit field.
     * @param rightValue       Value from right text edit field.
     */
    public void share(Context context,
                      String leftMeasurement,
                      String rightMeasurement,
                      String leftValue,
                      String rightValue) {
        String message = buildMessage(leftMeasurement, rightMeasurement, leftValue, rightValue);
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");

        i.putExtra(Intent.EXTRA_TEXT, message);

        context.startActivity(Intent.createChooser(i, "How do you want to share this?"));
    }

    /**
     * Build the shared message.
     *
     * @param leftMeasurement  Measurement type from left spinner.
     * @param rightMeasurement Measurement type from right spinner.
     * @param leftValue        Value from left text edit field.
     * @param rightValue       Value from right text edit field.
     * @return The compiled sharing message.
     */
    private String buildMessage(String leftMeasurement,
                                String rightMeasurement,
                                String leftValue,
                                String rightValue) {
        return leftMeasurement + " " + rightMeasurement + " is equal to " + leftValue + " " + rightValue;
    }
}
