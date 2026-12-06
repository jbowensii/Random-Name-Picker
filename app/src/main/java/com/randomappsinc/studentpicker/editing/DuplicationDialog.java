package com.randomappsinc.studentpicker.editing;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.models.NameDO;

/**
 * Dialog for adjusting how many copies of a name exist in a list.
 * <p>
 * Implements issue #102 usability improvements:
 *   - Button label changed from "Duplicate" to "Adjust name amount".
 *   - Dialog title shows the name and current copy count:
 *     {@code How many copies of "X" do you want to have? You currently have Y copies of this name.}
 *   - Input field is prefilled with the current amount.
 *   - The user can adjust the amount up or down; the delta is computed and
 *     applied via {@code addNames} (for increases) or {@code removeNames}
 *     (for decreases).
 *   - The submit button is disabled when the requested amount equals the
 *     current amount (nothing to change).
 * <p>
 * For a CS graduate:
 *   - MaterialDialog.input() lets the user type into an EditText embedded in
 *     the dialog, with a callback that validates input and enables/disables
 *     the positive button.
 *   - InputFilter.LengthFilter caps input length so the user can't enter an
 *     absurdly large number (capped at 3 digits, max 999 copies).
 *   - A Handler with postDelayed is used to show the soft keyboard after the
 *     dialog is displayed, because the keyboard can't be shown synchronously
 *     in the same message loop iteration.
 */
public class DuplicationDialog {

    private static final long MILLIS_DELAY_FOR_KEYBOARD = 250L;
    private static final int MAX_COPY_DIGITS = 3; // cap at 999 copies

    public interface Listener {
        /**
         * Called when the user submits a new amount.
         *
         * @param nameId         the database ID of the name
         * @param name           the name being adjusted
         * @param newTotalAmount the desired total number of copies
         */
        void onDuplicationSubmitted(int nameId, String name, int newTotalAmount);
    }

    private final MaterialDialog dialog;
    private NameDO currentName;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private EditText inputEditText;

    DuplicationDialog(Context context, final Listener listener) {
        // The title is set dynamically in show() because it depends on the
        // current name and its amount. Using a template here would require
        // rebuilding the whole dialog each time.
        dialog = new MaterialDialog.Builder(context)
                .inputType(android.text.InputType.TYPE_CLASS_NUMBER)
                .alwaysCallInputCallback()
                .negativeText(android.R.string.no)
                .positiveText(R.string.add) // "Add" -> "Submit" via string resource
                .onPositive((dialogInterface, which) -> {
                    String input = inputEditText.getText().toString().trim();
                    int newTotalAmount = parseAmountSafely(input);
                    listener.onDuplicationSubmitted(
                            currentName.getId(), currentName.getName(), newTotalAmount);
                })
                .build();

        // Cap the amount at 3 digits so the user can't enter 999999 copies.
        // The filter is applied in show() once we have the EditText reference.
    }

    /**
     * Parses the user's numeric input into an int, returning 0 if the input is empty
     * or not a valid number. The EditText is already constrained to digits via
     * InputType.TYPE_CLASS_NUMBER and a LengthFilter, but this is defensive.
     */
    private static int parseAmountSafely(String input) {
        if (TextUtils.isEmpty(input)) {
            return 0;
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Shows the dialog prefilled with the current name's copy count.
     *
     * @param name the name whose copy count is being adjusted
     */
    public void show(NameDO name) {
        currentName = name;
        Context context = dialog.getContext();

        // Set the title to include the name and current copy count
        dialog.setTitle(context.getString(
                R.string.cloning_title, currentName.getName(), currentName.getAmount()));

        dialog.show();

        inputEditText = dialog.getInputEditText();
        if (inputEditText != null) {
            // Prefill the input with the current amount so the user only has to
            // adjust it rather than retype from scratch (issue #102, point 3).
            inputEditText.setText(String.valueOf(currentName.getAmount()));
            inputEditText.setSelection(
                    inputEditText.getText().length(), inputEditText.getText().length());
            inputEditText.setFilters(
                    new InputFilter[] {new InputFilter.LengthFilter(MAX_COPY_DIGITS)});
        }

        // Wire up validation: enable the positive button only when the entered
        // amount differs from the current amount (issue #102, point 6).
        dialog.getActionButton(DialogAction.POSITIVE).setEnabled(false);
        inputEditText.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String input = s.toString().trim();
                int requestedAmount = parseAmountSafely(input);
                boolean changed = requestedAmount != currentName.getAmount();
                boolean valid = changed && requestedAmount >= 0;
                dialog.getActionButton(DialogAction.POSITIVE).setEnabled(valid);
            }

            @Override public void afterTextChanged(android.text.Editable s) {}
        });

        maybeRunShowKeyboardHack();
    }

    private void maybeRunShowKeyboardHack() {
        handler.postDelayed(() -> {
            if (inputEditText != null && inputEditText.requestFocus()) {
                InputMethodManager imm = (InputMethodManager)
                        dialog.getContext().getSystemService(Activity.INPUT_METHOD_SERVICE);
                imm.showSoftInput(inputEditText, InputMethodManager.SHOW_IMPLICIT);
            }
        }, MILLIS_DELAY_FOR_KEYBOARD);
    }
}
