package mg.com.filmmetre.presentation.tmdb.Activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.tabs.TabLayout
//import kotlinx.android.synthetic.main.imdb_movie_details.*
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.tmdb.databinding.TmdbDetailsActivityBinding
import mg.com.filmmetre.presentation.tmdb.Activity.details.TmdbDetailsFragment
import mg.com.filmmetre.presentation.tmdb.TmdbMovieCreditsFragment.TmdbMovieCreditsFragment
import mg.com.filmmetre.presentation.tmdb.TmdbRecommendationsFragment.TmdbRecommendationsFragment
import mg.com.filmmetre.presentation.tmdb.TmdbReviewsFragmnent.TmdbReviewsFragment
import mg.com.filmmetre.presentation.tmdb.TmdbSimilarFragment.TmdbSimilarFragment
// Ads disabled: import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.EdgeToEdge
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods


open class TmdbDetailsLeftActivity : AppCompatActivity() {

    private lateinit var binding: TmdbDetailsActivityBinding

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = TmdbDetailsActivityBinding.inflate(layoutInflater)
        val view = binding.root
//        setContentView(R.layout.tmdb_details_activity)
        setContentView(view)
        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)
        EdgeToEdge.setupWindow(this, darkNavigationBarIcons = false)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyBottomInset(findViewById(R.id.tabLayout))
        EdgeToEdge.applySideInsets(findViewById(R.id.mainfragment))
 //       setSupportActionBar(findViewById(R.id.toolbar))

//        MutualMethods.statusBatColor(this,window)

        // Ads disabled: AdmobClass().newInterstitialAd(this)

        if (savedInstanceState == null) {

            val movieId: Int = Integer.parseInt(intent.extras?.getString(ConstVariable.ID) ?: "0")

            val fab: FloatingActionButton = binding.fab //findViewById(R.id.fab)
            fab.setOnClickListener { view ->
                val bundle = Bundle()
                bundle.putString(ConstVariable.ID, movieId.toString())
                bundle.putString(ConstVariable.TYPE, getString(R.string.Tmdb))
                val intent = Intent().setClassName(
                    this,
                    "mg.com.filmmetre.presentation.mutual.Activity.RatingActivity"
                )
                intent.putExtras(bundle)
                startActivity(intent)

                // Ads disabled: SharedMethods.showInterstitialAd(this)
            }

            binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
                override fun onTabSelected(tab: TabLayout.Tab?) {
                    when (tab?.position) {
                        0 -> SpecialFragmentMethods.replaceFragment(
                            supportFragmentManager,
                            R.id.mainfragment,
                            TmdbDetailsFragment.newInstance(
                                movieId
                            )
                        )
                        1 -> SpecialFragmentMethods.replaceFragment(
                            supportFragmentManager,
                            R.id.mainfragment,
                            TmdbReviewsFragment.newInstance(
                                movieId
                            )
                        )
                        2 -> SpecialFragmentMethods.replaceFragment(
                            supportFragmentManager,
                            R.id.mainfragment,
                            TmdbSimilarFragment.newInstance(
                                movieId
                            )
                        )
                        3 -> SpecialFragmentMethods.replaceFragment(
                            supportFragmentManager,
                            R.id.mainfragment,
                            TmdbRecommendationsFragment.newInstance(
                                movieId
                            )
                        )
                        4 -> SpecialFragmentMethods.replaceFragment(
                            supportFragmentManager,
                            R.id.mainfragment,
                            TmdbMovieCreditsFragment.newInstance(
                                movieId,
                                ConstVariable.CAST
                            )
                        )
                        5 -> SpecialFragmentMethods.replaceFragment(
                            supportFragmentManager,
                            R.id.mainfragment,
                            TmdbMovieCreditsFragment.newInstance(
                                movieId,
                                ConstVariable.CREW
                            )
                        )
                    }

                    tab?.let {
                        if (it.position>0) fab.visibility = View.GONE else fab.visibility = View.VISIBLE
                    }
                }

                override fun onTabUnselected(tab: TabLayout.Tab?) {

                }

                override fun onTabReselected(tab: TabLayout.Tab?) {

                }

            })

            SpecialFragmentMethods.replaceFragment(
                supportFragmentManager, R.id.mainfragment, TmdbDetailsFragment.newInstance(
                    movieId
                )
            )
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId)
        {
            android.R.id.home -> {
                onBackPressed()
                return true;
            }
        }

        return super.onOptionsItemSelected(item)
    }

    override fun onStart() {
        super.onStart()
        // mFirebaseAnalytics?.let { FirebaseAnalyticsClass().logEvent(it,"MainActivity","Activity","Start") }
        // Ads disabled: AdmobClass().newInterstitialAd(this)
//        SharedMethods.setLocale(this, SharedPreferences().getAppLanguage(this))
    }

    override fun onResume() {
        super.onResume()
        // Ads disabled: AdmobClass().newInterstitialAd(this)
//        SharedMethods.setLocale(this,SharedPreferences().getAppLanguage(this))
    }

    override fun onStop() {
        super.onStop()
        // mFirebaseAnalytics?.let { FirebaseAnalyticsClass().logEvent(it,"MainActivity","Activity","Stop") }

    }

}
