package com.randomappsinc.studentpicker.backupandrestore

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.randomappsinc.studentpicker.backupandrestore.backup.BackupDataFragment
import com.randomappsinc.studentpicker.backupandrestore.restore.RestoreDataFragment

class BackupAndRestoreTabsAdapter(
        fragmentActivity: FragmentActivity,
        private val tabNames: Array<String>
) : FragmentStateAdapter(fragmentActivity) {

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> BackupDataFragment()
            1 -> RestoreDataFragment()
            else -> throw IllegalArgumentException("There should only be 2 tabs!")
        }
    }

    override fun getItemCount(): Int {
        return tabNames.size
    }
}
