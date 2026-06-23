package com.example.complaintapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class CustomKeypadSheet : BottomSheetDialogFragment() {
    @Nullable
    @Override
    fun onCreateView(
        @NonNull inflater: LayoutInflater,
        @Nullable container: ViewGroup?,
        @Nullable savedInstanceState: Bundle?
    ): View? {
        // Sheet layout ko view me badalna
        val view: View? = inflater.inflate(R.layout.layout_keypad_sheet, container, false)


        // Yahan aap custom buttons par OnClickListener laga kar
        // un circles (○) ko solid dots (●) me badalne ka functional logic likh sakte hain.
        return view
    }
}