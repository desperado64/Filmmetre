package mg.com.filmmetre


import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import mg.com.filmmetre.ui.imdb.Activity.poster.ImdbPosterFragment
import mg.com.filmmetre.ui.imdb.ImdbSearchFragment.ImdbSearchFragment
import mg.com.filmmetre.ui.mutual.Activity.AboutActivity
import mg.com.filmmetre.ui.prefences.SettingsActivity
import mg.com.filmmetre.ui.tmdb.Activity.poster.TmdbPosterFragment
import mg.com.filmmetre.ui.tmdb.TmdbSearchFragment.TmdbSearchFragment
import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.firebase.EUMessagesConsent
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods


class MainActivity : AppCompatActivity(),NavigationView.OnNavigationItemSelectedListener {

  //  private lateinit var appBarConfiguration: AppBarConfiguration


    //private var mFirebaseAnalytics: FirebaseAnalytics? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        SharedMethods.setLocale(this,SharedPreferences().getAppLanguage(this))
        setContentView(R.layout.activity_main)
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)


//        val fab: FloatingActionButton = findViewById(R.id.fab)
//        fab.setOnClickListener { view ->
//            Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
//                    .setAction("Action", null).show()
//        }
//        val drawerLayout: DrawerLayout = findViewById(R.id.drawer_layout)
//        val navView: NavigationView = findViewById(R.id.nav_view)
//        val navController = findNavController(R.id.nav_host_fragment)
//        // Passing each menu ID as a set of Ids because each
//        // menu should be considered as top level destinations.
//        appBarConfiguration = AppBarConfiguration(setOf(
//                R.id.nav_home, R.id.nav_gallery, R.id.nav_slideshow), drawerLayout)
//        setupActionBarWithNavController(navController, appBarConfiguration)
//        navView.setupWithNavController(navController)

        val drawer = findViewById<View>(R.id.drawer_layout) as DrawerLayout
        val toggle = ActionBarDrawerToggle(
            this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        drawer.addDrawerListener(toggle)
        toggle.syncState()

        val navigationView = findViewById<View>(R.id.nav_view) as NavigationView
        navigationView.setNavigationItemSelectedListener(this)
//        navigationView.menu.clear()
//        navigationView.inflateMenu(R.menu.main2)


        getHomePage()
        EUMessagesConsent().create(this,this@MainActivity)
        //mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);

    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onBackPressed() {
        val drawer = findViewById<View>(R.id.drawer_layout) as DrawerLayout
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }

    @Suppress("UNREACHABLE_CODE")
    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        val id:Int = item.itemId

        drawerMenuOnItemSelected(id)

        val drawer = findViewById<View>(R.id.drawer_layout) as DrawerLayout
        drawer.closeDrawer(GravityCompat.START)
        return true
    }

    private fun drawerMenuOnItemSelected(id: Int) {
        when (id) {
            R.id.nav_homepage -> {
                getHomePage()
            }
            R.id.nav_imdb_this_week -> {
                supportActionBar?.title = "Imdb " + getString(R.string.ThisWeek)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    ImdbPosterFragment.newInstance(0)
                )
            }
            R.id.nav_imdb_now_playing -> {
                supportActionBar?.title = "Imdb " + getString(R.string.NowPlaying)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    ImdbPosterFragment.newInstance(1)
                )
            }
            R.id.nav_imdb_coming_soon -> {
                supportActionBar?.title = "Imdb " + getString(R.string.ComingSoon)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    ImdbPosterFragment.newInstance(2)
                )
            }
            R.id.nav_imdb_top -> {
                supportActionBar?.title = "Imdb " + getString(R.string.Top)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    ImdbPosterFragment.newInstance(3)
                )
            }
            R.id.nav_imdb_bottom -> {
                supportActionBar?.title = "Imdb " + getString(R.string.Bottom)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    ImdbPosterFragment.newInstance(4)
                )
            }
            R.id.nav_tmdb_now_playing -> {
                supportActionBar?.title = "Tmdb " + getString(R.string.NowPlaying)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    TmdbPosterFragment.newInstance(0)
                )
            }
            R.id.nav_tmdb_up_coming -> {
                supportActionBar?.title = "Tmdb " + getString(R.string.UpComing)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    TmdbPosterFragment.newInstance(1)
                )
            }
            R.id.nav_tmdb_popular -> {
                supportActionBar?.title = "Tmdb " + getString(R.string.Popular)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    TmdbPosterFragment.newInstance(2)
                )
            }
            R.id.nav_tmdb_top_rating -> {
                supportActionBar?.title = "Tmdb " + getString(R.string.TopRating)
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager,
                    R.id.mainfragment,
                    TmdbPosterFragment.newInstance(3)
                )
            }
            R.id.nav_settings -> {
                val intent = Intent(this, SettingsActivity::class.java)
                startActivity(intent)

                SharedMethods.showInterstitialAd(this)
            }
            R.id.action_about -> {

                val intent = Intent(this, AboutActivity::class.java)
                startActivity(intent)

                SharedMethods.showInterstitialAd(this)
            }

        }
    }

    private fun getHomePage() {
        val preferences = SharedPreferences()
        val type:String = preferences.getHomepage(this)
        val rId:Int = preferences.convertHomepageRid(type)
        drawerMenuOnItemSelected(rId)
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val id:Int = item.itemId

        when(id)
        {
            R.id.action_search -> {
                return SearchText(item)
            }
        }

        return false
    }

    private fun SearchText(item: MenuItem) : Boolean {
        val searchView:SearchView = item.actionView as SearchView
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                val text: String = searchView.query.toString()

                val sharedPrefences = SharedPreferences().getSearchWbsite(this@MainActivity)

                if (sharedPrefences.equals("Imdb")) {
                    supportActionBar?.title =
                        getString(R.string.Imdb) + " " + getString(R.string.action_search)
                    SpecialFragmentMethods.replaceFragment(
                        supportFragmentManager, R.id.mainfragment, ImdbSearchFragment.newInstance(
                            text
                        )
                    )
                } else {
                    supportActionBar?.title =
                        getString(R.string.Tmdb) + " " + getString(R.string.action_search)
                    SpecialFragmentMethods.replaceFragment(
                        supportFragmentManager, R.id.mainfragment, TmdbSearchFragment.newInstance(
                            text
                        )
                    )
                }



                return true;
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return false;
            }

        })

        return false

    }

    override fun onStart() {
        super.onStart()
       // mFirebaseAnalytics?.let { FirebaseAnalyticsClass().logEvent(it,"MainActivity","Activity","Start") }
        AdmobClass().newInterstitialAd(this)
      //  SharedMethods.setLocale(this,SharedPreferences().getAppLanguage(this))
    }

    override fun onResume() {
        super.onResume()
        AdmobClass().newInterstitialAd(this)
      //  SharedMethods.setLocale(this,SharedPreferences().getAppLanguage(this))
    }

    override fun onStop() {
        super.onStop()
       // mFirebaseAnalytics?.let { FirebaseAnalyticsClass().logEvent(it,"MainActivity","Activity","Stop") }
    }

    //    override fun onSupportNavigateUp(): Boolean {
//        val navController = findNavController(R.id.nav_host_fragment)
//        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
//    }
}