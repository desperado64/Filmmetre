package mg.com.filmmetre.util.functions

import com.google.android.material.tabs.TabLayout

object TabLayoutFunc {

    fun addTablayout(tabLayout: TabLayout,index:Int,title:String)
    {
        tabLayout.addTab(tabLayout.newTab())
        tabLayout.getTabAt(index)?.text = title
    }
}