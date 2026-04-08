package com.example.midtronicsandroideval

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    var topBar: MaterialToolbar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val profileFragment = ProfileFragment()
        val countriesFragment = CountriesFragment()

        setCurrentScreen(profileFragment, R.string.profile_fragment_header)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.profile -> setCurrentScreen(profileFragment, R.string.profile_fragment_header)
                R.id.countries -> setCurrentScreen(
                    countriesFragment,
                    R.string.countries_fragment_header
                )
            }
            true
        }

        topBar = findViewById(R.id.top_bar)
        topBar?.setTitle(R.string.profile_fragment_header)
    }

    fun setCurrentScreen(fragment: Fragment, titleId: Int) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container_view, fragment)
            .commit()
        topBar?.setTitle(titleId)
    }
}