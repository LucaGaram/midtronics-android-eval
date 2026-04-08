package com.example.midtronicsandroideval.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.midtronicsandroideval.R
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    var topBar: MaterialToolbar? = null

    var profileFragment: ProfileFragment? = null
    var countriesFragment: CountriesFragment? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        topBar = findViewById(R.id.top_bar)

        profileFragment = ProfileFragment()
        countriesFragment = CountriesFragment()

        setCurrentScreen(R.id.profile)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.setOnItemSelectedListener {
            setCurrentScreen(it.itemId)
            true
        }
    }

    fun setCurrentScreen(bottomItemId: Int) {
        val (fragment, titleId) =
            if (bottomItemId == R.id.countries)
                Pair(
                    countriesFragment,
                    R.string.countries_fragment_header
                )
            else
                Pair(
                    profileFragment,
                    R.string.profile_fragment_header
                )


        fragment?.let {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_view, fragment)
                .commit()
        }

        topBar?.setTitle(titleId)
    }
}